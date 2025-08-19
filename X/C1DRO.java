package X;

import X.C1DQS;
import X.C1DRS;
import X.C1DRT;
import X.C1DRX;
import X.C2259911DQs;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.core.download.TTMusicFileLoader;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.utils.MusicBaseUtil;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.android.ugc.music_legacy.MusicProviderConfig;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.musicprovider.netdetector.BlockHookThrowableWrap;
import com.ss.android.ugc.musicprovider.network.MainThreadMusicDownloadListener;
import com.ss.android.ugc.musicprovider.util.RunOnThreadKt;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS158S0110000_48;
import kotlin.jvm.internal.ALambdaS1S1200300_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.HttpUrl;

/* renamed from: X.1DRO, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DRO {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final Context LJ;
    public final C1DRT LJFF;
    public C1234160i71 LJI;
    public final C1234180i73 LJII;

    public final void LIZ(String musidId) {
        Intrinsics.checkNotNullParameter(musidId, "musidId");
        this.LJFF.LIZIZ(musidId);
        C1234160i71 c1234160i71 = this.LJI;
        if (c1234160i71 != null) {
            c1234160i71.LJ();
        }
    }

    public final boolean LIZIZ(MusicBuzModel buzModel, boolean z, final InterfaceC20148213ll listener) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1DRX c1drxLJFF = IMusicExternalServiceKt.LIZ().LJFF();
        if (c1drxLJFF != null) {
            c1drxLJFF.start("MusicFetcher start");
        }
        C1234180i73 c1234180i73 = this.LJII;
        c1234180i73.getClass();
        final C1234160i71 c1234160i71 = new C1234160i71(c1234180i73);
        this.LJI = c1234160i71;
        InterfaceC20148213ll interfaceC20148213ll = new InterfaceC20148213ll(c1234160i71) { // from class: X.1DRV
            public final /* synthetic */ InterfaceC20148213ll LIZ;
            public final /* synthetic */ C1DRZ LIZJ;

            @Override // X.InterfaceC20148213ll
            public final void onCancel() {
                this.LIZ.onCancel();
            }

            @Override // X.InterfaceC20148213ll
            public final void onProgress(int i) {
                this.LIZ.onProgress(i);
            }

            @Override // X.InterfaceC20148213ll
            public final void onStart() {
                this.LIZ.onStart();
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZIZ(DownloadException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.LIZIZ.LIZIZ(error);
                this.LIZJ.LIZIZ();
            }

            {
                this.LIZJ = c1234160i71;
                this.LIZ = this.LIZIZ;
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                this.LIZIZ.LIZ(musicFile, musicWaveBean);
                this.LIZJ.LIZ();
            }
        };
        try {
            c1234160i71.LIZJ();
            return LIZJ(buzModel, interfaceC20148213ll, z);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.mus.n.mus51", "fet", "java/lang/Throwable", ProfileManager.VERSION);
                if (th instanceof BlockHookThrowableWrap) {
                    throw th.getRealThrowable();
                }
                throw th;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.mus.n.mus51", "fet", "java/lang/Throwable", ProfileManager.VERSION);
                C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetch music failed: ");
                sb.append(th2.getMessage());
                c1dqsLJIIJ.e(StringBuilderCache.release(sb));
                listener.LIZIZ(new DownloadException(-1314, th2.getMessage()));
                return false;
            }
        }
    }

    public final boolean LIZJ(MusicBuzModel buzModel, InterfaceC20148213ll interfaceC20148213ll, boolean z) {
        String strRelease;
        String uri;
        int source;
        String strLIZJ;
        String strLIZJ2;
        ArrayList arrayList;
        List<String> urlList;
        List<String> listFilterNotNull;
        String str = this.LIZLLL;
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        String mid = buzModel.getMusic().getMid();
        String str2 = "";
        if (mid == null) {
            mid = "";
        }
        UrlModel playUrl = buzModel.getMusic().getPlayUrl();
        if (playUrl == null) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UrlModel: ");
            sb.append(playUrl.getUrlList());
            strRelease = StringBuilderCache.release(sb);
        }
        UrlModel playUrl2 = buzModel.getMusic().getPlayUrl();
        List<String> urlList2 = null;
        if (playUrl2 != null) {
            uri = playUrl2.getUri();
        } else {
            uri = null;
        }
        C2259661DPt c2259661DPt = new C2259661DPt(mid, strRelease, C967460bAr.LIZ(uri), interfaceC20148213ll, str);
        Lazy lazy = MusicBaseUtil.LIZ;
        if (!MusicBaseUtil.LIZ(buzModel, this.LJ, this.LIZ, false)) {
            return false;
        }
        if (TextUtils.isEmpty(buzModel.getMusic().getMid())) {
            C1234190i74.LIZ.LJFF().LJJIIJZLJL(this.LIZLLL);
            C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MusicFetcher music id is empty, name: ");
            String musicName = buzModel.getMusic().getMusicName();
            if (musicName == null) {
                musicName = "";
            }
            sb2.append(musicName);
            sb2.append(", artist: ");
            String authorName = buzModel.getMusic().getAuthorName();
            if (authorName != null) {
                str2 = authorName;
            }
            sb2.append(str2);
            c1dqsLJIIJ.e(StringBuilderCache.release(sb2));
            return false;
        }
        if (!buzModel.isOnlineMusic()) {
            IMusicExternalServiceKt.LIZ().LJIIJ().e("MusicFetcher download not online music");
            return false;
        }
        C1DQB.LIZIZ(buzModel);
        MusicProviderConfig musicProviderConfig = MusicProviderConfig.getInstance();
        UrlModel playUrl3 = buzModel.getMusic().getPlayUrl();
        String mid2 = buzModel.getMusic().getMid();
        musicProviderConfig.getClass();
        String musicDownloadPath = MusicProviderConfig.LIZJ(playUrl3, mid2);
        String mid3 = buzModel.getMusic().getMid();
        String strLJI = C2259911DQs.LJI(buzModel.getMusic().getPlayUrl());
        String strLJI2 = C2259911DQs.LJI(buzModel.getMusic().getStrongBeatUrl());
        Music music = buzModel.getMusic();
        if (music != null) {
            source = music.getSource();
        } else {
            source = -1;
        }
        C1234190i74.LIZ.LJFF().LJJJ(mid3, this.LIZLLL, strLJI, strLJI2);
        C1DQS c1dqsLJIIJ2 = IMusicExternalServiceKt.LIZ().LJIIJ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.LIZLLL);
        sb3.append(", MusicDownloadStart: musicId=");
        sb3.append(mid3);
        sb3.append(", url=");
        sb3.append(strLJI);
        sb3.append(", musicSource=");
        sb3.append(source);
        c1dqsLJIIJ2.LIZLLL(StringBuilderCache.release(sb3));
        C1DRT taskPool = this.LJFF;
        boolean z2 = this.LIZIZ;
        Intrinsics.checkNotNullParameter(taskPool, "taskPool");
        Intrinsics.checkNotNullParameter(musicDownloadPath, "musicDownloadPath");
        C1DQS c1dqsLJIIJ3 = IMusicExternalServiceKt.LIZ().LJIIJ();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[BeatDownload] downloadBeatFile2: musicTitle: ");
        sb4.append(buzModel.getMusic().getMusicName());
        c1dqsLJIIJ3.d(StringBuilderCache.release(sb4));
        UrlModel strongBeatUrl = buzModel.getMusic().getStrongBeatUrl();
        String extra = buzModel.getMusic().getExtra();
        String mid4 = buzModel.getMusic().getMid();
        if (mid4 == null) {
            mid4 = "";
        }
        final C1DRS c1drs = new C1DRS(this.LJ, buzModel, new MainThreadMusicDownloadListener(c2259661DPt), C2260081DRj.LIZ(strongBeatUrl, extra, mid4, taskPool, musicDownloadPath, z2, z), this.LIZJ, this.LIZ, this.LIZLLL);
        C1DRT pool = this.LJFF;
        Intrinsics.checkNotNullParameter(pool, "pool");
        c1drs.LJIILL = pool;
        if (c1drs.LIZ.isPlayUrlValid()) {
            c1drs.LIZIZ.onStart();
            c1drs.LJIILIIL = System.currentTimeMillis();
            MusicProviderConfig.getInstance().getClass();
            String strLIZ = MusicProviderConfig.LIZ();
            if (!FileUtils.LIZ(strLIZ)) {
                FileUtils.LIZJ(strLIZ, false);
            }
            UrlModel playUrl4 = c1drs.LIZ.getMusic().getPlayUrl();
            if (playUrl4 != null) {
                strLIZJ = C2259911DQs.LIZJ(playUrl4);
            } else {
                strLIZJ = null;
            }
            String mid5 = c1drs.LIZ.getMusic().getMid();
            if (mid5 != null) {
                str2 = mid5;
            }
            String strLJFF = C2259911DQs.LJFF(strLIZJ, str2, c1drs.LJIIIZ);
            String str3 = c1drs.LJI;
            String str4 = c1drs.LJII;
            C1DNW.LIZ.getClass();
            c1drs.LJIIL = Boolean.valueOf(C2259911DQs.LIZIZ(strLJFF, str3, str4, "download"));
            if (c1drs.LIZ.getMusic().isNeedSetCookie()) {
                MusicBuzModel musicBuzModel = c1drs.LIZ;
                String str5 = c1drs.LJ;
                Boolean bool = c1drs.LJIIL;
                Intrinsics.checkNotNullParameter(musicBuzModel, "<this>");
                if (musicBuzModel.isPlayUrlValid()) {
                    UrlModel playUrl5 = musicBuzModel.getMusic().getPlayUrl();
                    if (playUrl5 != null && (urlList = playUrl5.getUrlList()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(urlList)) != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
                        for (String string : listFilterNotNull) {
                            if (musicBuzModel.getMusic().isNeedSetCookie() && StringsKt__StringsJVMKt.startsWith$default(string, "http://", false, 2, null)) {
                                C1234190i74.LIZ.LJFF().LJJJJI(bool, musicBuzModel.getMusic().getMid(), C2259911DQs.LJI(musicBuzModel.getMusic().getPlayUrl()), str5);
                            } else {
                                HttpUrl httpUrl = HttpUrl.parse(string);
                                if (httpUrl != null && httpUrl.queryParameter("ss_is_p_v_ss") == null) {
                                    HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
                                    builderNewBuilder.setQueryParameter("ss_is_p_v_ss", ProfileManager.VERSION);
                                    string = builderNewBuilder.toString();
                                }
                                Intrinsics.checkNotNull(string);
                            }
                            arrayList.add(string);
                        }
                    } else {
                        arrayList = null;
                    }
                    UrlModel playUrl6 = musicBuzModel.getMusic().getPlayUrl();
                    if (playUrl6 != null) {
                        playUrl6.setUrlList(arrayList);
                    }
                }
            }
            TTMusicFileLoader tTMusicFileLoader = c1drs.LJIIJJI;
            UrlModel playUrl7 = c1drs.LIZ.getMusic().getPlayUrl();
            if (playUrl7 != null) {
                strLIZJ2 = C2259911DQs.LIZJ(playUrl7);
            } else {
                strLIZJ2 = null;
            }
            boolean zIsNeedSetCookie = c1drs.LIZ.getMusic().isNeedSetCookie();
            UrlModel playUrl8 = c1drs.LIZ.getMusic().getPlayUrl();
            if (playUrl8 != null) {
                urlList2 = playUrl8.getUrlList();
            }
            tTMusicFileLoader.LJ(strLJFF, strLIZJ2, zIsNeedSetCookie, C0G0D.LIZ(urlList2), new InterfaceC20148213ll() { // from class: com.ss.android.ugc.musicprovider.download.MusicFileDownloadTaskV2$createListener$1
                @Override // X.InterfaceC20148213ll
                public final void onCancel() {
                    C1DRS c1drs2 = c1drs;
                    C1DRT c1drt = c1drs2.LJIILL;
                    if (c1drt != null) {
                        c1drt.LIZLLL(c1drs2.LJI, c1drs2);
                    }
                }

                @Override // X.InterfaceC20148213ll
                public final void onStart() {
                    C1DRS c1drs2 = c1drs;
                    C1DRT c1drt = c1drs2.LJIILL;
                    if (c1drt != null) {
                        c1drt.LIZ(c1drs2.LJI, c1drs2);
                    }
                    C1DQS c1dqsLJIIJ4 = IMusicExternalServiceKt.LIZ().LJIIJ();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Download Music start, id: ");
                    sb5.append(c1drs.LJI);
                    sb5.append(" time: ");
                    sb5.append(System.currentTimeMillis());
                    c1dqsLJIIJ4.d(StringBuilderCache.release(sb5));
                }

                @Override // X.InterfaceC20148213ll
                public final void onProgress(int i) {
                    C1DRS c1drs2 = c1drs;
                    if (c1drs2.LJIIJ) {
                        if (i > 99) {
                            c1drs2.LIZIZ.onProgress(99);
                            return;
                        } else {
                            c1drs2.LIZIZ.onProgress(i);
                            return;
                        }
                    }
                    c1drs2.LIZIZ.onProgress(i);
                }

                @Override // X.InterfaceC20148213ll
                public final void LIZIZ(DownloadException exception) {
                    String strLJI3;
                    UrlModel playUrl9;
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    Music music2 = c1drs.LIZ.getMusic();
                    if (music2 == null || (playUrl9 = music2.getPlayUrl()) == null || (strLJI3 = C2259911DQs.LJI(playUrl9)) == null) {
                        strLJI3 = "empty";
                    }
                    C1DQS c1dqsLJIIJ4 = IMusicExternalServiceKt.LIZ().LJIIJ();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Download Music onFailed, id: ");
                    sb5.append(c1drs.LJI);
                    sb5.append(" ，errorCode: ");
                    sb5.append(exception.getErrorCode());
                    sb5.append(", errorMsg: ");
                    sb5.append(exception.getErrorMsg());
                    sb5.append(", downloadUrl: ");
                    sb5.append(strLJI3);
                    c1dqsLJIIJ4.e(StringBuilderCache.release(sb5));
                    C1DRS c1drs2 = c1drs;
                    boolean zLIZLLL = C2259911DQs.LIZLLL(exception);
                    c1drs2.getClass();
                    RunOnThreadKt.LIZ(new ALambdaS158S0110000_48(c1drs2, zLIZLLL, 5));
                    c1drs.onDownloadFailEvent(Integer.valueOf(exception.getErrorCode()), exception.getErrorMsg(), exception.getErrorUrl(), 0, 0L, "");
                    C1DRS c1drs3 = c1drs;
                    c1drs3.LIZIZ.LIZIZ(c1drs3.LIZ(Integer.valueOf(exception.getErrorCode())));
                    C1DRS c1drs4 = c1drs;
                    C1DRT c1drt = c1drs4.LJIILL;
                    if (c1drt != null) {
                        c1drt.LIZLLL(c1drs4.LJI, c1drs4);
                    }
                }

                @Override // X.InterfaceC20148213ll
                public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                    long j;
                    long length;
                    Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C1DRS c1drs2 = c1drs;
                    long j2 = c1drs2.LJIILIIL;
                    if (j2 < 0) {
                        j = -1;
                    } else {
                        j = jCurrentTimeMillis - j2;
                    }
                    C1DRX c1drx = c1drs2.LJIILJJIL;
                    if (c1drx != null) {
                        c1drx.step("av_music_download", "fetch onSuccess");
                    }
                    C1DQS c1dqsLJIIJ4 = IMusicExternalServiceKt.LIZ().LJIIJ();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Download Music onsuccess, id: ");
                    sb5.append(c1drs.LJI);
                    sb5.append(" ，duration: ");
                    sb5.append(j);
                    c1dqsLJIIJ4.d(StringBuilderCache.release(sb5));
                    String strLIZJ3 = null;
                    if (!TextUtils.isEmpty(musicFile) && new File(musicFile).exists()) {
                        c1drs.getClass();
                        try {
                            length = new File(musicFile).length();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.mus.do.mus66", "gfisi", "java/lang/Exception", ProfileManager.VERSION);
                            IMusicExternalServiceKt.LIZ().LJIIJ().LIZ("Download Music, getFileSize fail " + e.getMessage());
                            length = -1;
                        }
                        C1DQS c1dqsLJIIJ5 = IMusicExternalServiceKt.LIZ().LJIIJ();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("Download Music key=");
                        UrlModel playUrl9 = c1drs.LIZ.getMusic().getPlayUrl();
                        if (playUrl9 != null) {
                            strLIZJ3 = C2259911DQs.LIZJ(playUrl9);
                        }
                        String mid6 = c1drs.LIZ.getMusic().getMid();
                        if (mid6 == null) {
                            mid6 = "";
                        }
                        sb6.append(C2259911DQs.LJFF(strLIZJ3, mid6, c1drs.LJIIIZ));
                        sb6.append(" path=");
                        sb6.append(musicFile);
                        c1dqsLJIIJ5.d(StringBuilderCache.release(sb6));
                        IMusicExternalServiceKt.LIZ().LJIIIIZZ().LIZ(musicFile, new ALambdaS1S1200300_48(c1drs, j, length, musicFile, this, jCurrentTimeMillis, 1));
                        return;
                    }
                    C1DRS c1drs3 = c1drs;
                    c1drs3.getClass();
                    RunOnThreadKt.LIZ(new ALambdaS158S0110000_48(c1drs3, false, 5));
                    C1DQS c1dqsLJIIJ6 = IMusicExternalServiceKt.LIZ().LJIIJ();
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("Download Music FILE_NOT_EXIST, id: ");
                    sb7.append(c1drs.LJI);
                    sb7.append(" ，duration: ");
                    sb7.append(j);
                    c1dqsLJIIJ6.d(StringBuilderCache.release(sb7));
                    c1drs.onDownloadFailEvent(1063, "file not exist", "", 0, 0L, "");
                    C1DRS c1drs4 = c1drs;
                    c1drs4.LIZIZ.LIZIZ(c1drs4.LIZ(1063));
                }
            });
            return true;
        }
        return true;
    }

    public C1DRO(boolean z, boolean z2, boolean z3, String str) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = str;
        Context applicationContext = IMusicExternalServiceKt.LIZ().LIZIZ().getApplication().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.LJ = applicationContext;
        this.LJFF = new C1DRT();
        this.LJII = new C1234180i73();
    }

    public /* synthetic */ C1DRO(boolean z, boolean z2, boolean z3, String str, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? null : str);
    }
}
