package X;

import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.experiment.LeftHandEnlargeAb;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VcE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C805630VcE implements InterfaceC807680VfX {
    public static final C805630VcE LIZ = new C805630VcE();

    @Override // X.InterfaceC807680VfX
    public final void LIZ(View root) {
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.v_3);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width += ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(LeftHandEnlargeAb.LIZJ()))).intValue();
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LinearLayout) && (linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                linearLayout.setGravity(8388613);
            }
        }
    }
}
