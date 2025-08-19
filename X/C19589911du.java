package X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.appdownload.api.AppDownloadServiceManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.download.component_api.DownloadScene;
import java.io.File;

/* renamed from: X.11du, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19589911du {
    public static void LIZIZ(Context context, String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(1);
        intent.setDataAndType(C530400KkN.LIZ(context, new File(str)), "application/pdf");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, Intent.createChooser(intent, context.getResources().getString(R.string.__res_0x7f1164b7)));
        } catch (ActivityNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.do.pdf1", "oplocpdffi", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
            DmtToast.makeNeutralToast(context, context.getResources().getString(R.string.__res_0x7f116590)).show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.11dv] */
    public static void LIZ(final Context context, String str, String str2) {
        DmtToast.makeNeutralToast(context, context.getResources().getString(R.string.__res_0x7f1105d0)).show();
        AbstractC19578111c0 abstractC19578111c0With = AppDownloadServiceManager.INSTANCE.getAppDownloadService().with(str);
        abstractC19578111c0With.LJFF = str2;
        abstractC19578111c0With.LJIILL = "application/pdf";
        abstractC19578111c0With.LJJJJJL = true;
        abstractC19578111c0With.monitorScene("pdf_download_helper");
        abstractC19578111c0With.showNotification(true);
        abstractC19578111c0With.LJ(new IDownloadListener() { // from class: X.11dv
            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstStart(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstSuccess(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPrepare(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                C19589911du.LIZIZ(context, downloadInfo.getTargetFilePath());
            }
        });
        abstractC19578111c0With.download(DownloadScene.PDF);
    }
}
