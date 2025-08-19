package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SZh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C727620SZh {
    public static final GradientDrawable LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060c0d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060c0c)});
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(context, 2.0f));
        return gradientDrawable;
    }

    public static final GradientDrawable LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06123f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06123e)});
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(context, 2.0f));
        return gradientDrawable;
    }
}
