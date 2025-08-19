package X;

import Y.ACListenerS41S0100000_3;
import Y.AObjectS118S0300000_4;
import Y.AObjectS83S0200000_28;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kL3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319740kL3 extends AbstractC1319510kKg {
    public C1319820kLB a;
    public boolean b;
    public C1655106Ti c;

    @Override // X.AbstractC1319510kKg
    public final void U(C1319820kLB hotSpotDetailPageContext) {
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(hotSpotDetailPageContext, "hotSpotDetailPageContext");
        this.a = hotSpotDetailPageContext;
        FragmentActivity fragmentActivity = hotSpotDetailPageContext.b;
        if (fragmentActivity != null) {
            this.c = (C1655106Ti) ViewModelProviders.of(fragmentActivity).get(C1655106Ti.class);
        }
        C1319820kLB c1319820kLB = this.a;
        C1319820kLB c1319820kLB2 = null;
        if (c1319820kLB == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageContext");
            c1319820kLB = null;
        }
        FragmentActivity fragmentActivity2 = c1319820kLB.b;
        if (fragmentActivity2 != null) {
            C1319820kLB c1319820kLB3 = this.a;
            if (c1319820kLB3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageContext");
                c1319820kLB3 = null;
            }
            C1319720kL1 c1319720kL1 = c1319820kLB3.i;
            View view = getQuery().find(R.id.yu__res_0x7f0aa220).view();
            View view2 = getQuery().find(R.id.back_btn).view();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, 344));
            C1655106Ti c1655106Ti = this.c;
            if (c1655106Ti != null && (mutableLiveData = c1655106Ti.b) != null) {
                mutableLiveData.observe(fragmentActivity2, new AObjectS118S0300000_4(c1319720kL1, view2, view, 2));
            }
        }
        C1319820kLB c1319820kLB4 = this.a;
        if (c1319820kLB4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageContext");
        } else {
            c1319820kLB2 = c1319820kLB4;
        }
        c1319820kLB2.i.a.observe(hotSpotDetailPageContext.a, new AObjectS83S0200000_28(hotSpotDetailPageContext, this, 21));
    }
}
