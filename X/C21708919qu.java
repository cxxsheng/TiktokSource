package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.IDownloadPublisher;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.ugc.aweme.legoImp.task.TTWebViewInitTask;
import java.io.File;

/* renamed from: X.19qu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21708919qu implements InterfaceC1281270jL0 {
    public int LIZ = -1;
    public final int[] LIZIZ = new int[2];
    public final /* synthetic */ TTWebViewInitTask LIZJ;

    public C21708919qu(TTWebViewInitTask tTWebViewInitTask) {
        this.LIZJ = tTWebViewInitTask;
    }

    public final boolean LIZ(Bundle bundle, String str, String str2) {
        IDownloadPublisher<String> iDownloadPublisher;
        String str3;
        int[] iArr;
        try {
            if (bundle.getInt("sdk_download_handler_type", 0) == 1) {
                return this.LIZJ.LIZJ(str, str2);
            }
            TTWebSdk.DownloadType downloadType = TTWebSdk.DownloadType.KERNEL;
            if (bundle.getInt("download_type", downloadType.ordinal()) == downloadType.ordinal()) {
                str3 = "progress";
                iArr = this.LIZIZ;
                iDownloadPublisher = new IDownloadPublisher<String>() { // from class: X.19qv
                    @Override // com.bytedance.frameworks.baselib.network.http.util.IDownloadPublisher
                    public final void publishProgress(int i, String str4) {
                        C21708919qu c21708919qu = this.LIZ;
                        if (i != c21708919qu.LIZ) {
                            c21708919qu.LIZ = i;
                            long j = c21708919qu.LIZIZ[0];
                            TTWebSdk.onDownloadProgress((j / 100) * i, j);
                        }
                    }
                };
            } else {
                iDownloadPublisher = null;
                str3 = null;
                iArr = null;
            }
            File file = new File(str2);
            return RetrofitUtils.downloadFile(-1, str, file.getParent(), null, file.getName(), iDownloadPublisher, str3, null, null, null, iArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.TTWebViewInitTask$4", "doDownload", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
