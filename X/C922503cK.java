package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03cK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C922503cK {
    public static void LIZ(View view, float f, float f2, float f3, int i) {
        float f4;
        if ((i & 1) != 0) {
            f = Float.MAX_VALUE;
        }
        if ((i & 2) != 0) {
            f2 = Float.MAX_VALUE;
        }
        if ((i & 4) != 0) {
            f4 = Float.MAX_VALUE;
        } else {
            f4 = 0.0f;
        }
        if ((i & 8) != 0) {
            f3 = Float.MAX_VALUE;
        }
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (f != Float.MAX_VALUE) {
            marginLayoutParams.leftMargin = (int) UIUtils.dip2Px(view.getContext(), f);
        }
        if (f2 != Float.MAX_VALUE) {
            marginLayoutParams.rightMargin = (int) UIUtils.dip2Px(view.getContext(), f2);
        }
        if (f4 != Float.MAX_VALUE) {
            marginLayoutParams.topMargin = (int) UIUtils.dip2Px(view.getContext(), f4);
        }
        if (f3 != Float.MAX_VALUE) {
            marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(view.getContext(), f3);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
    }
}
