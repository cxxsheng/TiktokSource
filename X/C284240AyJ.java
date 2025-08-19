package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0AyJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284240AyJ {
    public static final String LIZ;

    static {
        String lowerCase = "cnNoasanInnerFull".toLowerCase();
        String string = null;
        try {
            String[] strArrSplit = "4.2.1.oversea.lite-rc.13".split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            String str = "";
            int i = 1;
            if (strArrSplit.length == 2) {
                str = "4.2.1.oversea.lite-rc.13".split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[1];
            }
            String string2 = strArrSplit[0];
            if (string2 == null) {
                string2 = null;
            } else if (!Character.isDigit(string2.charAt(string2.length() - 1))) {
                StringBuilder sb = new StringBuilder();
                char cCharAt = string2.charAt(0);
                while (i < string2.length()) {
                    char cCharAt2 = string2.charAt(i);
                    if (!Character.isDigit(string2.charAt(i)) && cCharAt2 != '.') {
                        break;
                    }
                    sb.append(cCharAt);
                    i++;
                    cCharAt = cCharAt2;
                }
                string2 = sb.toString();
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string2);
            if (lowerCase.contains("oversea")) {
                sb2.append(".oversea");
            }
            if (lowerCase.contains("lite")) {
                sb2.append(".lite");
            }
            if (!TextUtils.isEmpty(str)) {
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb2.append(str);
            }
            string = sb2.toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.con1.NpthBuildConfig", "reviseVersionName", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (TextUtils.isEmpty(string)) {
            LIZ = string;
        } else {
            LIZ = "4.2.1.oversea.lite-rc.13";
        }
    }
}
