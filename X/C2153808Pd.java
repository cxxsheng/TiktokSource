package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Pd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2153808Pd {
    public static final /* synthetic */ int LIZ = 0;

    public static C08N5 LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C08N5 c08n5 = new C08N5(context);
        TextView textView = c08n5.b;
        if (textView != null) {
            textView.setTextSize(2, 10.0f);
        }
        TextView textView2 = c08n5.a;
        if (textView2 != null) {
            textView2.setTextSize(2, 10.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c08n5, new ViewGroup.MarginLayoutParams(-2, C0NV7.LIZ(14)));
        return c08n5;
    }

    public static ECDraweeView LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
        eCDraweeView.setAdjustMode(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, new ViewGroup.MarginLayoutParams(-2, C0NV7.LIZ(14)));
        return eCDraweeView;
    }

    public static C2153508Pa LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2153508Pa c2153508Pa = new C2153508Pa(context);
        TextView textView = c2153508Pa.b;
        if (textView != null) {
            textView.setTextSize(2, 10.0f);
        }
        TextView textView2 = c2153508Pa.a;
        if (textView2 != null) {
            textView2.setTextSize(2, 10.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2153508Pa, new ViewGroup.MarginLayoutParams(-2, C0NV7.LIZ(14)));
        return c2153508Pa;
    }

    public static TextView LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textView = new TextView(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setCornerRadius(C357840Dtj.LIZIZ(2));
        ViewCompat.setBackground(textView, gradientDrawable);
        textView.setTextSize(2, 10.0f);
        textView.setPadding(C357840Dtj.LIZIZ(4), 0, C357840Dtj.LIZIZ(4), 0);
        textView.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.MarginLayoutParams(-2, C0NV7.LIZ(14)));
        return textView;
    }
}
