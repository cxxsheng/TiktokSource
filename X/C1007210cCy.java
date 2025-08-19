package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cCy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007210cCy {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(View view) {
        boolean z;
        boolean z2;
        if (view == null) {
            return false;
        }
        if (!view.canScrollVertically(-1) && !view.canScrollVertically(1)) {
            z = false;
        } else {
            z = true;
        }
        if (!view.canScrollHorizontally(-1) && !view.canScrollHorizontally(1)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(View view) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "statusBar.context");
            layoutParams.height = context.getResources().getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android"));
        }
    }
}
