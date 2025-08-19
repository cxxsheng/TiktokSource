package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0MR5, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MR5 {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZIZ() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        float f = platformAbility.getFont().getFontMode().LIZ;
        if (f > platformAbility.getFont().LIZLLL()) {
            return platformAbility.getFont().LJ();
        }
        if (f > platformAbility.getFont().LJIILLIIL()) {
            return platformAbility.getFont().LIZLLL();
        }
        return platformAbility.getFont().LJIILLIIL();
    }

    public static void LIZ(TextView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        float fLIZIZ = LIZIZ();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (fLIZIZ == platformAbility.getFont().LJ()) {
            view.setTextSize(0, view.getTextSize() * platformAbility.getFont().LJ());
        } else {
            if (fLIZIZ != platformAbility.getFont().LIZLLL()) {
                return;
            }
            view.setTextSize(0, view.getTextSize() * platformAbility.getFont().LIZLLL());
        }
    }

    public static void LIZJ(View view, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (num != null) {
            int iIntValue = num.intValue();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        }
    }
}
