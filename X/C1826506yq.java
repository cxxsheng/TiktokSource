package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06yq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1826506yq {
    static {
        new C1826506yq();
    }

    @JvmStatic
    public static final void LIZ(Context context, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (view != null) {
            int statusBarHeight = UIUtils.getStatusBarHeight(context);
            if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = statusBarHeight + marginLayoutParams.topMargin;
                return;
            }
            Logger.throwException(new Exception("Mention the top margin of titleBar"));
        }
    }
}
