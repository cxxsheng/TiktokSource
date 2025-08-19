package com.bytedance.android.ec.window.base.dynamicview.virtualview;

import X.AbstractC616920O1n;
import X.C0O1C;
import X.C0O1Z;
import X.InterfaceC616940O1p;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import com.bytedance.commerce.uikit.roundedlayout.RoundedFrameLayout;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class FrameGroupViewElement<LP extends ViewGroup.LayoutParams> extends UIViewGroup<RoundedFrameLayout, LP, FrameLayout.LayoutParams, Object> {
    public static final C0O1C<RoundedFrameLayout> LJIIJ = new C0O1C<>(AFLambdaS368S0000000_14.get$arr$(23));

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC616920O1n
    public final void LJ(View view) {
        RoundedFrameLayout v = (RoundedFrameLayout) view;
        Intrinsics.checkNotNullParameter(v, "v");
        super.LJ(v);
        float f = this.LIZJ.LIZJ;
        if (f > 0.0f) {
            v.setRadius((int) f);
        }
        for (AbstractC616920O1n abstractC616920O1n : this.LJIIIIZZ) {
            Context context = v.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View viewLIZLLL = abstractC616920O1n.LIZLLL(context, false);
            ViewGroup.LayoutParams layoutParamsLIZJ = abstractC616920O1n.LIZJ(abstractC616920O1n.LIZJ);
            abstractC616920O1n.LIZIZ(null, layoutParamsLIZJ, this.LJIIIIZZ);
            v.addView(viewLIZLLL, layoutParamsLIZJ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameGroupViewElement(String uniqueId, C0O1Z uiParam, JsonObject jsonObject, int i, InterfaceC616940O1p<LP, Object> filler, List<? extends AbstractC616920O1n<? extends View, FrameLayout.LayoutParams>> uiViewElements) {
        super(uniqueId, i, uiParam, LJIIJ, jsonObject, "frame_group", filler, uiViewElements);
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(uiParam, "uiParam");
        Intrinsics.checkNotNullParameter(filler, "filler");
        Intrinsics.checkNotNullParameter(uiViewElements, "uiViewElements");
    }
}
