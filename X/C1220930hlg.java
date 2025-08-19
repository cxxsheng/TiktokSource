package X;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import com.ss.android.ugc.aweme.experiment.InflateLock2AB;
import com.ss.android.ugc.aweme.experiment.InflateLockAB;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.0hlg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1220930hlg {
    public static volatile boolean LJ;
    public static volatile boolean LJFF;
    public static volatile boolean LJI;
    public final Map<String, LayoutInflater> LIZ = new ConcurrentHashMap();
    public InterfaceC1220940hlh LIZIZ;
    public final C1220950hli LIZJ;
    public volatile boolean LIZLLL;

    public static boolean LJI(C1220930hlg c1220930hlg) {
        if (c1220930hlg != null && LJ && c1220930hlg.LIZLLL) {
            return true;
        }
        return false;
    }

    public C1220930hlg(int i) {
        C1220950hli c1220950hli;
        if (Build.VERSION.SDK_INT >= 26 && !C1220950hli.LJIIL) {
            c1220950hli = new C1220950hli(i);
        } else {
            c1220950hli = null;
        }
        this.LIZJ = c1220950hli;
    }

    public static Resources LIZLLL(C1220930hlg c1220930hlg) {
        C1220950hli c1220950hli;
        InterfaceC1220940hlh interfaceC1220940hlh;
        if (!LJFF(c1220930hlg) || (c1220950hli = c1220930hlg.LIZJ) == null || (interfaceC1220940hlh = c1220930hlg.LIZIZ) == null) {
            return null;
        }
        return c1220950hli.LJII(interfaceC1220940hlh);
    }

    public static Resources.Theme LJ(C1220930hlg c1220930hlg) {
        C1220950hli c1220950hli;
        InterfaceC1220940hlh interfaceC1220940hlh;
        if (!LJFF(c1220930hlg) || (c1220950hli = c1220930hlg.LIZJ) == null || (interfaceC1220940hlh = c1220930hlg.LIZIZ) == null) {
            return null;
        }
        return c1220950hli.LJIIIIZZ(interfaceC1220940hlh);
    }

    public static boolean LJFF(C1220930hlg c1220930hlg) {
        if (LJI(c1220930hlg) && LJFF && LJI) {
            return true;
        }
        return false;
    }

    public static void LJII(C1220930hlg c1220930hlg) {
        C1220950hli c1220950hli;
        if (LJFF(c1220930hlg) && (c1220950hli = c1220930hlg.LIZJ) != null && c1220950hli.LJ > 0) {
            c1220950hli.LIZJ();
        }
    }

    public static void LJIIIIZZ(C1220930hlg c1220930hlg) {
        C1220950hli c1220950hli;
        if (LJFF(c1220930hlg) && (c1220950hli = c1220930hlg.LIZJ) != null && c1220950hli.LJ > 0) {
            c1220950hli.LIZJ();
        }
    }

    public static void LJIIIZ(C1220930hlg c1220930hlg) {
        C1220950hli c1220950hli;
        if (LJFF(c1220930hlg) && (c1220950hli = c1220930hlg.LIZJ) != null && c1220950hli.LJ > 0) {
            c1220950hli.LIZJ();
        }
    }

    public static void LJIIJJI(C1220930hlg c1220930hlg) {
        if (c1220930hlg == null) {
            return;
        }
        c1220930hlg.LIZLLL = false;
        ((ConcurrentHashMap) c1220930hlg.LIZ).clear();
        C1220950hli c1220950hli = c1220930hlg.LIZJ;
        if (c1220950hli != null) {
            c1220950hli.LIZJ();
        }
        synchronized (c1220930hlg) {
            c1220930hlg.LIZIZ = null;
        }
    }

    public static AssetManager LIZIZ(C1220930hlg c1220930hlg) {
        C1220950hli c1220950hli;
        InterfaceC1220940hlh interfaceC1220940hlh;
        Resources resourcesLJII;
        if (!LJFF(c1220930hlg) || (c1220950hli = c1220930hlg.LIZJ) == null || (interfaceC1220940hlh = c1220930hlg.LIZIZ) == null || C1220950hli.LJIIL || c1220950hli.LJI() == 0 || (resourcesLJII = c1220950hli.LJII(interfaceC1220940hlh)) == null) {
            return null;
        }
        return resourcesLJII.getAssets();
    }

    public final LayoutInflater LIZ(Context context, String str) {
        LayoutInflater layoutInflaterLIZ;
        LayoutInflater layoutInflater = (LayoutInflater) ((ConcurrentHashMap) this.LIZ).get(str);
        if (layoutInflater == null) {
            synchronized (this) {
                InterfaceC1220940hlh interfaceC1220940hlh = this.LIZIZ;
                if (interfaceC1220940hlh != null) {
                    layoutInflaterLIZ = interfaceC1220940hlh.LIZ();
                } else {
                    layoutInflaterLIZ = null;
                }
            }
            if (layoutInflaterLIZ != null) {
                LayoutInflater layoutInflaterCloneInContext = layoutInflaterLIZ.cloneInContext(context);
                ((ConcurrentHashMap) this.LIZ).put(str, layoutInflaterCloneInContext);
                return layoutInflaterCloneInContext;
            }
            return layoutInflaterLIZ;
        }
        return layoutInflater;
    }

    public final LayoutInflater LIZJ(Context context, String str) {
        String[] strArrLIZIZ;
        String name;
        if (this.LIZIZ != null) {
            Lazy lazy = InflateLockAB.LIZJ;
            if (!((C1220960hlj) lazy.getValue()).LIZ() || (strArrLIZIZ = ((C1220960hlj) lazy.getValue()).LIZIZ()) == null || !ArraysKt___ArraysKt.contains(strArrLIZIZ, str) || (name = ThreadMethodProxy.currentThread().getName()) == null) {
                return null;
            }
            String[] strArrLIZJ = ((C1220960hlj) lazy.getValue()).LIZJ();
            if (strArrLIZJ != null && ArraysKt___ArraysKt.contains(strArrLIZJ, name)) {
                return LIZ(context, name);
            }
            if (((Boolean) InflateLock2AB.LIZ.getValue()).booleanValue() && !name.equals("main")) {
                return LIZ(context, "other");
            }
        }
        return null;
    }

    public static C1220930hlg LJIIJ(int i, boolean z, InterfaceC1220940hlh interfaceC1220940hlh) {
        C1220930hlg c1220930hlg = new C1220930hlg(i);
        c1220930hlg.LIZLLL = z;
        synchronized (c1220930hlg) {
            c1220930hlg.LIZIZ = interfaceC1220940hlh;
        }
        return c1220930hlg;
    }
}
