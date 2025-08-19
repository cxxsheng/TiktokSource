package X;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Guu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435010Guu {
    public static String LIZ = null;
    public static int LIZIZ = -1;
    public static int LIZJ = -1;

    public static String LIZ() {
        if (LIZ == null) {
            try {
                StringBuilder sb = new StringBuilder();
                if (Build.SUPPORTED_ABIS.length > 0) {
                    int i = 0;
                    while (true) {
                        String[] strArr = Build.SUPPORTED_ABIS;
                        if (i >= strArr.length) {
                            break;
                        }
                        sb.append(strArr[i]);
                        if (i != strArr.length - 1) {
                            sb.append(", ");
                        }
                        i++;
                    }
                } else {
                    sb = new StringBuilder(Build.CPU_ABI);
                }
                if (TextUtils.isEmpty(sb.toString())) {
                    LIZ = "unknown";
                }
                LIZ = sb.toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.reparo.uti.cpu", "gcpabi", "java/lang/Exception", ProfileManager.VERSION);
                LIZ = "unknown";
            }
        }
        return LIZ;
    }
}
