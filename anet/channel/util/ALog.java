package anet.channel.util;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes3.dex */
public class ALog {
    public static Logcat log = new Logcat();
    public static Object LOG_BREAK = "|";
    public static boolean isPrintLog = false;

    public static class Level {
    }

    public static String buildLogTag(String str) {
        return str;
    }

    public static void setPrintLog(boolean z) {
        isPrintLog = z;
    }

    public static class Logcat {
        public int defaultLevel = 1;

        public void d(String str, String str2) {
        }

        public void e(String str, String str2) {
        }

        public void e(String str, String str2, Throwable th) {
        }

        public void i(String str, String str2) {
        }

        public void w(String str, String str2) {
        }

        public void w(String str, String str2, Throwable th) {
        }

        public boolean isPrintLog(int i) {
            if (i >= this.defaultLevel) {
                return true;
            }
            return false;
        }

        public void setLogLevel(int i) {
            if (i >= 0 && i <= 5) {
                this.defaultLevel = i;
            } else {
                this.defaultLevel = 5;
            }
        }
    }

    public static void setLevel(int i) {
        Logcat logcat = log;
        if (logcat != null) {
            logcat.setLogLevel(i);
        }
    }

    public static boolean isPrintLog(int i) {
        Logcat logcat;
        if (!isPrintLog || (logcat = log) == null) {
            return false;
        }
        return logcat.isPrintLog(i);
    }

    public static String buildLogMsg(String str, String str2, Object... objArr) {
        if (str == null && str2 == null && objArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(64);
        if (!TextUtils.isEmpty(str2)) {
            sb.append(LOG_BREAK);
            sb.append("[seq:");
            sb.append(str2);
            sb.append("]");
        }
        if (str != null) {
            sb.append(" ");
            sb.append(str);
        }
        if (objArr != null) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (i2 >= objArr.length) {
                    break;
                }
                sb.append(" ");
                Object obj = objArr[i];
                if (obj == null) {
                    obj = "";
                }
                sb.append(obj);
                sb.append(Constants.COLON_SEPARATOR);
                Object obj2 = objArr[i2];
                if (obj2 == null) {
                    obj2 = "";
                }
                sb.append(obj2);
                i += 2;
            }
            if (i < objArr.length) {
                sb.append(" ");
                sb.append(objArr[i]);
            }
        }
        return sb.toString();
    }

    public static void d(String str, String str2, String str3, Object... objArr) {
        Logcat logcat;
        if (isPrintLog(1) && (logcat = log) != null) {
            buildLogTag(str);
            logcat.d(str, buildLogMsg(str2, str3, objArr));
        }
    }

    public static void i(String str, String str2, String str3, Object... objArr) {
        Logcat logcat;
        if (isPrintLog(2) && (logcat = log) != null) {
            buildLogTag(str);
            logcat.i(str, buildLogMsg(str2, str3, objArr));
        }
    }

    public static void e(String str, String str2, String str3, Object... objArr) {
        Logcat logcat;
        if (isPrintLog(4) && (logcat = log) != null) {
            buildLogTag(str);
            logcat.e(str, buildLogMsg(str2, str3, objArr));
        }
    }

    public static void w(String str, String str2, String str3, Object... objArr) {
        Logcat logcat;
        if (isPrintLog(3) && (logcat = log) != null) {
            buildLogTag(str);
            logcat.w(str, buildLogMsg(str2, str3, objArr));
        }
    }

    public static void e(String str, String str2, String str3, Throwable th, Object... objArr) {
        Logcat logcat;
        if (isPrintLog(4) && (logcat = log) != null) {
            buildLogTag(str);
            logcat.e(str, buildLogMsg(str2, str3, objArr), th);
        }
    }

    public static void w(String str, String str2, String str3, Throwable th, Object... objArr) {
        Logcat logcat;
        if (isPrintLog(3) && (logcat = log) != null) {
            buildLogTag(str);
            logcat.w(str, buildLogMsg(str2, str3, objArr), th);
        }
    }
}
