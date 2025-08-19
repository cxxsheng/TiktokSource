package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728530SbA {
    public static C728830Sbe LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C728830Sbe c728830Sbe = new C728830Sbe(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) UIUtils.dip2Px(context, 110.0f), (int) UIUtils.dip2Px(context, 72.0f));
        layoutParams.topMargin = C706770RhA.LJIILIIL(context);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) UIUtils.dip2Px(context, 8.0f);
        View view = c728830Sbe.c;
        if (view != null) {
            view.setBackground(c728830Sbe.getContext().getResources().getDrawable(R.drawable.__res_0x7f081c8d));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c728830Sbe, layoutParams);
        return c728830Sbe;
    }
}
