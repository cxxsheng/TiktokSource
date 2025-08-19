package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.xigua.NewFollowXiGuaVideoHolder;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xpi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C864950Xpi extends NewFollowXiGuaVideoHolder implements InterfaceC887490Yky, InterfaceC887450Yku {
    public final Lazy j7;

    public int K6() {
        return R.layout.__res_0x7f0d117d;
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void R3(long j) {
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void V3() {
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance g() {
        return null;
    }

    @Override // X.InterfaceC887450Yku
    public final InterfaceC887030YkE LJJJJZI() {
        return LJLJI();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void D2() {
        ViewGroup viewGroup = this.f2482O;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.xigua.NewFollowXiGuaVideoHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void L2() {
        super.L2();
        K2();
        v2();
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance LJLJI() {
        return (IFeedbackEntrance) this.j7.getValue();
    }

    @Override // X.InterfaceC887490Yky
    public final void LLLLZIL() {
        C869900Xxh.LIZ(this.P);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void x2() {
        q6(4);
        if (LargeFontModeService.LIZ().isElderModeEnable()) {
            this.u.setLineSpacing(10.0f, 1.0f);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.xigua.NewFollowXiGuaVideoHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void i3(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        C1167820gO1 c1167820gO1 = new C1167820gO1(root.getContext());
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_k_res_0x7f0aa506);
        viewStub.setLayoutInflater(c1167820gO1);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d30fd);
        o2(4.0f, 0.0f, viewStub.inflate());
        ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_5_res_0x7f0aa4f3);
        viewStub2.setLayoutInflater(c1167820gO1);
        viewStub2.setLayoutResource(R.layout.__res_0x7f0d118c);
        o2(12.0f, 0.0f, viewStub2.inflate());
        ViewStub viewStub3 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_e_res_0x7f0aa500);
        viewStub3.setLayoutInflater(c1167820gO1);
        viewStub3.setLayoutResource(K6());
        o2(12.0f, 0.0f, viewStub3.inflate());
        ViewStub viewStub4 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_d_res_0x7f0aa4ff);
        viewStub4.setLayoutInflater(c1167820gO1);
        viewStub4.setLayoutResource(R.layout.__res_0x7f0d117e);
        this.Z = viewStub4.inflate();
        ViewStub viewStub5 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_z_res_0x7f0aa4ec);
        viewStub5.setLayoutInflater(c1167820gO1);
        viewStub5.setLayoutResource(R.layout.__res_0x7f0d1180);
        p2(viewStub5.inflate(), 4.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C864950Xpi(FollowFeedLayout itemView, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel) {
        super(itemView, interfaceC872300Y3t, a0Var, c1074360dxH, searchRecomWordModel);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.j7 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 505));
    }
}
