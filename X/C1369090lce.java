package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.beauty.api.config.BeautyListViewConfig;
import com.ss.android.ugc.aweme.tools.beauty.views.BeautyResourceImageTextView;
import com.ss.android.ugc.tools.AVViewConfig;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369090lce {
    public static BeautyResourceImageTextView LIZ(BeautyListViewConfig config, View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(config, "config");
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        config.getClass();
        ALambdaS502S0200000_29 aLambdaS502S0200000_29 = new ALambdaS502S0200000_29(config, itemView, 90);
        BeautyResourceImageTextView.Builder builder = new BeautyResourceImageTextView.Builder(context);
        aLambdaS502S0200000_29.invoke(builder);
        BeautyResourceImageTextView beautyResourceImageTextViewBuild = builder.build();
        TextView textView = beautyResourceImageTextViewBuild.getTextView();
        if (textView != null) {
            if (AVViewConfig.LJII.LIZ().LIZIZ) {
                textView.setTextSize(12.0f);
                C0X0R.LIZJ(textView);
            } else {
                textView.setTextSize(11.0f);
                textView.setTypeface(Typeface.defaultFromStyle(0));
                return beautyResourceImageTextViewBuild;
            }
        }
        return beautyResourceImageTextViewBuild;
    }

    public static Drawable LIZIZ(boolean z, float f, Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0603a7);
        if (z) {
            C0QZ3 c0qz3 = new C0QZ3();
            c0qz3.LIZLLL(1);
            c0qz3.LIZIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            c0qz3.LJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, 0);
            return c0qz3.LIZ();
        }
        C0QZ3 c0qz32 = new C0QZ3();
        c0qz32.LIZLLL(0);
        c0qz32.LIZIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        c0qz32.LIZJ(UIUtils.dip2Px(context, f));
        c0qz32.LJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, 0);
        return c0qz32.LIZ();
    }
}
