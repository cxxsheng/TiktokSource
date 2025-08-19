package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0knG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1337230knG extends AbstractC1338620kpV {
    public final int C3;
    public final FeedParam P2;
    public ViewGroup T2;
    public DuxButton V2;
    public DuxButton o3;

    public abstract void A();

    public abstract void B();

    public abstract void C();

    public abstract void D();

    @Override // X.AbstractC1338620kpV, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.AbstractC1338620kpV
    public final void u(View view) {
    }

    public AbstractC1337230knG(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.P2 = feedParam;
        this.C3 = R.layout.__res_0x7f0d43c7;
    }

    @Override // X.AbstractC1338620kpV
    public final View z(RelativeLayout relativeLayout) throws Throwable {
        DuxButton duxButton;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), this.C3, relativeLayout, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.T2 = viewGroup;
        DuxButton duxButton2 = null;
        if (viewGroup != null) {
            duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lm__res_0x7f0a4ee3);
        } else {
            duxButton = null;
        }
        this.V2 = duxButton;
        ViewGroup viewGroup2 = this.T2;
        if (viewGroup2 != null) {
            duxButton2 = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.r56);
        }
        this.o3 = duxButton2;
        C();
        D();
        DuxButton duxButton3 = this.V2;
        if (duxButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton3, new ACListenerS16S0200000_2(duxButton3, this, 850));
        }
        DuxButton duxButton4 = this.o3;
        if (duxButton4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton4, new ACListenerS16S0200000_2(duxButton4, this, 851));
        }
        this.mAdapter.u = true;
        C564520LyJ.LIZ(this.V2);
        C564520LyJ.LIZ(this.o3);
        return this.T2;
    }
}
