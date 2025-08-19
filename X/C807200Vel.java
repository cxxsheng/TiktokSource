package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.bean.PadRightSafeAreaClazz;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS34S0001000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Vel, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807200Vel {
    public static final ConcurrentHashMap<Integer, ArrayList<WeakReference<View>>> LIZ = new ConcurrentHashMap<>();

    public static void LIZIZ(int i, C807250Veq c807250Veq) {
        ArrayList<WeakReference<View>> arrayList = LIZ.get(Integer.valueOf(i));
        if (arrayList != null) {
            Iterator<WeakReference<View>> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                WeakReference<View> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                View view = next.get();
                if (view != null) {
                    LIZJ(view, c807250Veq);
                }
            }
        }
    }

    public static void LIZJ(View view, C807250Veq c807250Veq) {
        int i;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        PadRightSafeAreaClazz padRightSafeAreaClazz;
        if (c807250Veq != null && (padRightSafeAreaClazz = c807250Veq.LIZ) != null) {
            i = C2265781DfZ.LIZ[padRightSafeAreaClazz.ordinal()];
        } else {
            i = -1;
        }
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null) {
                Iterator<View> it = new C807240Vep(viewGroup2).iterator();
                while (true) {
                    C807230Veo c807230Veo = (C807230Veo) it;
                    if (c807230Veo.hasNext()) {
                        View view2 = (View) c807230Veo.next();
                        if (view2.getId() == R.id.pr2 || view2.getId() == R.id.vac) {
                            View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.v_3, view2);
                            if (viewLJIIZILJ != null) {
                                viewLJIIZILJ.requestLayout();
                            }
                            View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id._4ld_res_0x7f0ac674, view2);
                            if (viewLJIIZILJ2 != null) {
                                viewLJIIZILJ2.setPivotX(0.0f);
                                viewLJIIZILJ2.setPivotY(0.0f);
                                viewLJIIZILJ2.setScaleX(1.0f);
                                viewLJIIZILJ2.setScaleY(1.0f);
                            }
                        }
                    } else {
                        return;
                    }
                }
            }
        } else if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            Iterator<View> it2 = new C807210Vem(viewGroup).iterator();
            while (true) {
                C807220Ven c807220Ven = (C807220Ven) it2;
                if (c807220Ven.hasNext()) {
                    View view3 = (View) c807220Ven.next();
                    if (view3.getId() == R.id.pr2 || view3.getId() == R.id.vac) {
                        float f = c807250Veq.LIZIZ / 418.0f;
                        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.v_3, view3);
                        if (viewLJIIZILJ3 != null) {
                            viewLJIIZILJ3.requestLayout();
                        }
                        View viewLJIIZILJ4 = UiSizeChangeExtKt.LJIIZILJ(R.id._4ld_res_0x7f0ac674, view3);
                        if (viewLJIIZILJ4 != null) {
                            DuxWindowAdaptManager.INSTANCE.getClass();
                            viewLJIIZILJ4.setPivotX(DuxWindowAdaptManager.LJI(null).LIZJ);
                            viewLJIIZILJ4.setPivotY(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            viewLJIIZILJ4.setScaleX(f);
                            viewLJIIZILJ4.setScaleY(f);
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    @JvmStatic
    public static final void LIZ(FragmentActivity context, Fragment lifecycleOwner, View feedRoot) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(feedRoot, "feedRoot");
        C2265751DfW c2265751DfW = C2265751DfW.LIZIZ;
        LIZJ(feedRoot, c2265751DfW.LIZLLL(context));
        final int iHashCode = lifecycleOwner.hashCode();
        ConcurrentHashMap<Integer, ArrayList<WeakReference<View>>> concurrentHashMap = LIZ;
        if (!concurrentHashMap.containsKey(Integer.valueOf(iHashCode))) {
            lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0UoT
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    ConcurrentHashMap<Integer, ArrayList<WeakReference<View>>> concurrentHashMap2 = C807200Vel.LIZ;
                    if (concurrentHashMap2.containsKey(Integer.valueOf(iHashCode))) {
                        concurrentHashMap2.remove(Integer.valueOf(iHashCode));
                    }
                }
            });
        }
        if (concurrentHashMap.get(Integer.valueOf(iHashCode)) == null) {
            concurrentHashMap.put(Integer.valueOf(iHashCode), new ArrayList<>());
        }
        ArrayList<WeakReference<View>> arrayList = concurrentHashMap.get(Integer.valueOf(iHashCode));
        if (arrayList != null) {
            arrayList.add(new WeakReference<>(feedRoot));
        }
        c2265751DfW.LJI(context, lifecycleOwner, new ALambdaS34S0001000_19(iHashCode, 22));
    }
}
