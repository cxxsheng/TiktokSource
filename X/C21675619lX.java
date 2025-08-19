package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* renamed from: X.19lX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21675619lX {
    public static final C21675719lY LJIIIIZZ = new ThreadLocal<SimpleDateFormat>() { // from class: X.19lY
        @Override // java.lang.ThreadLocal
        public final SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        }
    };
    public String LIZ;
    public String LIZIZ;
    public int LIZLLL;
    public List<String> LJ;
    public String LJFF;
    public Throwable LJII;
    public int LIZJ = 1;
    public long LJI = System.currentTimeMillis();

    public final String toString() {
        String str;
        String str2;
        String str3;
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        if (this.LJI > 0) {
            str = LJIIIIZZ.get().format(new Date(this.LJI));
        } else {
            str = "--";
        }
        sb.append(str);
        sb.append("][");
        int i = this.LIZJ;
        String str4 = "";
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                str2 = "";
                            } else {
                                str2 = "ASSERT";
                            }
                        } else {
                            str2 = "ERROR";
                        }
                    } else {
                        str2 = "WARN";
                    }
                } else {
                    str2 = "INFO";
                }
            } else {
                str2 = "DEBUG";
            }
        } else {
            str2 = "VERBOSE";
        }
        sb.append(str2);
        sb.append("][");
        String str5 = this.LIZ;
        if (str5 == null) {
            str5 = "";
        } else {
            str5.toString();
        }
        sb.append(str5);
        sb.append("][");
        String str6 = this.LIZIZ;
        if (str6 == null) {
            str6 = "";
        } else {
            str6.toString();
        }
        sb.append(str6);
        sb.append("][");
        switch (this.LIZLLL) {
            case 1:
                str3 = "DEVICE_REGISTER";
                break;
            case 2:
                str3 = "ABTEST";
                break;
            case 3:
                str3 = "ALINK";
                break;
            case 4:
                str3 = "EVENT";
                break;
            case 5:
                str3 = "DATABASE";
                break;
            case 6:
                str3 = "EVENT_VERIFY";
                break;
            case 7:
                str3 = "VIEW_EXPOSURE";
                break;
            case 8:
                str3 = "MONITOR";
                break;
            case 9:
                str3 = "USER_PROFILE";
                break;
            case 10:
                str3 = "PICKER";
                break;
            case 11:
                str3 = "REQUEST";
                break;
            case 12:
                str3 = "EVENT_SAMPLING";
                break;
            case 13:
                str3 = "EVENT_PRIORITY";
                break;
            case 14:
                str3 = "COMPRESS";
                break;
            case 15:
                str3 = "ONE_ID";
                break;
            default:
                str3 = "DEFAULT";
                break;
        }
        sb.append(str3);
        sb.append("][");
        List<String> list = this.LJ;
        if (list == null || list.size() <= 0) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            for (int i2 = 0; i2 < this.LJ.size(); i2++) {
                sb2.append(this.LJ.get(i2));
                if (i2 < this.LJ.size() - 1) {
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            string = sb2.toString();
        }
        sb.append(string);
        sb.append("] ");
        String str7 = this.LJFF;
        if (str7 != null) {
            str7.toString();
            str4 = str7;
        }
        sb.append(str4);
        String strRelease = StringBuilderCache.release(sb);
        if (this.LJII != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append("\nstacktrace: ");
            StringBuilder sb4 = new StringBuilder();
            for (Throwable cause = this.LJII; cause != null; cause = cause.getCause()) {
                sb4.append(cause.toString());
                for (StackTraceElement stackTraceElement : cause.getStackTrace()) {
                    sb4.append("\n\tat ");
                    sb4.append(stackTraceElement);
                }
            }
            sb3.append(sb4.toString());
            return StringBuilderCache.release(sb3);
        }
        return strRelease;
    }
}
