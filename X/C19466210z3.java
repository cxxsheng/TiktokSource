package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.10z3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19466210z3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(Context context, TextView txtDesc, boolean z) {
        Intrinsics.checkNotNullParameter(txtDesc, "txtDesc");
        Intrinsics.checkNotNullParameter(context, "context");
        LIZIZ(0, context, txtDesc, txtDesc, z);
    }

    public static GradientDrawable LIZ(int i, Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(UnitUtils.dp2px(i));
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060040);
        int iCompositeColors = ColorUtils.compositeColors(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        if (z) {
            gradientDrawable.setStroke(UnitUtils.dp2px(0.5d), iCompositeColors);
        }
        gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        return gradientDrawable;
    }

    public static void LIZIZ(int i, final Context context, final View container, TextView txtDesc, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(txtDesc, "txtDesc");
        Intrinsics.checkNotNullParameter(container, "container");
        int iDp2px = UnitUtils.dp2px(1.0d);
        if (z) {
            container.setPadding(UnitUtils.dp2px(4.0d), iDp2px, UnitUtils.dp2px(4.0d), iDp2px);
            if (i == 1) {
                TimonTransmit.android_view_View_post(container, new Runnable() { // from class: X.10z6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view = container;
                        view.setBackground(C19466210z3.LIZ(view.getHeight(), context, false));
                    }
                });
                return;
            } else {
                container.setBackground(LIZ(2, context, true));
                return;
            }
        }
        container.setPadding(0, iDp2px, 0, iDp2px);
        container.setBackground(null);
    }
}
