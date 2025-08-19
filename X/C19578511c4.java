package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.ListenerType;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadScene;
import com.ss.android.ugc.aweme.download.component_api.listener.IAutoUnzipListener;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11c4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19578511c4 extends AbsDownloadTask implements InterfaceC19578711c6 {
    public final DownloadTask LJJJI;

    @Override // com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask
    public final int download() {
        return download(DownloadScene.DEFAULT);
    }

    @Override // X.InterfaceC19578711c6
    public final void LIZ(DownloadInfo downloadInfo) throws Throwable {
        File[] fileArrListFiles;
        if (DownloadScene.ZIP == this.LJJIIJZLJL && this.LJJIIZ && downloadInfo != null) {
            try {
                String targetFilePath = downloadInfo.getTargetFilePath();
                if (!TextUtils.isEmpty(targetFilePath)) {
                    if (!DownloadUtils.isFileDownloaded(downloadInfo, false, this.LJIJ)) {
                        DownloadUtils.deleteAllDownloadFiles(downloadInfo);
                    } else if (!TextUtils.isEmpty(this.LJJIJ)) {
                        File file = new File(this.LJJIJ);
                        if (file.exists() && this.LJJIIZI && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                            String path = file.getPath();
                            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                            try {
                                C627702Qe.LIZ(path);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.do.com45.ut.dow35", "delfil3", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                        File fileLIZJ = FileUtils.LIZJ(this.LJJIJ, false);
                        Intrinsics.checkNotNullExpressionValue(fileLIZJ, "createFile(...)");
                        C0HQ1.LIZIZ(new File(targetFilePath), fileLIZJ);
                        IAutoUnzipListener iAutoUnzipListener = this.LJJIJIIJI;
                        if (iAutoUnzipListener != null) {
                            iAutoUnzipListener.unZipSucceed(fileLIZJ.getPath());
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.do.im.com92.dow23", "autunz", "java/lang/Exception", ProfileManager.VERSION);
                IAutoUnzipListener iAutoUnzipListener2 = this.LJJIJIIJI;
                if (iAutoUnzipListener2 != null) {
                    iAutoUnzipListener2.unZipFailed();
                }
            }
        }
        if (this.LJJIJL && downloadInfo != null) {
            C19579811cH.LIZIZ(this.LIZ, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x010d  */
    @Override // com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int download(com.ss.android.ugc.aweme.download.component_api.DownloadScene r6) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19578511c4.download(com.ss.android.ugc.aweme.download.component_api.DownloadScene):int");
    }

    public C19578511c4(Context context, String str) {
        super(context, str);
        DownloadTask downloadTaskWith = BaseDownloader.with(context);
        Intrinsics.checkNotNullExpressionValue(downloadTaskWith, "with(...)");
        this.LJJJI = downloadTaskWith;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask
    public final void LIZIZ(int i, C13VK downloadListener, ListenerType main) {
        Intrinsics.checkNotNullParameter(downloadListener, "downloadListener");
        Intrinsics.checkNotNullParameter(main, "main");
        this.LJJJI.addDownloadListener(i, downloadListener, main, false);
    }
}
