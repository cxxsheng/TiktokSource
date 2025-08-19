package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10N3, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10N3 {
    public static Drawable LIZ(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(DuxUnitExtensionKt.dp2px(4.0f));
        if (ProfileDarkBgExp.LIZIZ) {
            i = R.color.__res_0x7f060004;
        } else {
            i = R.color.BGPrimary;
        }
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
        gradientDrawable.setStroke((int) DuxUnitExtensionKt.dp2px(0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600f2));
        return gradientDrawable;
    }
}
