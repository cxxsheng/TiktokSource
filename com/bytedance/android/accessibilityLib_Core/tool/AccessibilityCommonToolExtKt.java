package com.bytedance.android.accessibilityLib_Core.tool;

import X.C563350LwQ;
import X.C563360LwR;
import X.C563620Lwr;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.bytedance.android.accessibilityLib_Core.config.base.AbstractBaseConfig;
import com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AccessibilityCommonToolExtKt {
    public static final int LIZJ() {
        float f;
        DisplayMetrics displayMetrics;
        Resources resources = C563620Lwr.LIZ().getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            f = displayMetrics.density;
        } else {
            f = 1.0f;
        }
        return (int) ((60.0f * f) + 0.5f);
    }

    public static final void LJ(String str) {
        if (str == null) {
        }
    }

    public static final void LIZLLL(Function0 block, boolean z) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (z) {
            block.invoke();
        }
    }

    public static final void LIZ(IBaseConfig config, Function1<? super IBaseConfig, Unit> visit) {
        IBaseConfig iBaseConfig;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(visit, "visit");
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(config);
        while (!arrayDeque.isEmpty()) {
            IBaseConfig iBaseConfig2 = (IBaseConfig) arrayDeque.removeFirst();
            visit.invoke(iBaseConfig2);
            if (iBaseConfig2 instanceof AbstractBaseConfig) {
                Iterator<C563350LwQ> it = ((AbstractBaseConfig) iBaseConfig2).LIZIZ.LIZIZ.iterator();
                while (it.hasNext()) {
                    C563360LwR c563360LwR = it.next().LIZ;
                    if (c563360LwR != null && (iBaseConfig = c563360LwR.LIZ) != null) {
                        arrayDeque.add(iBaseConfig);
                    }
                }
            }
        }
    }

    public static final void LIZIZ(View view, Function1<? super View, Boolean> condition, final Function1<? super View, Unit> visit) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(visit, "visit");
        if (!(view instanceof ViewGroup)) {
            LIZLLL(new ALambdaS529S0200000_4((Function1) visit, (Function1<? super View, Unit>) view, (View) 0), condition.invoke(view).booleanValue());
            return;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(view);
        while (!arrayDeque.isEmpty()) {
            final ViewGroup viewGroup = (ViewGroup) arrayDeque.removeFirst();
            Intrinsics.checkNotNull(viewGroup);
            LIZLLL(new Function0<Unit>() { // from class: com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt$bfsVisitWithCondition$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Function1<View, Unit> function1 = visit;
                    ViewGroup viewGroup2 = viewGroup;
                    Intrinsics.checkNotNull(viewGroup2);
                    function1.invoke(viewGroup2);
                    return Unit.INSTANCE;
                }
            }, condition.invoke(viewGroup).booleanValue());
            for (View view2 : ViewGroupKt.getChildren(viewGroup)) {
                LIZLLL(new ALambdaS529S0200000_4((Function1) visit, (Function1<? super View, Unit>) view2, (View) 1), condition.invoke(view2).booleanValue());
                if (view2 instanceof ViewGroup) {
                    arrayDeque.add(view2);
                }
            }
        }
    }
}
