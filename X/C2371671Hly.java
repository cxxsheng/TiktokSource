package X;

import android.content.ContentValues;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.reaction.download.DuetReactVideoDownloadService;
import com.ss.android.ugc.aweme.shortvideo.reaction.download.DuetReactVideoDownloader;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeProgressDialog;
import com.ss.android.ugc.aweme.story.api.model.LifeStory;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Hly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2371671Hly extends AbstractC2371731Hm4 {
    public static final /* synthetic */ int LJIIZILJ = 0;
    public final String LJFF;
    public UrlModel LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public float LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public final TransmitHandler LJIILL;
    public final RunnableC2371581Hlp LJIILLIIL;

    @Override // X.AbstractC2371731Hm4
    public final long LJII() {
        return 20971520L;
    }

    public final String LJIIJ() {
        String str = this.LJIIIZ;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mOutPath");
        return null;
    }

    public final void LJIIJJI(final boolean z) {
        Worker.postWorker(new Runnable() { // from class: X.1Hm0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str = null;
                if (z) {
                    final C2371671Hly c2371671Hly = this;
                    if (c2371671Hly.LJIILJJIL) {
                        IExternalService.Companion.asyncSpi(null).execute(new ALambdaS936S0100000_52(c2371671Hly, 150)).onFailure(new ALambdaS936S0100000_52(c2371671Hly, 151));
                        return;
                    } else {
                        Worker.postMain(new Runnable() { // from class: X.1Hm7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws FileNotFoundException {
                                c2371671Hly.LIZJ();
                                c2371671Hly.LJ().onSuccess();
                                DmtToast.makePositiveToast(c2371671Hly.LIZ, "保存成功，请到系统相册查看").show();
                                c2371671Hly.getClass();
                                C2371671Hly c2371671Hly2 = c2371671Hly;
                                File file = new File(c2371671Hly.LJIIJ());
                                c2371671Hly2.getClass();
                                AbstractC2371731Hm4.LJIIIZ(file);
                                c2371671Hly.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    C2371671Hly c2371671Hly3 = c2371671Hly;
                                    Context context = AppContextManager.INSTANCE.getApplicationContext();
                                    String name = c2371671Hly.LJIIIIZZ;
                                    if (name == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mFilePrefix");
                                        name = null;
                                    }
                                    c2371671Hly3.getClass();
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    Intrinsics.checkNotNullParameter(name, "name");
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("_display_name", name);
                                    contentValues.put("datetaken", String.valueOf(jCurrentTimeMillis));
                                    contentValues.put("mime_type", "video/mp4");
                                    contentValues.put("relative_path", Environment.DIRECTORY_DCIM);
                                    String strValueOf = String.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), MediaStore.Video.Media.getContentUri("external"), contentValues));
                                    C2371671Hly c2371671Hly4 = c2371671Hly;
                                    AbstractC2371731Hm4.LIZIZ(c2371671Hly4.LIZ, c2371671Hly4.LJIIJ(), strValueOf);
                                }
                            }
                        });
                        return;
                    }
                }
                final C2371671Hly c2371671Hly2 = this;
                Worker.postMain(new Runnable() { // from class: X.1HmA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c2371671Hly2.LIZJ();
                        c2371671Hly2.LJ().onSuccess();
                        DmtToast.makePositiveToast(c2371671Hly2.LIZ, "保存成功，请到系统相册查看").show();
                        c2371671Hly2.getClass();
                    }
                });
                String str2 = this.LJ;
                if (str2 != null) {
                    str = str2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("mTempPath");
                }
                FileHelper.LJIJJ(str);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Hlp] */
    public C2371671Hly(Context context) {
        String absolutePath;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StoryVideoDownloadHelper_<init>_mHandler");
        this.LJIILL = transmitHandler;
        this.LJIILLIIL = new Runnable() { // from class: X.1Hlp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                try {
                    if (this.a.LJFF() != null) {
                        AwemeProgressDialog awemeProgressDialogLJFF = this.a.LJFF();
                        float f = this.a.LJIIJJI;
                        if (f >= 100.0f) {
                            i = 100;
                        } else {
                            i = (int) f;
                        }
                        awemeProgressDialogLJFF.setProgress(i);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.dow.StoryVideoDownloadHelper$mProgressRunnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
        if (Build.VERSION.SDK_INT >= 29) {
            StringBuilder sb = StringBuilderCache.get();
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, Environment.DIRECTORY_DCIM);
            sb.append((fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null || (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath()) == null) ? "" : absolutePath);
            sb.append(File.separator);
            this.LJFF = StringBuilderCache.release(sb);
            return;
        }
        String strLIZ = C483580Ir3.LIZ(context);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getSystemCameraDir(...)");
        this.LJFF = strLIZ;
    }

    @Override // X.AbstractC2371731Hm4
    public final void LIZLLL(final LifeStory story, C085Q listener) {
        Intrinsics.checkNotNullParameter(story, "story");
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.LIZLLL(story, listener);
        C2320431FlW c2320431FlWLIZ = Hive.INSTANCE.loadService(IExternalService.class).LIZ();
        c2320431FlWLIZ.addOnSuccess(new ServiceLoadSuccessCallback(story) { // from class: X.1Hm2
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
            public final void onSuccess(Object obj, String str) {
                String uniqueId;
                String str2;
                String strShareDir = ((IExternalService) obj).configService().cacheConfig().shareDir();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strShareDir);
                sb.append("tmp/");
                String strRelease = StringBuilderCache.release(sb);
                C2371671Hly c2371671Hly = this.LIZ;
                LifeStory story2 = c2371671Hly.LJI();
                Intrinsics.checkNotNullParameter(story2, "story");
                if (story2.getVideo() != null && story2.getAuthor() != null && c2371671Hly.LIZ()) {
                    if (!NetworkUtils.isNetworkAvailable(c2371671Hly.LIZ)) {
                        DmtToast.makeNegativeToast(c2371671Hly.LIZ, R.string.__res_0x7f118666, 1).show();
                    } else {
                        boolean zIsHasWaterMark = this.LIZ.LJI().getVideo().isHasWaterMark();
                        if (zIsHasWaterMark) {
                            C2371671Hly c2371671Hly2 = this.LIZ;
                            UrlModel downloadAddr = c2371671Hly2.LJI().getVideo().getDownloadAddr();
                            if (downloadAddr == null) {
                                downloadAddr = new UrlModel();
                            }
                            c2371671Hly2.LJI = downloadAddr;
                            this.LIZ.LJIILJJIL = false;
                        } else if (!zIsHasWaterMark) {
                            C2371671Hly c2371671Hly3 = this.LIZ;
                            VideoUrlModel playAddrH264 = c2371671Hly3.LJI().getVideo().getPlayAddrH264();
                            Intrinsics.checkNotNullExpressionValue(playAddrH264, "getPlayAddrH264(...)");
                            c2371671Hly3.LJI = playAddrH264;
                            this.LIZ.LJIILJJIL = true;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        UrlModel urlModel = this.LIZ.LJI;
                        if (urlModel != null) {
                            C2371671Hly c2371671Hly4 = this.LIZ;
                            String uniqueId2 = c2371671Hly4.LJI().getAuthor().getUniqueId();
                            String str3 = "";
                            if (uniqueId2 == null) {
                                uniqueId2 = "";
                            }
                            if (uniqueId2.length() != 0 ? (uniqueId = this.LIZ.LJI().getAuthor().getUniqueId()) == null : (uniqueId = this.LIZ.LJI().getAuthor().getShortId()) == null) {
                                uniqueId = "";
                            }
                            c2371671Hly4.LJII = uniqueId;
                            C2371671Hly c2371671Hly5 = this.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(urlModel.getUri());
                            String str4 = this.LIZ.LJII;
                            if (str4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mUserId");
                                str4 = null;
                            }
                            sb2.append(str4);
                            sb2.append(System.currentTimeMillis());
                            String strMd5Hex = DigestUtils.md5Hex(StringBuilderCache.release(sb2));
                            Intrinsics.checkNotNullExpressionValue(strMd5Hex, "md5Hex(...)");
                            c2371671Hly5.getClass();
                            c2371671Hly5.LJIIIIZZ = strMd5Hex;
                            C2371671Hly c2371671Hly6 = this.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(strRelease);
                            String str5 = this.LIZ.LJIIIIZZ;
                            if (str5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mFilePrefix");
                                str5 = null;
                            }
                            sb3.append(str5);
                            sb3.append(".mp4");
                            String strRelease2 = StringBuilderCache.release(sb3);
                            c2371671Hly6.getClass();
                            Intrinsics.checkNotNullParameter(strRelease2, "<set-?>");
                            c2371671Hly6.LJ = strRelease2;
                            C2371671Hly c2371671Hly7 = this.LIZ;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(this.LIZ.LJFF);
                            String str6 = this.LIZ.LJIIIIZZ;
                            if (str6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mFilePrefix");
                                str6 = null;
                            }
                            sb4.append(str6);
                            sb4.append(".mp4");
                            String strRelease3 = StringBuilderCache.release(sb4);
                            c2371671Hly7.getClass();
                            Intrinsics.checkNotNullParameter(strRelease3, "<set-?>");
                            c2371671Hly7.LJIIIZ = strRelease3;
                            C2371671Hly c2371671Hly8 = this.LIZ;
                            c2371671Hly8.LJIIL = c2371671Hly8.LJI().getVideo().getWidth();
                            C2371671Hly c2371671Hly9 = this.LIZ;
                            c2371671Hly9.LJIILIIL = c2371671Hly9.LJI().getVideo().getHeight();
                            C2371671Hly c2371671Hly10 = this.LIZ;
                            Context context = c2371671Hly10.LIZ;
                            AwemeProgressDialog awemeProgressDialogShow = AwemeProgressDialog.show(context, context.getResources().getString(R.string.__res_0x7f118654));
                            Intrinsics.checkNotNullExpressionValue(awemeProgressDialogShow, "show(...)");
                            c2371671Hly10.LIZLLL = awemeProgressDialogShow;
                            this.LIZ.LJFF().setIndeterminate(false);
                            this.LIZ.LJFF().setProgress(0);
                            if (FileHelper.LIZ(this.LIZ.LJIIJ())) {
                                this.LIZ.LJIIJJI(false);
                                return;
                            }
                            String str7 = this.LIZ.LJ;
                            if (str7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mTempPath");
                                str7 = null;
                            }
                            if (!FileHelper.LIZ(str7)) {
                                FileHelper.LIZJ(strRelease, false);
                            }
                            if (this.LIZ.LJI != null) {
                                UrlModel urlModel2 = this.LIZ.LJI;
                                if (urlModel2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mPlayModel");
                                    urlModel2 = null;
                                }
                                if (!CollectionUtils.isEmpty(urlModel2.getUrlList())) {
                                    C2371671Hly c2371671Hly11 = this.LIZ;
                                    UrlModel urlModel3 = c2371671Hly11.LJI;
                                    if (urlModel3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mPlayModel");
                                        urlModel3 = null;
                                    }
                                    List<String> urlList = urlModel3.getUrlList();
                                    if (urlList != null && (str2 = urlList.get(0)) != null) {
                                        str3 = str2;
                                    }
                                    c2371671Hly11.LJIIJ = str3;
                                }
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("mPlayModel");
                            }
                            C2371671Hly c2371671Hly12 = this.LIZ;
                            String str8 = c2371671Hly12.LJIIJ;
                            if (str8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mUrl");
                                str8 = null;
                            }
                            String strLIZJ = C20050113Qi.LIZJ(str8);
                            Intrinsics.checkNotNullExpressionValue(strLIZJ, "genDownloadUrl(...)");
                            c2371671Hly12.LJIIJ = strLIZJ;
                            final C2371671Hly c2371671Hly13 = this.LIZ;
                            String str9 = c2371671Hly13.LJFF;
                            StringBuilder sb5 = StringBuilderCache.get();
                            String str10 = this.LIZ.LJIIIIZZ;
                            if (str10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mFilePrefix");
                                str10 = null;
                            }
                            sb5.append(str10);
                            sb5.append(".mp4");
                            String strRelease4 = StringBuilderCache.release(sb5);
                            DuetReactVideoDownloadService duetReactVideoDownloadServiceLJ = DuetReactVideoDownloader.LJ();
                            if (duetReactVideoDownloadServiceLJ != null) {
                                String str11 = c2371671Hly13.LJIIJ;
                                if (str11 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mUrl");
                                    str11 = null;
                                }
                                duetReactVideoDownloadServiceLJ.LIZJ(str11, str9, strRelease4, new InterfaceC2259561DPj() { // from class: X.1Hlv
                                    @Override // X.InterfaceC2259561DPj
                                    public final String getFrom() {
                                        return "story";
                                    }

                                    @Override // X.InterfaceC2259561DPj
                                    public final void onStart() {
                                    }

                                    @Override // X.InterfaceC2259561DPj
                                    public final void LIZIZ(Exception exc, Integer num, String str12) {
                                        c2371671Hly13.LJIIIIZZ();
                                    }

                                    @Override // X.InterfaceC2259561DPj
                                    public final void onProgress(int i, long j, long j2) {
                                        C2371671Hly c2371671Hly14 = c2371671Hly13;
                                        if (c2371671Hly14.LIZ != null) {
                                            c2371671Hly14.LJIIJJI = i;
                                            Worker.postMain(c2371671Hly14.LJIILLIIL);
                                        }
                                    }

                                    @Override // X.InterfaceC2259561DPj
                                    public final void LIZJ(String url, int i, Aweme aweme, String fullFilePath) {
                                        Intrinsics.checkNotNullParameter(url, "url");
                                        Intrinsics.checkNotNullParameter(fullFilePath, "fullFilePath");
                                        C2371671Hly c2371671Hly14 = c2371671Hly13;
                                        c2371671Hly14.getClass();
                                        if (fullFilePath.length() <= 0) {
                                            c2371671Hly14.LJIIIIZZ();
                                        } else {
                                            c2371671Hly14.LJIIJJI(true);
                                        }
                                    }
                                }, null);
                            }
                            final C2371671Hly c2371671Hly14 = this.LIZ;
                            c2371671Hly14.LJIIJJI = 0.0f;
                            c2371671Hly14.LJIILL.postDelayed(new Runnable() { // from class: X.1Hlt
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C2371671Hly c2371671Hly15 = c2371671Hly14;
                                    if (c2371671Hly15.LJIIJJI == 0.0f) {
                                        c2371671Hly15.LJIIIIZZ();
                                    }
                                }
                            }, 60000);
                            return;
                        }
                        Intrinsics.throwUninitializedPropertyAccessException("mPlayModel");
                        return;
                    }
                }
                this.LIZ.LJ().onFail();
            }
        });
        c2320431FlWLIZ.requireByUser("StoryVideoDownloadHelper.download");
    }
}
