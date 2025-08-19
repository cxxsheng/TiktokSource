package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yXc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865690yXc {
    public static int LIZ(float f) {
        return (int) ((f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static int LIZIZ(float f) {
        return (int) ((f / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static int LJ(float f) {
        return (int) ((f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public static void LIZJ(View view, int i) {
        if (view != null && view.getVisibility() != i) {
            if (i == 0 || i == 8 || i == 4) {
                view.setVisibility(i);
            }
        }
    }

    public static float LIZLLL(float f, Context context) {
        if (context == null) {
            return f;
        }
        return (f * context.getResources().getDisplayMetrics().scaledDensity) / context.getResources().getDisplayMetrics().density;
    }

    public static int LJFF(float f, Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return (int) ((f * ctx.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}
