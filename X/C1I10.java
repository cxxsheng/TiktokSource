package X;

import android.util.DisplayMetrics;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.common.live_data.NextLiveData;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I10, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I10 {
    public static final ConcurrentHashMap<Integer, BreakPointUpdate> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, C1I11> LIZIZ = new ConcurrentHashMap<>();
    public static CopyOnWriteArraySet<C1218020hgz> LIZJ = new CopyOnWriteArraySet<>();

    public static CopyOnWriteArraySet LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object obj = LJIIIIZZ(view).get(Integer.valueOf(R.id.go__res_0x7f0a2f63));
        if (obj instanceof CopyOnWriteArraySet) {
            return (CopyOnWriteArraySet) obj;
        }
        return null;
    }

    public static View.OnLayoutChangeListener LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object obj = LJIIIIZZ(view).get(Integer.valueOf(R.id.go__res_0x7f0a2f65));
        if (obj instanceof View.OnLayoutChangeListener) {
            return (View.OnLayoutChangeListener) obj;
        }
        return null;
    }

    public static NextLiveData LJI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object obj = LJIIIIZZ(view).get(Integer.valueOf(R.id.go__res_0x7f0a2f66));
        if (obj instanceof NextLiveData) {
            return (NextLiveData) obj;
        }
        return null;
    }

    public static View.OnLayoutChangeListener LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object obj = LJIIIIZZ(view).get(Integer.valueOf(R.id.gpb));
        if (obj instanceof View.OnLayoutChangeListener) {
            return (View.OnLayoutChangeListener) obj;
        }
        return null;
    }

    public static NextLiveData LJIIIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object obj = LJIIIIZZ(view).get(Integer.valueOf(R.id.gpe));
        if (obj instanceof NextLiveData) {
            return (NextLiveData) obj;
        }
        return null;
    }

    public static CopyOnWriteArraySet LJIIJ(View view) {
        if (view == null) {
            return LIZJ;
        }
        Object obj = LJIIIIZZ(view).get(Integer.valueOf(R.id.go_));
        if (obj instanceof CopyOnWriteArraySet) {
            return (CopyOnWriteArraySet) obj;
        }
        return null;
    }

    public static C1I11 LJ(View view) {
        int iIdentityHashCode;
        if (view == null) {
            C1EI9.LIZIZ("DuxViewConfigStore", "getGlobalWindowSizeUpdateOrNull：view is null", null);
            iIdentityHashCode = 0;
        } else {
            iIdentityHashCode = System.identityHashCode(view);
        }
        C1I11 c1i11 = LIZIZ.get(Integer.valueOf(iIdentityHashCode));
        if (iIdentityHashCode == 0 || c1i11 == null) {
            return null;
        }
        return c1i11;
    }

    public static ConcurrentHashMap LJIIIIZZ(View view) {
        ConcurrentHashMap concurrentHashMap;
        Object tag = view.getTag(R.id.gpc);
        ConcurrentHashMap concurrentHashMap2 = null;
        if (tag instanceof ConcurrentHashMap) {
            concurrentHashMap = (ConcurrentHashMap) tag;
        } else {
            concurrentHashMap = null;
        }
        if (concurrentHashMap != null) {
            return concurrentHashMap;
        }
        synchronized (view) {
            Object tag2 = view.getTag(R.id.gpc);
            if (tag2 instanceof ConcurrentHashMap) {
                concurrentHashMap2 = (ConcurrentHashMap) tag2;
            }
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                view.setTag(R.id.gpc, concurrentHashMap2);
            }
        }
        return concurrentHashMap2;
    }

    public static C1I11 LIZLLL(View view) {
        int iIdentityHashCode;
        C1I11 c1i11LJ = LJ(view);
        if (c1i11LJ != null) {
            return c1i11LJ;
        }
        DisplayMetrics displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        float f = displayMetrics.widthPixels;
        float f2 = displayMetrics.density;
        C1I11 c1i11 = new C1I11(3, new AvailableWindowSize(f / f2, displayMetrics.heightPixels / f2), -1, false, false, false, false, DuxConfig.LIZIZ, DuxConfig.LIZJ, false, 0, null);
        if (view == null) {
            iIdentityHashCode = 0;
        } else {
            iIdentityHashCode = System.identityHashCode(view);
        }
        LIZIZ.put(Integer.valueOf(iIdentityHashCode), c1i11);
        return c1i11;
    }

    public static BreakPointUpdate LIZJ(View view) {
        int iIdentityHashCode;
        BreakPointClass breakPointClassPrevious;
        BreakPointClass breakPointClass = null;
        if (view == null) {
            C1EI9.LIZIZ("DuxViewConfigStore", "getGlobalBreakPointUpdate：view is null", null);
            iIdentityHashCode = 0;
        } else {
            iIdentityHashCode = System.identityHashCode(view);
        }
        BreakPointUpdate breakPointUpdate = LIZ.get(Integer.valueOf(iIdentityHashCode));
        if (iIdentityHashCode != 0 && breakPointUpdate != null) {
            return breakPointUpdate;
        }
        DisplayMetrics displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        float f = displayMetrics.widthPixels;
        float f2 = displayMetrics.density;
        AvailableWindowSize availableWindowSize = new AvailableWindowSize(f / f2, displayMetrics.heightPixels / f2);
        List<BreakPointClass> list = BreakPointConfig.LIZLLL;
        ListIterator<BreakPointClass> listIterator = list.listIterator(list.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                breakPointClassPrevious = listIterator.previous();
                if (availableWindowSize.getWidth() >= breakPointClassPrevious.LIZ) {
                    break;
                }
            } else {
                breakPointClassPrevious = null;
                break;
            }
        }
        BreakPointClass breakPointClass2 = breakPointClassPrevious;
        if (breakPointClass2 == null) {
            breakPointClass2 = BreakPointClass.LIZJ;
        }
        List<BreakPointClass> list2 = BreakPointConfig.LIZLLL;
        ListIterator<BreakPointClass> listIterator2 = list2.listIterator(list2.size());
        while (true) {
            if (!listIterator2.hasPrevious()) {
                break;
            }
            BreakPointClass breakPointClassPrevious2 = listIterator2.previous();
            if (availableWindowSize.getHeight() >= breakPointClassPrevious2.LIZ) {
                breakPointClass = breakPointClassPrevious2;
                break;
            }
        }
        BreakPointClass breakPointClass3 = breakPointClass;
        if (breakPointClass3 == null) {
            breakPointClass3 = BreakPointClass.LIZJ;
        }
        BreakPointUpdate breakPointUpdate2 = new BreakPointUpdate(1, breakPointClass2, breakPointClass3, availableWindowSize);
        LIZ.put(Integer.valueOf(iIdentityHashCode), breakPointUpdate2);
        return breakPointUpdate2;
    }

    public static void LJIIL(View view, C1I11 windowSizeUpdate) {
        Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
        if (view == null) {
            C1EI9.LIZIZ("DuxViewConfigStore", "saveGlobalWindowSizeUpdate：view is null", null);
        }
        LIZIZ.put(Integer.valueOf(System.identityHashCode(view)), windowSizeUpdate);
    }

    public static void LJIILIIL(View view, ViewOnLayoutChangeListenerC2372491HnI viewOnLayoutChangeListenerC2372491HnI) {
        Intrinsics.checkNotNullParameter(view, "view");
        Integer numValueOf = Integer.valueOf(R.id.go__res_0x7f0a2f65);
        if (viewOnLayoutChangeListenerC2372491HnI == null) {
            LJIIIIZZ(view).remove(numValueOf);
        } else {
            LJIIIIZZ(view).put(numValueOf, viewOnLayoutChangeListenerC2372491HnI);
        }
    }

    public static void LJIILJJIL(NextLiveData nextLiveData, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Integer numValueOf = Integer.valueOf(R.id.go__res_0x7f0a2f66);
        if (nextLiveData == null) {
            LJIIIIZZ(view).remove(numValueOf);
        } else {
            LJIIIIZZ(view).put(numValueOf, nextLiveData);
        }
    }

    public static void LJIILL(View view, ViewOnLayoutChangeListenerC2372481HnH viewOnLayoutChangeListenerC2372481HnH) {
        Intrinsics.checkNotNullParameter(view, "view");
        Integer numValueOf = Integer.valueOf(R.id.gpb);
        if (viewOnLayoutChangeListenerC2372481HnH == null) {
            LJIIIIZZ(view).remove(numValueOf);
        } else {
            LJIIIIZZ(view).put(numValueOf, viewOnLayoutChangeListenerC2372481HnH);
        }
    }

    public static void LJIILLIIL(NextLiveData nextLiveData, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Integer numValueOf = Integer.valueOf(R.id.gpe);
        if (nextLiveData == null) {
            LJIIIIZZ(view).remove(numValueOf);
        } else {
            LJIIIIZZ(view).put(numValueOf, nextLiveData);
        }
    }

    public static Pair LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (i != 1) {
            if (i == 2) {
                Object obj = LJIIIIZZ(view).get(Integer.valueOf(R.id.gpd));
                if (obj instanceof Pair) {
                    return (Pair) obj;
                }
                return null;
            }
            return null;
        }
        Object obj2 = LJIIIIZZ(view).get(Integer.valueOf(R.id.gpa));
        if (obj2 instanceof Pair) {
            return (Pair) obj2;
        }
        return null;
    }

    public static void LJIIJJI(View view, float f, float f2, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (i != 1) {
            if (i == 2) {
                LJIIIIZZ(view).put(Integer.valueOf(R.id.gpd), new Pair(Float.valueOf(f), Float.valueOf(f2)));
                return;
            }
            return;
        }
        LJIIIIZZ(view).put(Integer.valueOf(R.id.gpa), new Pair(Float.valueOf(f), Float.valueOf(f2)));
    }
}
