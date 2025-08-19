package X;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.soloktv.floatwindow.SaveProgressFloatWindowManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656260Pht {
    public static final FrameLayout.LayoutParams LIZ;

    static {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C1621630sBy.LIZJ(54.0f), C1621630sBy.LIZJ(72.0f));
        layoutParams.setMargins(C1621630sBy.LIZJ(16.0f), C1621630sBy.LJJII() + C1621630sBy.LIZJ(60.0f), C1621630sBy.LIZJ(16.0f), C1621630sBy.LIZJ(12.0f));
        LIZ = layoutParams;
    }

    public static void LIZ(Activity activity) {
        C660730Pp6 c660730Pp6;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C660290PoO c660290PoO = SaveProgressFloatWindowManager.LJIIJ;
        if (!C656200Phn.LIZ().LIZJ || (c660730Pp6 = C656200Phn.LIZ().LIZIZ) == null) {
            return;
        }
        if (c660730Pp6.getParent() != null) {
            ViewParent parent = c660730Pp6.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, c660730Pp6);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c660730Pp6, LIZ);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
            viewGroup.addView(c660730Pp6);
        }
    }
}
