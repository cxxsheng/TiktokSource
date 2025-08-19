package X;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07JR, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07JR {
    public static int LIZ;
    public static int LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static final ValueAnimator LJ;
    public static int LJFF;
    public static int LJI;
    public static int LJII;

    static {
        ValueAnimator duration = ValueAnimator.ofInt(0, 1).setDuration(160L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        LJ = duration;
    }

    public static boolean LIZ(Window window) {
        boolean zIsFinishing;
        if (window == null) {
            return false;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWindowToken() == null) {
            return false;
        }
        Context context = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (context instanceof ContextThemeWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (!(baseContext instanceof Activity)) {
                return true;
            }
            zIsFinishing = ((Activity) baseContext).isFinishing();
        } else {
            if (!(context instanceof Activity)) {
                return true;
            }
            zIsFinishing = ((Activity) context).isFinishing();
        }
        return !zIsFinishing;
    }
}
