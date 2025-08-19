package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;

/* renamed from: X.0HZA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HZA {
    public static boolean LIZ = false;
    public static int LIZIZ = 3;
    public static boolean LIZJ;
    public static String LIZLLL;
    public static volatile ALog.LogInstance LJ;

    static {
        new InterfaceC450600Hex() { // from class: X.0HZe
            @Override // X.InterfaceC450600Hex
            public final void d(String str) {
            }

            @Override // X.InterfaceC450600Hex
            public final boolean debug() {
                return false;
            }
        };
        LIZLLL = "";
    }

    public static void LIZ(String str) {
        LIZIZ("", str);
    }

    public static void LIZLLL(String str) {
        LJ("", str);
    }

    public static void LIZIZ(String str, String str2) {
        if (LIZJ) {
            if (LJ != null) {
                ALog.LogInstance logInstance = LJ;
                String str3 = LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("\t>>>\t");
                sb.append(str2);
                logInstance.i(str3, StringBuilderCache.release(sb));
                return;
            }
            String str4 = LIZLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("\t>>>\t");
            sb2.append(str2);
            ALog.i(str4, StringBuilderCache.release(sb2));
            return;
        }
        if (LIZIZ > 3 || !LIZ) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("\t>>>\t");
        sb3.append(str2);
        StringBuilderCache.release(sb3);
    }

    public static void LJ(String str, String str2) {
        if (LIZJ) {
            if (LJ != null) {
                ALog.LogInstance logInstance = LJ;
                String str3 = LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("\t>>>\t");
                sb.append(str2);
                logInstance.e(str3, StringBuilderCache.release(sb));
                return;
            }
            String str4 = LIZLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("\t>>>\t");
            sb2.append(str2);
            ALog.e(str4, StringBuilderCache.release(sb2));
            return;
        }
        if (LIZIZ > 6 || !LIZ) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("\t>>> ");
        sb3.append(str2);
        StringBuilderCache.release(sb3);
    }

    public static void LJI(String str, String str2) {
        if (LIZJ) {
            if (LJ != null) {
                ALog.LogInstance logInstance = LJ;
                String str3 = LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("\t>>>\t");
                sb.append(str2);
                logInstance.i(str3, StringBuilderCache.release(sb));
                return;
            }
            String str4 = LIZLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("\t>>>\t");
            sb2.append(str2);
            ALog.i(str4, StringBuilderCache.release(sb2));
            return;
        }
        if (LIZIZ > 4 || !LIZ) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("\t>>>\t");
        sb3.append(str2);
        StringBuilderCache.release(sb3);
    }

    public static void LJIIIIZZ(String str, String str2) {
        if (LIZJ) {
            if (LJ != null) {
                ALog.LogInstance logInstance = LJ;
                String str3 = LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("\t>>>\t");
                sb.append(str2);
                logInstance.i(str3, StringBuilderCache.release(sb));
                return;
            }
            String str4 = LIZLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("\t>>>\t");
            sb2.append(str2);
            ALog.i(str4, StringBuilderCache.release(sb2));
            return;
        }
        if (LIZIZ > 2 || !LIZ) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("\t>>>\t");
        sb3.append(str2);
        StringBuilderCache.release(sb3);
    }

    public static void LJIIIZ(String str, String str2) {
        if (LIZJ) {
            if (LJ != null) {
                ALog.LogInstance logInstance = LJ;
                String str3 = LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("\t>>>\t");
                sb.append(str2);
                logInstance.w(str3, StringBuilderCache.release(sb));
                return;
            }
            String str4 = LIZLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("\t>>>\t");
            sb2.append(str2);
            ALog.w(str4, StringBuilderCache.release(sb2));
            return;
        }
        if (LIZIZ > 5 || !LIZ) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("\t>>>\t");
        sb3.append(str2);
        StringBuilderCache.release(sb3);
    }

    public static void LIZJ(String str, String str2, Throwable th) {
        String str3 = LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("\t>>>\t");
        sb.append(str2);
        sb.append(th.getMessage());
        LIZIZ(str3, StringBuilderCache.release(sb));
    }

    public static void LJFF(String str, String str2, Throwable th) {
        String str3 = LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("\t>>>\t");
        sb.append(str2);
        sb.append(th.getMessage());
        LJ(str3, StringBuilderCache.release(sb));
    }

    public static void LJII(String str, String str2, Throwable th) {
        String message;
        String str3 = LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("\t>>>\t");
        sb.append(str2);
        sb.append("\t>>>\t");
        if (th == null) {
            message = "null";
        } else {
            message = th.getMessage();
        }
        sb.append(message);
        LJI(str3, StringBuilderCache.release(sb));
    }
}
