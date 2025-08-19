package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0jDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276860jDt {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;

    public static String LIZIZ(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null) {
            return "Invalid Stack\n";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            i++;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("\tat ");
            sb2.append(stackTraceElement.getClassName());
            sb.append(StringBuilderCache.release(sb2));
            sb.append(".");
            sb.append(stackTraceElement.getMethodName());
            sb.append("(");
            sb.append(stackTraceElement.getFileName());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(stackTraceElement.getLineNumber());
            sb.append(")\n");
            if (i > 40) {
                break;
            }
        }
        return sb.toString();
    }

    public static String LIZ(String str) {
        String str2;
        String str3;
        if (TextUtils.isEmpty(str)) {
            return "unknown message";
        }
        try {
            String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
            if (strArrSplit.length != 2) {
                str2 = "";
            } else {
                str2 = strArrSplit[1];
            }
            if (str.contains("{") && str.contains("}")) {
                str3 = str.split("\\{")[0];
                try {
                    String str4 = str.split("\\}")[1];
                    new StringBuilder();
                    str = O.C(str3, str4);
                } catch (Throwable th) {
                    th = th;
                    str = str3;
                    CatcherTrace.reportThrowable(th, "c.b.mon.collector.uti4", "parseMessageKey", "java/lang/Throwable", ProfileManager.VERSION);
                    return str;
                }
            } else {
                str3 = str;
            }
            if (str.contains("@")) {
                String[] strArrSplit2 = str.split("@");
                if (strArrSplit2.length > 1) {
                    str = strArrSplit2[0];
                }
            }
            if (str.contains("(") && str.contains(")") && !str.endsWith(" null")) {
                String[] strArrSplit3 = str.split("\\(");
                if (strArrSplit3.length > 1) {
                    str = strArrSplit3[1];
                }
                str = str.replace(")", "");
            }
            if (str.startsWith(" ")) {
                str = str.replace(" ", "");
            }
            new StringBuilder();
            return O.C(str, str2);
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
