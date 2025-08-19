package X;

import android.content.Context;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.046J, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C046J {
    public static C046K LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C046K c046k = new C046K(context);
        C043V c043v = new C043V(c046k.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c043v, new FrameLayout.LayoutParams(-1, -1));
        c046k.LIZIZ = c043v;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c043v, new FrameLayout.LayoutParams(-1, -1));
        return c046k;
    }
}
