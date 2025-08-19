package X;

import Y.ACListenerS65S0100000_28;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* renamed from: X.0kpV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1338620kpV extends C0LMC {
    public View C2;
    public RelativeLayout G2;
    public boolean H2;

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    public abstract void u(View view);

    public void v(Aweme aweme, FeedParam feedParam) {
    }

    public boolean w() {
        return false;
    }

    public void x(View view) {
    }

    public void y(boolean z) {
    }

    public abstract View z(RelativeLayout relativeLayout);

    public AbstractC1338620kpV() {
    }

    @Override // X.C0LMC
    public final void g() {
        if (w()) {
            LLLZI(false);
        }
        if (this.param.hasExclusivePoiWidget() || getActivity() == null || getActivity().isFinishing() || getFragment() == null || this.G2 != null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getFragment().getView();
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        this.G2 = relativeLayout;
        viewGroup.addView(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
        View viewZ = z(this.G2);
        this.C2 = viewZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewZ, R.id.b01);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS65S0100000_28(this, 67));
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        this.G2.addView(this.C2, layoutParams);
        x(this.C2);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1978907iK
    public void onAdapterFinish() {
        int iDip2Px;
        super.onAdapterFinish();
        View view = this.C2;
        if (view != null) {
            Context context = view.getContext();
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.C2.getLayoutParams();
            int i = C14HE.LJIJ;
            if (i == 0) {
                iDip2Px = (int) UIUtils.dip2Px(context, 58.0f);
            } else {
                iDip2Px = i;
            }
            layoutParams.height = iDip2Px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.C2, layoutParams);
            if (i == 0) {
                this.H2 = true;
                View view2 = this.C2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ihu);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ij1);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                }
            }
        }
    }

    public AbstractC1338620kpV(FeedParam feedParam) {
        super(feedParam);
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        CleanModeExecutor.INSTANCE.observeNonHolderClean(getFragment(), getEventType(), new AObjectS165S0100000_28(this, 96));
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleMaskLayer(boolean z, boolean z2, boolean z3, int i) {
        super.handleMaskLayer(z, z2, z3, i);
        if (this.cleanModeType == 7 && z) {
            View view = this.C2;
            C2128408Fj.LIZ(view.getAlpha(), 0.0f, view);
        }
        if (this.cleanModeType == -1) {
            View view2 = this.C2;
            C2128408Fj.LIZ(view2.getAlpha(), 1.0f, view2);
        }
    }
}
