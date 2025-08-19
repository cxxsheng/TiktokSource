package X;

import Y.ARunnableS157S0000000_29;
import android.app.Activity;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadScene;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.utils.ExternalServiceManager;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeProgressDialog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.15wU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20724315wU {
    public static final String LJIILL = UGFileUtilsKt.getStorageDir("/share/image", false);
    public int LIZ;
    public Aweme LIZIZ;
    public final Activity LIZJ;
    public String LIZLLL;
    public String LJ;
    public final TransmitHandler LJFF;
    public AwemeProgressDialog LJI;
    public C20724415wV LJII;
    public int LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public boolean LJIIL;
    public InterfaceC20672715oA LJIILIIL;
    public final RunnableC20724815wZ LJIILJJIL;

    public final void LIZIZ() {
        Worker.postMain(new Runnable() { // from class: X.15wX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UGFileUtilsKt.removeFile(this.a.LIZLLL, false);
                C20724315wU c20724315wU = this.a;
                if (c20724315wU.LIZJ != null) {
                    AwemeProgressDialog awemeProgressDialog = c20724315wU.LJI;
                    if (awemeProgressDialog != null) {
                        try {
                            awemeProgressDialog.dismiss();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.ut.ima95", "disdi", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        c20724315wU.LJI = null;
                    }
                    DmtToast.makeNegativeToast(this.a.LIZJ, ShareFeedImpl.LJJI().LJIIJJI("download_failed")).show();
                }
            }
        });
    }

    public final Uri LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UGFileUtilsKt.getExternalStorageDirectory("/Camera/", true, false));
        sb.append(this.LJIIJJI);
        return UGFileUtilsKt.createUri(StringBuilderCache.release(sb), false, UGPermissionsCert.LIZ.getProviderQrcodeCert());
    }

    public final void LIZJ(Uri uri) {
        if (!this.LJIIL) {
            DmtToast.makePositiveToast(this.LIZJ, ShareFeedImpl.LJJI().LJIIJJI("save_to_photo")).show();
        }
        InterfaceC20672715oA interfaceC20672715oA = this.LJIILIIL;
        if (interfaceC20672715oA != null) {
            interfaceC20672715oA.LIZ(uri);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.15wZ] */
    public C20724315wU(Activity activity) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ImageShareHelper_<init>_mHandler");
        this.LJFF = transmitHandler;
        this.LJIILJJIL = new Runnable() { // from class: X.15wZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C20724315wU c20724315wU = this.a;
                AwemeProgressDialog awemeProgressDialog = c20724315wU.LJI;
                if (awemeProgressDialog != null) {
                    int i = c20724315wU.LIZ;
                    if (i >= 100) {
                        i = 100;
                    }
                    awemeProgressDialog.setProgress(i);
                }
            }
        };
        this.LIZJ = activity;
        C483580Ir3.LIZ(activity);
    }

    /* JADX WARN: Type inference failed for: r0v48, types: [X.15wV] */
    public final void LIZLLL(Aweme aweme, boolean z) {
        int iLJIIJJI;
        this.LIZIZ = aweme;
        this.LJIIL = z;
        if (aweme != null && aweme.getImageInfos() != null && !aweme.getImageInfos().isEmpty() && aweme.getAuthor() != null) {
            if (!UGFileUtilsKt.isSdcardWritable()) {
                DmtToast.makeNegativeToast(this.LIZJ, ShareFeedImpl.LJJI().LJIIJJI("sd_not_writable")).show();
                return;
            }
            if (UGFileUtilsKt.getSDAvailableSize() < 5242880) {
                MainThreadExecutor.INSTANCE.LIZ(1000L, new ARunnableS157S0000000_29(0));
                DmtToast.makeNeutralToast(this.LIZJ, ShareFeedImpl.LJJI().LJIIJJI("sd_space_not_enough")).show();
                return;
            }
            if (!NetworkUtils.isNetworkAvailable(this.LIZJ) || !C1087470eIQ.LIZ(this.LIZJ, aweme)) {
                return;
            }
            UrlModel labelLarge = this.LIZIZ.getImageInfos().get(0).getLabelLarge();
            if (labelLarge.getUrlList() == null || labelLarge.getUrlList().isEmpty()) {
                return;
            }
            this.LJIIIZ = labelLarge.getUrlList().get(0);
            this.LJIIJ = String.valueOf(System.currentTimeMillis());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("share_");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LJIIIZ);
            sb2.append(this.LJIIJ);
            sb.append(DigestUtils.md5Hex(StringBuilderCache.release(sb2)));
            sb.append(".png");
            this.LJIIJJI = StringBuilderCache.release(sb);
            StringBuilder sb3 = StringBuilderCache.get();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.LJIIIZ);
            sb4.append(this.LJIIJ);
            sb3.append(DigestUtils.md5Hex(StringBuilderCache.release(sb4)));
            sb3.append(".temp");
            this.LJ = StringBuilderCache.release(sb3);
            Uri uriLIZ = LIZ();
            if (UGFileUtilsKt.checkFileExists(uriLIZ)) {
                LIZJ(uriLIZ);
                return;
            }
            if (this.LJI == null) {
                if (z) {
                    iLJIIJJI = ShareFeedImpl.LJJI().LJIIJJI("image_composing");
                } else {
                    iLJIIJJI = ShareFeedImpl.LJJI().LJIIJJI("downloading");
                }
                Activity activity = this.LIZJ;
                AwemeProgressDialog awemeProgressDialogShow = AwemeProgressDialog.show(activity, activity.getResources().getString(iLJIIJJI));
                this.LJI = awemeProgressDialogShow;
                awemeProgressDialogShow.setIndeterminate(false);
            }
            this.LJI.setProgress(0);
            if (this.LJII == null) {
                this.LJII = new AbsDownloadListener() { // from class: X.15wV
                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onProgress(DownloadInfo downloadInfo) {
                        if (downloadInfo != null) {
                            int curBytes = (int) (((downloadInfo.getCurBytes() * 1.0f) / downloadInfo.getTotalBytes()) * 100.0f);
                            C20724315wU c20724315wU = this.a;
                            if (c20724315wU.LIZJ != null) {
                                c20724315wU.LJIIIIZZ = curBytes;
                                c20724315wU.LIZ = (curBytes * 99) / 100;
                                Worker.postMain(c20724315wU.LJIILJJIL);
                            }
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        String targetFilePath;
                        if (downloadInfo != null && (targetFilePath = downloadInfo.getTargetFilePath()) != null) {
                            this.a.LIZLLL = targetFilePath;
                            if (targetFilePath.length() == 0) {
                                this.a.LIZIZ();
                                return;
                            }
                            ShareDependService.LIZ.getClass();
                            if (!C1081320e8V.LIZ().LJJIJLIJ(this.a.LIZIZ) && C1087470eIQ.LIZLLL(this.a.LIZIZ)) {
                                C20724315wU c20724315wU = this.a;
                                ExternalServiceManager.Companion.LIZIZ(new C20724715wY(c20724315wU, c20724315wU.LIZLLL));
                                return;
                            }
                            C20724315wU c20724315wU2 = this.a;
                            c20724315wU2.getClass();
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(UGFileUtilsKt.getExternalStorageDirectory("/Pictures/douyin/", true, false));
                            sb5.append(c20724315wU2.LJIIJJI);
                            C2027907qE.LIZ(c20724315wU2.LIZJ, UGFileUtilsKt.copyFile(c20724315wU2.LJ, StringBuilderCache.release(sb5), false, null));
                            C20724315wU c20724315wU3 = this.a;
                            c20724315wU3.LIZ = 100;
                            Worker.postMain(c20724315wU3.LJIILJJIL);
                            UGFileUtilsKt.removeFile(c20724315wU3.LIZLLL, false);
                            AwemeProgressDialog awemeProgressDialog = c20724315wU3.LJI;
                            if (awemeProgressDialog != null) {
                                try {
                                    awemeProgressDialog.dismiss();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.ut.ima95", "disdi", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                c20724315wU3.LJI = null;
                            }
                            c20724315wU3.LIZJ(c20724315wU3.LIZ());
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                        C20724315wU c20724315wU = this.a;
                        if (c20724315wU.LIZJ == null) {
                            return;
                        }
                        c20724315wU.LIZIZ();
                    }
                };
            }
            DownloadServiceManager downloadServiceManager = DownloadServiceManager.INSTANCE;
            AbsDownloadTask absDownloadTaskWith = downloadServiceManager.getDownloadService().with(this.LJIIIZ);
            absDownloadTaskWith.name(this.LJ);
            absDownloadTaskWith.savePath(LJIILL);
            absDownloadTaskWith.monitorScene("ug_image_share");
            absDownloadTaskWith.autoRemoveListener(downloadServiceManager.isAutoRemoveListener());
            absDownloadTaskWith.retryCount(3);
            absDownloadTaskWith.mainThreadListener(this.LJII);
            absDownloadTaskWith.download(DownloadScene.IMAGE);
            this.LJIIIIZZ = 0;
            this.LJFF.postDelayed(new Runnable() { // from class: X.15wa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C20724315wU c20724315wU = this.a;
                    if (c20724315wU.LJIIIIZZ == 0) {
                        c20724315wU.LIZIZ();
                    }
                }
            }, 60000L);
        }
    }
}
