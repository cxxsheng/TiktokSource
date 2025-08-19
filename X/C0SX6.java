package X;

import android.content.Context;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SX6, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SX6 {
    public static C728340Sar LIZ(Context context, int i, Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        C728340Sar c728340Sar = new C728340Sar(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, (int) UIUtils.dip2Px(context, 72.0f));
        layoutParams.topMargin = C706770RhA.LJIILIIL(context);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = i;
        c728340Sar.c.setBackground(c728340Sar.getContext().getResources().getDrawable(R.drawable.__res_0x7f081c8d));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c728340Sar, layoutParams);
        c728340Sar.o = function0;
        return c728340Sar;
    }
}
