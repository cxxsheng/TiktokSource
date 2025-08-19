package X;

import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.presenter.TeenagerModePresenter;

/* renamed from: X.0kEE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1315510kEE extends AbstractC1314610kCm implements InterfaceC1313670kBG {
    public boolean d;
    public View e;
    public TeenagerModePresenter f;
    public DmtStatusView g;

    @Override // X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/timelock/ui/fragment/AbsTimeLockSettingFragment";
    }

    @Override // X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbsTimeLockSettingFragment";
    }

    public final int BV() {
        return ((C1315370kE0) ViewModelProviders.of(getActivity()).get(C1315370kE0.class)).a.getValue().LIZ;
    }

    public final boolean CV() {
        return ((C1315370kE0) ViewModelProviders.of(getActivity()).get(C1315370kE0.class)).a.getValue().LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.f != null && isViewValid()) {
            this.f.LIZJ = null;
        }
    }

    @Override // X.InterfaceC1313670kBG
    public void onFailed() {
        DmtStatusView dmtStatusView;
        if (isViewValid() && (dmtStatusView = this.g) != null) {
            dmtStatusView.reset();
        }
        this.c.setText((CharSequence) null);
    }

    @Override // X.InterfaceC1313670kBG
    public void onSuccess() {
        DmtStatusView dmtStatusView;
        if (isViewValid() && (dmtStatusView = this.g) != null) {
            dmtStatusView.reset();
        }
        this.c.setText((CharSequence) null);
    }

    @Override // X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
        if (CV()) {
            this.e.setVisibility(8);
        } else {
            this.e.setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, new ACListenerS40S0100000_2(this, 1809));
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.d = arguments.getBoolean("from_change_pwd", false);
        }
        C837180Wm1.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zub));
        TeenagerModePresenter teenagerModePresenter = new TeenagerModePresenter();
        this.f = teenagerModePresenter;
        teenagerModePresenter.LIZJ = this;
    }
}
