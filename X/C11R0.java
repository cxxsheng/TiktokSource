package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.business.download.DownloadListManager;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.ss.android.downloadlib.addownload.model.DownloadInstallInfo;
import com.ss.android.downloadlib.utils.ToolUtils;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11R0, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11R0 {
    public static final /* synthetic */ int LIZ = 0;

    public static C11R2 LIZ(int i, Long l, String downloadUrl, String taskGroup, String str, String str2, List list) {
        C11R2 c11r2LIZ;
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(taskGroup, "taskGroup");
        if (C11U6.LJII(l) && !TextUtils.isEmpty(downloadUrl) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(taskGroup)) {
            AtomicBoolean atomicBoolean = DownloadListManager.LIZ;
            C19545211Sd c19545211SdLIZJ = DownloadListManager.LIZJ(taskGroup);
            if (c19545211SdLIZJ != null) {
                int i2 = c19545211SdLIZJ.LJJZZIII;
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 5) {
                            c11r2LIZ = C11R1.LIZIZ(i2);
                        } else {
                            int i3 = c19545211SdLIZJ.LJLJJLL.LJFF;
                            C11R2 c11r2 = new C11R2();
                            c11r2.LIZ = 5;
                            c11r2.LIZJ = Integer.valueOf(i3);
                            return c11r2;
                        }
                    } else {
                        ProgressData progressData = c19545211SdLIZJ.LJLJJLL.LJIIJ;
                        if (progressData == null) {
                            progressData = new ProgressData(0, "0Kb/s", 0, "0Kb/s", 0, 0L, 0L, 0.0f, "", "0", false);
                        }
                        c11r2LIZ = C11R1.LIZ(2, progressData);
                    }
                } else {
                    ProgressData progressData2 = c19545211SdLIZJ.LJLJJLL.LJIIJ;
                    if (progressData2 == null) {
                        progressData2 = new ProgressData(0, "0Kb/s", 0, "0Kb/s", 0, 0L, 0L, 0.0f, "", "0", false);
                    }
                    c11r2LIZ = C11R1.LIZ(1, progressData2);
                }
                if (c11r2LIZ != null) {
                    return c11r2LIZ;
                }
            }
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            DownloadInstallInfo installedAppInfo = ToolUtils.getInstalledAppInfo(str, i, "");
            if (installedAppInfo.isInstall()) {
                return C11R1.LIZIZ(6);
            }
            if (installedAppInfo.isNeedUpgrade()) {
                return C11R1.LIZIZ(7);
            }
            Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
            if (!C19543711Ro.LIZJ(appContext, list, true, null) || !C19543711Ro.LIZ(appContext, list, null)) {
                return null;
            }
            return C11R1.LIZIZ(6);
        }
        return C11R1.LIZIZ(-2);
    }
}
