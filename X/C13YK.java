package X;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.13YK, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13YK {
    public static final ConcurrentHashMap<String, C13YN> LIZ = new ConcurrentHashMap<>();
    public static String LIZIZ = "";
    public static String LIZJ;

    public static boolean LIZIZ() {
        C13YN c13ynLIZLLL = LIZLLL(LIZIZ);
        if (c13ynLIZLLL != null) {
            return c13ynLIZLLL.LJIILLIIL;
        }
        return false;
    }

    static {
        C20091713ce c20091713ce = C20091713ce.LJIJI;
        c20091713ce.LIZ.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13YH
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                C20058513To c20058513To = (C20058513To) obj;
                if (!c20058513To.LIZJ) {
                    ConcurrentHashMap<String, C13YN> concurrentHashMap = C13YK.LIZ;
                    C13YN c13ynLIZLLL = C13YK.LIZLLL(c20058513To.LIZIZ);
                    if (c13ynLIZLLL != null) {
                        c13ynLIZLLL.LJII = SystemClock.elapsedRealtime();
                    }
                }
            }
        });
        c20091713ce.LIZJ.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13YJ
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ConcurrentHashMap<String, C13YN> concurrentHashMap = C13YK.LIZ;
                C13YN c13ynLIZLLL = C13YK.LIZLLL(((C20057313Tc) obj).LIZIZ);
                if (c13ynLIZLLL != null) {
                    c13ynLIZLLL.LJIIIZ = SystemClock.elapsedRealtime();
                }
            }
        });
        c20091713ce.LJIILL.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13YO
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ConcurrentHashMap<String, C13YN> concurrentHashMap = C13YK.LIZ;
                C13YN c13ynLIZLLL = C13YK.LIZLLL(((C13YT) obj).LIZIZ);
                if (c13ynLIZLLL != null) {
                    c13ynLIZLLL.LJIIJJI = SystemClock.elapsedRealtime();
                }
            }
        });
        c20091713ce.LJIILLIIL.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13YP
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ConcurrentHashMap<String, C13YN> concurrentHashMap = C13YK.LIZ;
                C13YN c13ynLIZLLL = C13YK.LIZLLL(((C13YQ) obj).LIZIZ);
                if (c13ynLIZLLL != null && c13ynLIZLLL.LIZIZ() < 0) {
                    c13ynLIZLLL.LJIILLIIL = true;
                }
            }
        });
        c20091713ce.LJIIZILJ.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13YL
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                Surface surface;
                C13YM c13ym = (C13YM) obj;
                ConcurrentHashMap<String, C13YN> concurrentHashMap = C13YK.LIZ;
                C13YN c13ynLIZLLL = C13YK.LIZLLL(c13ym.LIZIZ);
                if (c13ynLIZLLL != null && (surface = c13ym.LIZLLL) != null && surface.isValid() && c13ynLIZLLL.LJIIL < 0) {
                    c13ynLIZLLL.LJIIL = SystemClock.elapsedRealtime();
                }
            }
        });
        c20091713ce.LJIJ.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13YG
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                Surface surface;
                Surface surface2;
                C13YE c13ye = (C13YE) obj;
                if (c13ye.LJ) {
                    ConcurrentHashMap<String, C13YN> concurrentHashMap = C13YK.LIZ;
                    C13YN c13ynLIZLLL = C13YK.LIZLLL(c13ye.LIZIZ);
                    if (c13ynLIZLLL != null && (surface2 = c13ye.LIZLLL) != null && surface2.isValid() && c13ynLIZLLL.LJIILJJIL < 0) {
                        c13ynLIZLLL.LJIILJJIL = SystemClock.elapsedRealtime();
                        return;
                    }
                    return;
                }
                ConcurrentHashMap<String, C13YN> concurrentHashMap2 = C13YK.LIZ;
                C13YN c13ynLIZLLL2 = C13YK.LIZLLL(c13ye.LIZIZ);
                if (c13ynLIZLLL2 == null || (surface = c13ye.LIZLLL) == null || !surface.isValid() || c13ynLIZLLL2.LJIILIIL >= 0) {
                    return;
                }
                c13ynLIZLLL2.LJIILIIL = SystemClock.elapsedRealtime();
            }
        });
    }

    @JvmStatic
    public static final boolean LIZ(String str) {
        String str2 = LIZJ;
        if (TextUtils.isEmpty(str2)) {
            return true;
        }
        return TextUtils.equals(str2, str);
    }

    @JvmStatic
    public static final void LIZJ(String str) {
        C13YN c13ynLIZLLL = LIZLLL(str);
        if (c13ynLIZLLL != null && c13ynLIZLLL.LIZ <= 0) {
            c13ynLIZLLL.LIZ = SystemClock.elapsedRealtime();
        }
    }

    public static C13YN LIZLLL(String str) {
        C13YN c13ynPutIfAbsent;
        if (str != null) {
            ConcurrentHashMap<String, C13YN> concurrentHashMap = LIZ;
            C13YN c13yn = concurrentHashMap.get(str);
            if (c13yn == null && (c13ynPutIfAbsent = concurrentHashMap.putIfAbsent(str, (c13yn = new C13YN(str)))) != null) {
                c13yn = c13ynPutIfAbsent;
            }
            return c13yn;
        }
        return null;
    }
}
