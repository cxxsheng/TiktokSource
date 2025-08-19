package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03cN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C922803cN {
    public static void LIZ(float f, View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = (int) UIUtils.dip2Px(v.getContext(), f);
        marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(v.getContext(), 0.0f);
    }
}
