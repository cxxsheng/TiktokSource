package X;

import android.content.Context;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SzJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C743500SzJ {
    public static C743860Szt LIZ(Context context, int i, int i2, float f, int i3, float f2, Float f3) {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        C743860Szt c743860Szt = new C743860Szt(context, f2, f3);
        if (i == 0 && i2 == 0) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        } else {
            layoutParams = new FrameLayout.LayoutParams(i, i2);
        }
        layoutParams.gravity = i3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c743860Szt, layoutParams);
        c743860Szt.setDeltaX(f);
        c743860Szt.setLayerType(1, null);
        return c743860Szt;
    }
}
