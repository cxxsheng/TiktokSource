package X;

import X.C1DQS;
import X.C1DRQ;
import X.C1DRR;
import X.C1DRT;
import X.C1DRW;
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
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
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
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS158S0110000_48;
import kotlin.jvm.internal.ALambdaS1S1200300_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.HttpUrl;

/* renamed from: X.1DRP, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DRP {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final Context LJ;
    public final C1DRT LJFF;
    public C1234160i71 LJI;
    public final C1234180i73 LJII;

    public final void LIZLLL() {
        this.LJFF.LIZJ();
        C1234160i71 c1234160i71 = this.LJI;
        if (c1234160i71 != null) {
            c1234160i71.LJ();
        }
    }

    public final void LIZJ(UrlModel urlModel, InterfaceC20148213ll listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (urlModel == null) {
            listener.LIZIZ(new DownloadException(-1, "url is null"));
            return;
        }
        final C1DRQ c1drq = new C1DRQ(this.LJ, urlModel, listener);
        C1DRT pool = this.LJFF;
        Intrinsics.checkNotNullParameter(pool, "pool");
        c1drq.LJIIJ = pool;
        C1234190i74.LIZ.LJFF().LJIILIIL(c1drq.LJ);
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Download Ktv Audio MusicDownloadStart:  url=");
        sb.append(c1drq.LJ);
        sb.append(',');
        c1dqsLJIIJ.LIZLLL(StringBuilderCache.release(sb));
        c1drq.LIZIZ.onStart();
        c1drq.LJIIIIZZ = System.currentTimeMillis();
        MusicProviderConfig.getInstance().getClass();
        String strLIZ = MusicProviderConfig.LIZ();
        boolean z = false;
        if (!FileUtils.LIZ(strLIZ)) {
            FileUtils.LIZJ(strLIZ, false);
        }
        String downloadKey = c1drq.LJFF;
        Intrinsics.checkNotNullExpressionValue(downloadKey, "downloadKey");
        String strLIZ2 = C20063913Vq.LIZ(downloadKey);
        MusicProviderConfig.getInstance().getClass();
        File file = new File(MusicProviderConfig.LIZ(), strLIZ2);
        if (file.exists() && file.isFile()) {
            z = true;
        }
        c1drq.LJII = Boolean.valueOf(z);
        TTMusicFileLoader tTMusicFileLoader = c1drq.LJI;
        String downloadKey2 = c1drq.LJFF;
        Intrinsics.checkNotNullExpressionValue(downloadKey2, "downloadKey");
        tTMusicFileLoader.LJ(downloadKey2, C2259911DQs.LIZJ(c1drq.LIZ), false, C0G0D.LIZ(c1drq.LIZ.getUrlList()), new InterfaceC20148213ll() { // from class: com.ss.android.ugc.aweme.ktv.download.KtvFileDownloadTask$createListener$1
            @Override // X.InterfaceC20148213ll
            public final void onCancel() {
                C1DRQ c1drq2 = c1drq;
                C1DRT c1drt = c1drq2.LJIIJ;
                if (c1drt != null) {
                    String str = c1drq2.LJFF;
                    Intrinsics.checkNotNullExpressionValue(str, "access$getDownloadKey$p(...)");
                    c1drt.LIZLLL(str, c1drq);
                }
            }

            @Override // X.InterfaceC20148213ll
            public final void onStart() {
                C1DRQ c1drq2 = c1drq;
                C1DRT c1drt = c1drq2.LJIIJ;
                if (c1drt != null) {
                    String str = c1drq2.LJFF;
                    Intrinsics.checkNotNullExpressionValue(str, "access$getDownloadKey$p(...)");
                    c1drt.LIZ(str, c1drq);
                }
                C1DQS c1dqsLJIIJ2 = IMusicExternalServiceKt.LIZ().LJIIJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Download Ktv Audio start, id: ");
                sb2.append(c1drq.LJFF);
                sb2.append(" time: ");
                sb2.append(System.currentTimeMillis());
                c1dqsLJIIJ2.d(StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC20148213ll
            public final void onProgress(int i) {
                c1drq.LIZIZ.onProgress(i);
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZIZ(DownloadException exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                String strLJI = C2259911DQs.LJI(c1drq.LIZ);
                C1DQS c1dqsLJIIJ2 = IMusicExternalServiceKt.LIZ().LJIIJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Download Ktv Audio onFailed, id: ");
                sb2.append(c1drq.LJFF);
                sb2.append(" ，errorCode: ");
                sb2.append(exception.getErrorCode());
                sb2.append(", errorMsg: ");
                sb2.append(exception.getErrorMsg());
                sb2.append(", downloadUrl: ");
                sb2.append(strLJI);
                c1dqsLJIIJ2.e(StringBuilderCache.release(sb2));
                C1DRQ c1drq2 = c1drq;
                boolean zLIZLLL = C2259911DQs.LIZLLL(exception);
                c1drq2.getClass();
                RunOnThreadKt.LIZ(new ALambdaS158S0110000_48(c1drq2, zLIZLLL, 1));
                c1drq.onDownloadFailEvent(Integer.valueOf(exception.getErrorCode()), exception.getErrorMsg(), exception.getErrorUrl(), 0, 0L, "");
                C1DRQ c1drq3 = c1drq;
                c1drq3.LIZIZ.LIZIZ(c1drq3.LIZ(Integer.valueOf(exception.getErrorCode())));
                C1DRQ c1drq4 = c1drq;
                C1DRT c1drt = c1drq4.LJIIJ;
                if (c1drt != null) {
                    String str = c1drq4.LJFF;
                    Intrinsics.checkNotNullExpressionValue(str, "access$getDownloadKey$p(...)");
                    c1drt.LIZLLL(str, c1drq);
                }
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZ(final String musicFile, MusicWaveBean musicWaveBean) {
                final long j;
                final long length;
                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1DRQ c1drq2 = c1drq;
                long j2 = c1drq2.LJIIIIZZ;
                if (j2 < 0) {
                    j = -1;
                } else {
                    j = jCurrentTimeMillis - j2;
                }
                C1DRX c1drx = c1drq2.LJIIIZ;
                if (c1drx != null) {
                    c1drx.step("av_ktv_audio_download", "fetch onSuccess");
                }
                C1DQS c1dqsLJIIJ2 = IMusicExternalServiceKt.LIZ().LJIIJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Download Ktv Audio onsuccess, id: ");
                sb2.append(c1drq.LJFF);
                sb2.append(" ，duration: ");
                sb2.append(j);
                c1dqsLJIIJ2.d(StringBuilderCache.release(sb2));
                if (!FileUtils.LIZ(musicFile)) {
                    C1DRQ c1drq3 = c1drq;
                    c1drq3.getClass();
                    RunOnThreadKt.LIZ(new ALambdaS158S0110000_48(c1drq3, false, 1));
                    C1DQS c1dqsLJIIJ3 = IMusicExternalServiceKt.LIZ().LJIIJ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Download Ktv Audio FILE_NOT_EXIST, id: ");
                    sb3.append(c1drq.LJFF);
                    sb3.append(" ，duration: ");
                    sb3.append(j);
                    c1dqsLJIIJ3.d(StringBuilderCache.release(sb3));
                    c1drq.onDownloadFailEvent(1063, "file not exist", "", 0, 0L, "");
                    C1DRQ c1drq4 = c1drq;
                    c1drq4.LIZIZ.LIZIZ(c1drq4.LIZ(1063));
                    return;
                }
                c1drq.getClass();
                try {
                    length = new File(musicFile).length();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kt.do.ktv31", "gfisi", "java/lang/Exception", ProfileManager.VERSION);
                    IMusicExternalServiceKt.LIZ().LJIIJ().LIZ("Download Ktv Audio, getFileSize fail " + e.getMessage());
                    length = -1;
                }
                C1DQS c1dqsLJIIJ4 = IMusicExternalServiceKt.LIZ().LJIIJ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Download Ktv Audio key=");
                sb4.append(c1drq.LJFF);
                sb4.append(" path=");
                sb4.append(musicFile);
                c1dqsLJIIJ4.d(StringBuilderCache.release(sb4));
                C1DRW c1drwLJIIIIZZ = IMusicExternalServiceKt.LIZ().LJIIIIZZ();
                final C1DRQ c1drq5 = c1drq;
                c1drwLJIIIIZZ.LIZ(musicFile, new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.ktv.download.KtvFileDownloadTask$createListener$1$onSuccess$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        int iIntValue = num.intValue();
                        C1DRX c1drx2 = c1drq5.LJIIIZ;
                        if (c1drx2 != null) {
                            c1drx2.step("av_ktv_audio_download", "music audioLegal");
                        }
                        if (iIntValue < 0) {
                            C1DRQ c1drq6 = c1drq5;
                            c1drq6.getClass();
                            RunOnThreadKt.LIZ(new ALambdaS158S0110000_48(c1drq6, false, 1));
                            C1DQS c1dqsLJIIJ5 = IMusicExternalServiceKt.LIZ().LJIIJ();
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("Download Ktv Audio AUDIO_VE_ERROR, id: ");
                            sb5.append(c1drq5.LJFF);
                            sb5.append(" ，duration: ");
                            sb5.append(j);
                            c1dqsLJIIJ5.d(StringBuilderCache.release(sb5));
                            c1drq5.onDownloadFailEvent(-2, "", "", iIntValue, length, FileUtils.LJIIIIZZ(musicFile));
                            C1DRQ c1drq7 = c1drq5;
                            c1drq7.LIZIZ.LIZIZ(c1drq7.LIZ(-2));
                        } else {
                            c1drq5.onDownloadSuccessEvent("", j, length);
                            C1DRX c1drx3 = c1drq5.LJIIIZ;
                            if (c1drx3 != null) {
                                c1drx3.LIZ("av_ktv_audio_download");
                            }
                            C1DRQ c1drq8 = c1drq5;
                            C1DRT c1drt = c1drq8.LJIIJ;
                            if (c1drt != null) {
                                String str = c1drq8.LJFF;
                                Intrinsics.checkNotNullExpressionValue(str, "access$getDownloadKey$p(...)");
                                c1drt.LIZLLL(str, c1drq5);
                            }
                            c1drq5.LIZIZ.LIZ(musicFile, null);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        });
    }

    public final boolean LIZ(MusicModel musicModel, final InterfaceC20148213ll listener, boolean z) {
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1DRX c1drxLJFF = IMusicExternalServiceKt.LIZ().LJFF();
        if (c1drxLJFF != null) {
            c1drxLJFF.start("MusicFetcher start");
        }
        C1234180i73 c1234180i73 = this.LJII;
        c1234180i73.getClass();
        final C1234160i71 c1234160i71 = new C1234160i71(c1234180i73);
        this.LJI = c1234160i71;
        InterfaceC20148213ll interfaceC20148213ll = new InterfaceC20148213ll(c1234160i71) { // from class: X.1DRU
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
            return LIZIZ(musicModel, interfaceC20148213ll, z);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.mus.n.mus47", "fet", "java/lang/Throwable", ProfileManager.VERSION);
                if (th instanceof BlockHookThrowableWrap) {
                    throw th.getRealThrowable();
                }
                throw th;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.mus.n.mus47", "fet", "java/lang/Throwable", ProfileManager.VERSION);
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

    public final boolean LIZIZ(MusicModel musicModel, InterfaceC20148213ll interfaceC20148213ll, boolean z) {
        String strRelease;
        int source;
        List<String> listFilterNotNull;
        String str = this.LIZLLL;
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        String musicId = musicModel.getMusicId();
        Intrinsics.checkNotNullExpressionValue(musicId, "getMusicId(...)");
        UrlModel url = musicModel.getUrl();
        String str2 = "";
        if (url == null) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UrlModel: ");
            sb.append(url.getUrlList());
            strRelease = StringBuilderCache.release(sb);
        }
        C2259661DPt c2259661DPt = new C2259661DPt(musicId, strRelease, C967460bAr.LIZ(musicModel.getUri()), interfaceC20148213ll, str);
        Lazy lazy = MusicBaseUtil.LIZ;
        MusicBuzModel.Companion.getClass();
        if (!MusicBaseUtil.LIZ(C2259771DQe.LIZIZ(musicModel), this.LJ, this.LIZ, false)) {
            return false;
        }
        if (TextUtils.isEmpty(musicModel.getMusicId())) {
            C1234190i74.LIZ.LJFF().LJJIIJZLJL(this.LIZLLL);
            C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MusicFetcher music id is empty, name: ");
            String name = musicModel.getName();
            if (name == null) {
                name = "";
            }
            sb2.append(name);
            sb2.append(", artist: ");
            String singer = musicModel.getSinger();
            if (singer != null) {
                str2 = singer;
            }
            sb2.append(str2);
            c1dqsLJIIJ.e(StringBuilderCache.release(sb2));
            return false;
        }
        if (musicModel.getMusicType() == MusicModel.MusicType.ONLINE) {
            ArrayList arrayList = null;
            if (IMusicExternalServiceKt.LIZ().LJIIIZ().isNeedToSwitchToHttps()) {
                UrlModel url2 = musicModel.getUrl();
                if (url2 != null) {
                    C1DQB.LIZ(url2);
                } else {
                    url2 = null;
                }
                musicModel.setUrl(url2);
                UrlModel strongBeatUrl = musicModel.getStrongBeatUrl();
                if (strongBeatUrl != null) {
                    C1DQB.LIZ(strongBeatUrl);
                } else {
                    strongBeatUrl = null;
                }
                musicModel.setStrongBeatUrl(strongBeatUrl);
            }
            MusicProviderConfig musicProviderConfig = MusicProviderConfig.getInstance();
            UrlModel url3 = musicModel.getUrl();
            String musicId2 = musicModel.getMusicId();
            musicProviderConfig.getClass();
            String musicDownloadPath = MusicProviderConfig.LIZJ(url3, musicId2);
            String musicId3 = musicModel.getMusicId();
            String strLJI = C2259911DQs.LJI(musicModel.getUrl());
            String strLJI2 = C2259911DQs.LJI(musicModel.getStrongBeatUrl());
            Music music = musicModel.getMusic();
            if (music != null) {
                source = music.getSource();
            } else {
                source = -1;
            }
            C1234190i74.LIZ.LJFF().LJJJ(musicId3, this.LIZLLL, strLJI, strLJI2);
            C1DQS c1dqsLJIIJ2 = IMusicExternalServiceKt.LIZ().LJIIJ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LIZLLL);
            sb3.append(", MusicDownloadStart: musicId=");
            sb3.append(musicId3);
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
            sb4.append("[BeatDownload] downloadBeatFile1 musicTitle: ");
            sb4.append(musicModel.getTitle());
            c1dqsLJIIJ3.d(StringBuilderCache.release(sb4));
            UrlModel strongBeatUrl2 = musicModel.getStrongBeatUrl();
            String extra = musicModel.getExtra();
            String musicId4 = musicModel.getMusicId();
            Intrinsics.checkNotNullExpressionValue(musicId4, "getMusicId(...)");
            final C1DRR c1drr = new C1DRR(this.LJ, musicModel, new MainThreadMusicDownloadListener(c2259661DPt), C2260081DRj.LIZ(strongBeatUrl2, extra, musicId4, taskPool, musicDownloadPath, z2, z), this.LIZJ, this.LIZ, this.LIZLLL);
            C1DRT pool = this.LJFF;
            Intrinsics.checkNotNullParameter(pool, "pool");
            c1drr.LJIILL = pool;
            if (c1drr.LIZ.isPlayUrlValid()) {
                c1drr.LIZIZ.onStart();
                c1drr.LJIILIIL = System.currentTimeMillis();
                MusicProviderConfig.getInstance().getClass();
                String strLIZ = MusicProviderConfig.LIZ();
                if (!FileUtils.LIZ(strLIZ)) {
                    FileUtils.LIZJ(strLIZ, false);
                }
                UrlModel url4 = c1drr.LIZ.getUrl();
                Intrinsics.checkNotNullExpressionValue(url4, "getUrl(...)");
                String strLIZJ = C2259911DQs.LIZJ(url4);
                String musicId5 = c1drr.LIZ.getMusicId();
                Intrinsics.checkNotNullExpressionValue(musicId5, "getMusicId(...)");
                String strLJFF = C2259911DQs.LJFF(strLIZJ, musicId5, c1drr.LJIIIZ);
                String str3 = c1drr.LJI;
                String str4 = c1drr.LJII;
                C1DNW.LIZ.getClass();
                c1drr.LJIIL = Boolean.valueOf(C2259911DQs.LIZIZ(strLJFF, str3, str4, "download"));
                if (c1drr.LIZ.isNeedSetCookie()) {
                    MusicModel musicModel2 = c1drr.LIZ;
                    String str5 = c1drr.LJ;
                    Boolean bool = c1drr.LJIIL;
                    Intrinsics.checkNotNullParameter(musicModel2, "<this>");
                    if (musicModel2.isPlayUrlValid()) {
                        List<String> urlList = musicModel2.getUrl().getUrlList();
                        if (urlList != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(urlList)) != null) {
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
                            for (String string : listFilterNotNull) {
                                if (musicModel2.isNeedSetCookie() && StringsKt__StringsJVMKt.startsWith$default(string, "http://", false, 2, null)) {
                                    C1234190i74.LIZ.LJFF().LJJJJI(bool, musicModel2.getMusicId(), C2259911DQs.LJI(musicModel2.getUrl()), str5);
                                } else {
                                    HttpUrl httpUrl = HttpUrl.parse(string);
                                    if (httpUrl != null && httpUrl.queryParameter("ss_is_p_v_ss") == null) {
                                        HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
                                        builderNewBuilder.setQueryParameter("ss_is_p_v_ss", ProfileManager.VERSION);
                                        string = builderNewBuilder.toString();
                                    }
                                    Intrinsics.checkNotNull(string);
                                }
                                arrayList2.add(string);
                            }
                            arrayList = arrayList2;
                        }
                        musicModel2.getUrl().setUrlList(arrayList);
                    }
                }
                TTMusicFileLoader tTMusicFileLoader = c1drr.LJIIJJI;
                UrlModel url5 = c1drr.LIZ.getUrl();
                Intrinsics.checkNotNullExpressionValue(url5, "getUrl(...)");
                tTMusicFileLoader.LJ(strLJFF, C2259911DQs.LIZJ(url5), c1drr.LIZ.isNeedSetCookie(), C0G0D.LIZ(c1drr.LIZ.getUrl().getUrlList()), new InterfaceC20148213ll() { // from class: com.ss.android.ugc.musicprovider.download.MusicFileDownloadTask$createListener$1
                    @Override // X.InterfaceC20148213ll
                    public final void onCancel() {
                        C1DRR c1drr2 = c1drr;
                        C1DRT c1drt = c1drr2.LJIILL;
                        if (c1drt != null) {
                            String str6 = c1drr2.LJI;
                            Intrinsics.checkNotNullExpressionValue(str6, "access$getMusicId$p(...)");
                            c1drt.LIZLLL(str6, c1drr);
                        }
                    }

                    @Override // X.InterfaceC20148213ll
                    public final void onStart() {
                        C1DRR c1drr2 = c1drr;
                        C1DRT c1drt = c1drr2.LJIILL;
                        if (c1drt != null) {
                            String str6 = c1drr2.LJI;
                            Intrinsics.checkNotNullExpressionValue(str6, "access$getMusicId$p(...)");
                            c1drt.LIZ(str6, c1drr);
                        }
                        C1DQS c1dqsLJIIJ4 = IMusicExternalServiceKt.LIZ().LJIIJ();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("Download Music start, id: ");
                        sb5.append(c1drr.LJI);
                        sb5.append(" time: ");
                        sb5.append(System.currentTimeMillis());
                        c1dqsLJIIJ4.d(StringBuilderCache.release(sb5));
                    }

                    @Override // X.InterfaceC20148213ll
                    public final void onProgress(int i) {
                        C1DRR c1drr2 = c1drr;
                        if (c1drr2.LJIIJ) {
                            if (i > 99) {
                                c1drr2.LIZIZ.onProgress(99);
                                return;
                            } else {
                                c1drr2.LIZIZ.onProgress(i);
                                return;
                            }
                        }
                        c1drr2.LIZIZ.onProgress(i);
                    }

                    @Override // X.InterfaceC20148213ll
                    public final void LIZIZ(DownloadException exception) {
                        String strLJI3;
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        UrlModel url6 = c1drr.LIZ.getUrl();
                        if (url6 == null || (strLJI3 = C2259911DQs.LJI(url6)) == null) {
                            strLJI3 = "empty";
                        }
                        C1DQS c1dqsLJIIJ4 = IMusicExternalServiceKt.LIZ().LJIIJ();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("Download Music onFailed, id: ");
                        sb5.append(c1drr.LJI);
                        sb5.append(" ，errorCode: ");
                        sb5.append(exception.getErrorCode());
                        sb5.append(", errorMsg: ");
                        sb5.append(exception.getErrorMsg());
                        sb5.append(", downloadUrl: ");
                        sb5.append(strLJI3);
                        c1dqsLJIIJ4.e(StringBuilderCache.release(sb5));
                        C1DRR c1drr2 = c1drr;
                        boolean zLIZLLL = C2259911DQs.LIZLLL(exception);
                        c1drr2.getClass();
                        RunOnThreadKt.LIZ(new ALambdaS158S0110000_48(c1drr2, zLIZLLL, 4));
                        c1drr.onDownloadFailEvent(Integer.valueOf(exception.getErrorCode()), exception.getErrorMsg(), exception.getErrorUrl(), 0, 0L, "");
                        C1DRR c1drr3 = c1drr;
                        c1drr3.LIZIZ.LIZIZ(c1drr3.LIZ(Integer.valueOf(exception.getErrorCode())));
                        C1DRR c1drr4 = c1drr;
                        C1DRT c1drt = c1drr4.LJIILL;
                        if (c1drt != null) {
                            String str6 = c1drr4.LJI;
                            Intrinsics.checkNotNullExpressionValue(str6, "access$getMusicId$p(...)");
                            c1drt.LIZLLL(str6, c1drr);
                        }
                    }

                    @Override // X.InterfaceC20148213ll
                    public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                        long j;
                        long length;
                        Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C1DRR c1drr2 = c1drr;
                        long j2 = c1drr2.LJIILIIL;
                        if (j2 < 0) {
                            j = -1;
                        } else {
                            j = jCurrentTimeMillis - j2;
                        }
                        C1DRX c1drx = c1drr2.LJIILJJIL;
                        if (c1drx != null) {
                            c1drx.step("av_music_download", "fetch onSuccess");
                        }
                        C1DQS c1dqsLJIIJ4 = IMusicExternalServiceKt.LIZ().LJIIJ();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("Download Music onsuccess, id: ");
                        sb5.append(c1drr.LJI);
                        sb5.append(" ，duration: ");
                        sb5.append(j);
                        c1dqsLJIIJ4.d(StringBuilderCache.release(sb5));
                        if (!FileUtils.LIZ(musicFile)) {
                            C1DRR c1drr3 = c1drr;
                            c1drr3.getClass();
                            RunOnThreadKt.LIZ(new ALambdaS158S0110000_48(c1drr3, false, 4));
                            C1DQS c1dqsLJIIJ5 = IMusicExternalServiceKt.LIZ().LJIIJ();
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("Download Music FILE_NOT_EXIST, id: ");
                            sb6.append(c1drr.LJI);
                            sb6.append(" ，duration: ");
                            sb6.append(j);
                            c1dqsLJIIJ5.d(StringBuilderCache.release(sb6));
                            c1drr.onDownloadFailEvent(1063, "file not exist", "", 0, 0L, "");
                            C1DRR c1drr4 = c1drr;
                            c1drr4.LIZIZ.LIZIZ(c1drr4.LIZ(1063));
                            return;
                        }
                        c1drr.getClass();
                        try {
                            length = new File(musicFile).length();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.mus.do.mus113", "gfisi", "java/lang/Exception", ProfileManager.VERSION);
                            IMusicExternalServiceKt.LIZ().LJIIJ().LIZ("Download Music, getFileSize fail " + e.getMessage());
                            length = -1;
                        }
                        C1DQS c1dqsLJIIJ6 = IMusicExternalServiceKt.LIZ().LJIIJ();
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("Download Music key=");
                        UrlModel url6 = c1drr.LIZ.getUrl();
                        Intrinsics.checkNotNullExpressionValue(url6, "getUrl(...)");
                        String strLIZJ2 = C2259911DQs.LIZJ(url6);
                        String musicId6 = c1drr.LIZ.getMusicId();
                        Intrinsics.checkNotNullExpressionValue(musicId6, "getMusicId(...)");
                        sb7.append(C2259911DQs.LJFF(strLIZJ2, musicId6, c1drr.LJIIIZ));
                        sb7.append(" path=");
                        sb7.append(musicFile);
                        c1dqsLJIIJ6.d(StringBuilderCache.release(sb7));
                        IMusicExternalServiceKt.LIZ().LJIIIIZZ().LIZ(musicFile, new ALambdaS1S1200300_48(c1drr, j, length, musicFile, this, jCurrentTimeMillis, 0));
                    }
                });
            }
            return true;
        }
        IMusicExternalServiceKt.LIZ().LJIIJ().e("MusicFetcher download not online music");
        return false;
    }

    public C1DRP(boolean z, boolean z2, boolean z3, String str) {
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
}
