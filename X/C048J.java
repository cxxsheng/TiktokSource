package X;

import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.048J, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C048J {
    public static void LIZ(ViewGroup viewGroup, View view) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -1));
        viewGroup.addView(view);
    }

    public static void LIZIZ(ViewGroup viewGroup, View view) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -2));
        viewGroup.addView(view);
    }

    public static final void LIZJ(TextView textView, Integer num) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (num == null) {
            textView.getPaint().setStrokeWidth(0.0f);
            textView.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        } else {
            textView.getPaint().setStrokeWidth((Math.max(400, num.intValue()) - 400) / 150);
            textView.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        }
    }
}
