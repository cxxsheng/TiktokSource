package X;

import Y.AObjectS201S0200000_38;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaCardEntriesRichExt;
import com.ss.android.ugc.aweme.profile.panda.PandaCardEntriesServiceV3;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;

/* renamed from: X.10Uw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19297510Uw extends C10TV {
    public LinearLayout d;

    @Override // X.C10TV
    public final void LJJIIZI() {
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaHeaderContainer";
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity fragmentActivity) {
        if (viewGroup != null && (viewGroup instanceof LinearLayout)) {
            LinearLayout linearLayout = (LinearLayout) viewGroup;
            this.d = linearLayout;
            LJJLIIIIJ(C19287210Qx.class, fragmentActivity, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.s05));
            LJJLIIIIJ(C19408010pf.class, fragmentActivity, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.s0s));
            LJJLIIIIJ(PandaCardEntriesServiceV3.class, fragmentActivity, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.s0t));
            if (LJJJLIIL()) {
                AwemePaasTargetUtilsKt.call(new AObjectS201S0200000_38(this, fragmentActivity, 1));
                LJJLIIIIJ(PandaCardEntriesRichExt.class, fragmentActivity, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.crg));
            } else {
                LJJLIIIIJ(C10ZO.class, fragmentActivity, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.s0w));
            }
            LJJLIIIIJ(C1354210lEe.class, fragmentActivity, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.s06));
            return this.d;
        }
        throw new IllegalArgumentException("rootView is Illegal");
    }
}
