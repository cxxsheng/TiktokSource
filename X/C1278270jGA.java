package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* renamed from: X.0jGA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278270jGA {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new StackTraceElement("", "", "", 0);
    }

    public static String LIZIZ(StackTraceElement[] stackTraceElementArr) {
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            LIZJ(stackTraceElement, sb);
        }
        return sb.toString();
    }

    public static String LIZ(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        try {
            LJ(th, printWriter);
            return stringWriter.toString();
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.b.cr.uti.Stack", "getExceptionStack", "java/lang/Throwable", ProfileManager.VERSION);
                return "";
            } finally {
                printWriter.close();
            }
        }
    }

    public static void LIZJ(StackTraceElement stackTraceElement, StringBuilder sb) {
        String className = stackTraceElement.getClassName();
        sb.append("  at ");
        sb.append(className);
        sb.append(".");
        sb.append(stackTraceElement.getMethodName());
        sb.append("(");
        sb.append(stackTraceElement.getFileName());
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(stackTraceElement.getLineNumber());
        sb.append(")\n");
    }

    public static void LJ(Throwable th, PrintWriter printWriter) {
        boolean z;
        if (th != null) {
            Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
            setNewSetFromMap.add(th);
            printWriter.println(th);
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace.length > 384) {
                z = true;
            } else {
                z = false;
            }
            int length = stackTrace.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i < length) {
                    StackTraceElement stackTraceElement = stackTrace[i];
                    if (z && i2 > 256) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("\t... skip ");
                        sb.append((stackTrace.length - i2) - 128);
                        sb.append(" lines");
                        printWriter.println(StringBuilderCache.release(sb));
                        break;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("\tat ");
                    sb2.append(stackTraceElement);
                    printWriter.println(StringBuilderCache.release(sb2));
                    i2++;
                    i++;
                } else if (z) {
                    break;
                }
            }
            for (int length2 = stackTrace.length - 128; length2 < stackTrace.length; length2++) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("\tat ");
                sb3.append(stackTrace[length2]);
                printWriter.println(StringBuilderCache.release(sb3));
            }
            for (Throwable th2 : th.getSuppressed()) {
                LIZLLL(th2, printWriter, "Suppressed: ", "\t", setNewSetFromMap, 128);
            }
            Throwable cause = th.getCause();
            if (cause != null) {
                LIZLLL(cause, printWriter, "Caused by: ", "", setNewSetFromMap, 128);
            }
        }
    }

    public static void LIZLLL(Throwable th, PrintWriter printWriter, String str, String str2, Set set, int i) {
        boolean z;
        if (set.contains(th)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("\t[CIRCULAR REFERENCE:");
            sb.append(th);
            sb.append("]");
            printWriter.println(StringBuilderCache.release(sb));
            return;
        }
        set.add(th);
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace.length > i) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str2);
        sb2.append(str);
        sb2.append(th);
        printWriter.println(StringBuilderCache.release(sb2));
        int length = stackTrace.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 < length) {
                StackTraceElement stackTraceElement = stackTrace[i2];
                if (z && i3 > i) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("\t... skip ");
                    sb3.append((stackTrace.length - i3) - (i / 2));
                    sb3.append(" lines");
                    printWriter.println(StringBuilderCache.release(sb3));
                    break;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("\tat ");
                sb4.append(stackTraceElement);
                printWriter.println(StringBuilderCache.release(sb4));
                i3++;
                i2++;
            } else if (z) {
                break;
            }
        }
        for (int length2 = stackTrace.length - (i / 2); length2 < stackTrace.length; length2++) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("\tat ");
            sb5.append(stackTrace[length2]);
            printWriter.println(StringBuilderCache.release(sb5));
        }
        for (Throwable th2 : th.getSuppressed()) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(str2);
            sb6.append("\t");
            String strRelease = StringBuilderCache.release(sb6);
            int i4 = i / 2;
            if (i4 <= 10) {
                i4 = 10;
            }
            LIZLLL(th2, printWriter, "Suppressed: ", strRelease, set, i4);
        }
        Throwable cause = th.getCause();
        if (cause == null) {
            return;
        }
        int i5 = i / 2;
        if (i5 <= 10) {
            i5 = 10;
        }
        LIZLLL(cause, printWriter, "Caused by: ", str2, set, i5);
    }
}
