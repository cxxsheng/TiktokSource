package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XZL, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XZL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(boolean z, TextView... textViews) {
        String str;
        Intrinsics.checkNotNullParameter(textViews, "textViews");
        if (z) {
            str = "#FFFFFF";
        } else {
            str = "#161823";
        }
        for (TextView textView : textViews) {
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            }
        }
    }

    public static void LIZ(Context context, boolean z, View... views) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(views, "views");
        if (z) {
            str = "#08000000";
        } else {
            str = "#03161823";
        }
        for (View view : views) {
            if (view != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                gradientDrawable.setCornerRadius(UIUtils.dip2Px(context, 4.0f));
                view.setBackground(gradientDrawable);
            }
        }
    }
}
