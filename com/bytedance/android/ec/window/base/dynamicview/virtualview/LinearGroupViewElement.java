package com.bytedance.android.ec.window.base.dynamicview.virtualview;

import X.AbstractC616920O1n;
import X.C0O0Z;
import X.C0O1C;
import X.C0O1H;
import X.C0O1Z;
import X.C617010O1w;
import X.InterfaceC616940O1p;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LinearGroupViewElement<LP extends ViewGroup.LayoutParams> extends UIViewGroup<C617010O1w, LP, ConstraintLayout.LayoutParams, C0O1H> {
    public static final C0O1C<C617010O1w> LJIIJJI = new C0O1C<>(LinearGroupViewElement$Companion$constraintGroupMaker$1.INSTANCE);
    public final Lazy LJIIJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0O1H, java.lang.Object] */
    @Override // com.bytedance.android.ec.window.base.dynamicview.virtualview.UIViewGroup
    public final C0O1H LJFF() {
        return C0O0Z.LIZ(this.LJII, C0O1H.class);
    }

    public final boolean LJI() {
        return ((Boolean) this.LJIIJ.getValue()).booleanValue();
    }

    @Override // X.AbstractC616920O1n
    public final void LJ(View view) {
        boolean z;
        float f;
        C617010O1w v = (C617010O1w) view;
        Intrinsics.checkNotNullParameter(v, "v");
        super.LJ(v);
        float f2 = this.LIZJ.LIZJ;
        if (f2 > 0.0f) {
            v.setRadius(f2);
        }
        Iterator it = this.LJIIIIZZ.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((AbstractC616920O1n) it.next()).LIZLLL, "expander")) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        int i2 = 0;
        for (Object obj : this.LJIIIIZZ) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            AbstractC616920O1n abstractC616920O1n = (AbstractC616920O1n) obj;
            Context context = v.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View viewLIZLLL = abstractC616920O1n.LIZLLL(context, false);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) abstractC616920O1n.LIZJ(abstractC616920O1n.LIZJ);
            if (Intrinsics.areEqual(abstractC616920O1n.LIZLLL, "expander")) {
                if (LJI()) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
                }
            }
            if (i >= 0 && i < i2) {
                z = true;
            } else {
                z = false;
            }
            AbstractC616920O1n abstractC616920O1n2 = (AbstractC616920O1n) CollectionsKt___CollectionsKt.getOrNull(this.LJIIIIZZ, i2 - 1);
            AbstractC616920O1n abstractC616920O1n3 = (AbstractC616920O1n) CollectionsKt___CollectionsKt.getOrNull(this.LJIIIIZZ, i3);
            if (!Intrinsics.areEqual(abstractC616920O1n2, abstractC616920O1n)) {
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                if (LJI()) {
                    layoutParams.verticalBias = f;
                } else {
                    layoutParams.horizontalBias = f;
                }
                if (abstractC616920O1n2 != null) {
                    int i4 = abstractC616920O1n2.LIZIZ;
                    if (LJI()) {
                        layoutParams.topToBottom = i4;
                    } else {
                        layoutParams.leftToRight = i4;
                    }
                } else if (LJI()) {
                    layoutParams.topToTop = 0;
                } else {
                    layoutParams.leftToLeft = 0;
                }
                if (abstractC616920O1n3 != null) {
                    int i5 = abstractC616920O1n3.LIZIZ;
                    if (LJI()) {
                        layoutParams.bottomToTop = i5;
                    } else {
                        layoutParams.rightToLeft = i5;
                    }
                } else if (LJI()) {
                    layoutParams.bottomToBottom = 0;
                } else {
                    layoutParams.rightToRight = 0;
                }
                if (LJI()) {
                    if (((ViewGroup.MarginLayoutParams) layoutParams).height == -1) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
                    }
                } else if (((ViewGroup.MarginLayoutParams) layoutParams).width == -1) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
                }
            }
            abstractC616920O1n.LIZIZ(this.LJIIIZ.getValue(), layoutParams, this.LJIIIIZZ);
            v.addView(viewLIZLLL, layoutParams);
            i2 = i3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearGroupViewElement(String uniqueId, C0O1Z uiParam, JsonObject jsonObject, int i, InterfaceC616940O1p<LP, Object> filler, List<? extends AbstractC616920O1n<? extends View, ConstraintLayout.LayoutParams>> uiViewElements) {
        super(uniqueId, i, uiParam, LJIIJJI, jsonObject, "linear_group", filler, uiViewElements);
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(uiParam, "uiParam");
        Intrinsics.checkNotNullParameter(filler, "filler");
        Intrinsics.checkNotNullParameter(uiViewElements, "uiViewElements");
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14((LinearGroupViewElement) this, 76));
    }
}
