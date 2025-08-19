package com.alibaba.gaiax.render.view;

import X.C2296541Eo5;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsoluteLayout;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.render.node.GXNode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXViewLayoutParamsUtils {
    public static final GXViewLayoutParamsUtils INSTANCE = new GXViewLayoutParamsUtils();

    public final AbsoluteLayout.LayoutParams createLayoutParams(GXNode data, C2296541Eo5 c2296541Eo5, float f, float f2) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (c2296541Eo5 != null) {
            return new AbsoluteLayout.LayoutParams((int) c2296541Eo5.LIZJ, (int) c2296541Eo5.LIZLLL, ((int) c2296541Eo5.LIZ) + ((int) f), ((int) c2296541Eo5.LIZIZ) + ((int) f2));
        }
        return new AbsoluteLayout.LayoutParams(-2, -2, 0, 0);
    }

    public final void updateLayoutParams(View view, C2296541Eo5 layout, float f, float f2) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layout, "layout");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i = (int) layout.LIZJ;
        int i2 = (int) layout.LIZLLL;
        layoutParams.width = i;
        layoutParams.height = i2;
        if (layoutParams instanceof AbsoluteLayout.LayoutParams) {
            AbsoluteLayout.LayoutParams layoutParams2 = (AbsoluteLayout.LayoutParams) layoutParams;
            layoutParams2.x = ((int) layout.LIZ) + ((int) f);
            layoutParams2.y = ((int) layout.LIZIZ) + ((int) f2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }
}
