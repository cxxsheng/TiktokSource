package X;

import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Ym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19561711Ym {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(int i) {
        if (i != -4) {
            if (i == -3) {
                return 4;
            }
            if (i == -2) {
                return 3;
            }
            if (i != 0 && (i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 8 || i == 11)) {
                return 2;
            }
        }
        return 1;
    }

    public static int LIZIZ(boolean z, boolean z2, C11UM model, C11Z1 c11z1, C11Z4 c11z4, DownloadInfo downloadInfo, boolean z3) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (z3 && (c11z4 == null || c11z4.getRefer() == null || !c11z4.getRefer().equals("download_center"))) {
            if (C11X4.LJIIL(model).optInt("enable_compliance_dialog_special_show", 0) == 1 && (c11z1 instanceof C11XE) && ((C11XE) c11z1).LJIILLIIL) {
                if (downloadInfo != null && downloadInfo.getStatus() == -3 && !DownloadUtils.isDownloadSuccessAndFileNotExist(downloadInfo.getStatus(), downloadInfo.getSavePath(), downloadInfo.getName())) {
                    C11W1.LJ("AdComplianceChecker", "needShowComplianceDialogInFeed", "不处于下载中状态，不进行处理");
                } else {
                    return 2;
                }
            }
            if (z && z2 && model.isAd() && c11z4 != null && !c11z4.hasShowPkgInfo() && (c11z1 instanceof C11XE) && ((C11XE) c11z1).LJIIL) {
                return 1;
            }
        }
        return 0;
    }
}
