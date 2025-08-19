package X;

import android.text.TextUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.11Uy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19552511Uy implements InterfaceC19552411Ux {
    public final /* synthetic */ C11UM LIZ;
    public final /* synthetic */ DownloadInfo LIZIZ;
    public final /* synthetic */ boolean LIZJ;
    public final /* synthetic */ long LIZLLL;
    public final /* synthetic */ C11V0 LJ;

    public final void LIZ() {
        final C11V0 c11v0 = this.LJ;
        final C11UM c11um = this.LIZ;
        final DownloadInfo downloadInfo = this.LIZIZ;
        final boolean z = this.LIZJ;
        long j = this.LIZLLL;
        c11v0.getClass();
        C11XA c11xaLJI = C11MF.LIZ.LJI(downloadInfo);
        String str = C11V0.LJFF;
        if (c11xaLJI != null && downloadInfo != null) {
            if (c11v0.LIZ == null && c11v0.LIZIZ == null) {
                C11L7.LIZ.LJ(new Runnable() { // from class: X.11Uz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DownloadInfo downloadInfo2;
                        if (c11v0.LIZ == null && c11v0.LIZIZ == null && (downloadInfo2 = downloadInfo) != null) {
                            JSONObject jSONObject = C11XO.LIZ;
                            c11v0.getClass();
                            if (downloadInfo2.getStatus() == -2) {
                                if (TextUtils.isEmpty(c11um.getAppIcon())) {
                                    C11W1.LJ(C11V0.LJFF, "realDelayNotifyResumeDownload", "---model内传入的appIcon为空---");
                                }
                                new JSONObject();
                                if (z) {
                                    DownloadInfo downloadInfo3 = c11v0.LIZIZ;
                                }
                                if (!z) {
                                    DownloadInfo downloadInfo4 = c11v0.LIZ;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        C11W1.LJ(C11V0.LJFF, "realDelayNotifyResumeDownload", "---已有数据或未注入能力，不弹push---");
                    }
                }, j);
                return;
            } else {
                C11W1.LJ(str, "realDelayNotifyResumeDownload", "---已有弹push记录，不弹push---");
                return;
            }
        }
        C11W1.LJ(str, "realDelayNotifyResumeDownload", "---无法获取NativeDownloadModel / downloadInfo，缺少关键数据，检测结束---");
    }

    public C19552511Uy(C11V0 c11v0, C11UM c11um, DownloadInfo downloadInfo, boolean z, long j) {
        this.LJ = c11v0;
        this.LIZ = c11um;
        this.LIZIZ = downloadInfo;
        this.LIZJ = z;
        this.LIZLLL = j;
    }
}
