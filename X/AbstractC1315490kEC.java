package X;

import Y.ACListenerS65S0100000_28;
import Y.AObjectS507S0100000_28;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.api.ParentalPlatformApi;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.presenter.TeenagerModePresenter;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockFragmentFactory;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.HashMap;

/* renamed from: X.0kEC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1315490kEC extends AmeBaseFragment implements InterfaceC1313670kBG {
    public static final /* synthetic */ int g = 0;
    public Button c;
    public View d;
    public TeenagerModePresenter e;
    public DmtStatusView f;

    public abstract int getLayoutId();

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/timelock/ui/fragment/AbsAboutFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbsAboutFragmentV2";
    }

    @Override // X.InterfaceC1313670kBG
    public final void onFailed() {
        DmtStatusView dmtStatusView = this.f;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
    }

    public final MutableLiveData vV() {
        if (getActivity() == null) {
            return null;
        }
        return ((C1315370kE0) ViewModelProviders.of(getActivity()).get(C1315370kE0.class)).a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean wV() {
        if (vV() == null || ((C1315380kE1) vV().getValue()).LIZJ == null) {
            return false;
        }
        return true;
    }

    public final int uV() {
        C1315380kE1 value;
        ViewModelProvider viewModelProviderLIZIZ = C951690alQ.LIZIZ(getActivity(), null, true);
        if (viewModelProviderLIZIZ == null || (value = ((C1315370kE0) viewModelProviderLIZIZ.get(C1315370kE0.class)).a.getValue()) == null) {
            return 0;
        }
        return value.LIZ;
    }

    @Override // X.InterfaceC1313670kBG
    public final void onSuccess() {
        DmtStatusView dmtStatusView = this.f;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        String name = getClass().getName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsAboutFragmentV2 onSuccess className=");
        sb.append(name);
        C020P.LIZ(StringBuilderCache.release(sb));
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
            FragmentActivity activity = getActivity();
            C858660XfZ c858660XfZ = new C858660XfZ(TokenEnum.PAGE_COMPLIANCE_PROTECTION_DESC_UPDATE_STATE_SUCCESS);
            c858660XfZ.LIZ("event_from", TeenageModeManagerNew.LJIIIZ);
            c858660XfZ.LIZ(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, name);
            TeenageModeManagerNew.LJIIJJI(activity, c858660XfZ.LIZJ(), uV(), false);
            return;
        }
        TeenageModeManager teenageModeManager = TeenageModeManager.LIZ;
        FragmentActivity activity2 = getActivity();
        C858660XfZ c858660XfZ2 = new C858660XfZ(TokenEnum.PAGE_COMPLIANCE_PROTECTION_DESC_UPDATE_STATE_SUCCESS);
        teenageModeManager.getClass();
        c858660XfZ2.LIZ("event_from", TeenageModeManager.LJIIJJI);
        c858660XfZ2.LIZ(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, name);
        teenageModeManager.LJIIJJI(activity2, c858660XfZ2.LIZJ(), uV(), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onClickOpen() {
        boolean zLJII;
        int iLJ;
        String strValueOf;
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
            zLJII = TeenageModeManagerNew.LJII();
        } else {
            TeenageModeManager.LIZ.getClass();
            zLJII = TeenageModeManager.LJII();
        }
        if (wV()) {
            HashMap map = new HashMap();
            if (uV() == 0) {
                C837200Wm3 value = ((C837190Wm2) ViewModelProviders.of(getActivity()).get(C837190Wm2.class)).a.getValue();
                if (value != null) {
                    strValueOf = String.valueOf(value.LIZ);
                } else {
                    strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                map.put("screen_time_management", strValueOf);
            } else {
                map.put("teen_mode", ProfileManager.VERSION);
            }
            if (vV() != null && vV().getValue() != 0 && ((C1315380kE1) vV().getValue()).LIZJ != null) {
                C1315390kE2 c1315390kE2 = ((C1315380kE1) vV().getValue()).LIZJ;
                ListenableFuture<BaseResponse> listenableFutureLIZLLL = ParentalPlatformApi.LIZLLL(c1315390kE2.LIZ, c1315390kE2.LIZIZ, map);
                if (listenableFutureLIZLLL != null) {
                    Futures.LIZ(listenableFutureLIZLLL, new C1315620kEP(this));
                    return;
                }
                return;
            }
            return;
        }
        if (!zLJII) {
            ComplianceManager complianceManager = ComplianceManager.LIZ;
            if (!ComplianceManager.LJIIIZ()) {
                Fragment fragmentLIZLLL = TimeLockFragmentFactory.LIZLLL(false);
                if (!(getActivity() instanceof AbstractActivityC819310VyI)) {
                    return;
                }
                ((AbstractActivityC819310VyI) getActivity()).X3(fragmentLIZLLL, false);
                return;
            }
        }
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew2 = TeenageModeManagerNew.LIZ;
            iLJ = TeenageModeManagerNew.LJ(requireActivity());
        } else {
            TeenageModeManager teenageModeManager = TeenageModeManager.LIZ;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            teenageModeManager.getClass();
            iLJ = TeenageModeManager.LJ(fragmentActivityRequireActivity);
        }
        if (uV() != 0) {
            iLJ = 1;
        }
        this.e.LIZIZ(null, uV(), iLJ, new AObjectS507S0100000_28(this, 3));
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        super.onViewCreated(view, bundle);
        this.c = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ckf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0jd_res_0x7f0aace1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS65S0100000_28(this, 22));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS65S0100000_28(this, 23));
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        this.f = dmtStatusView;
        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getActivity()));
        C837180Wm1.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zub));
        TeenagerModePresenter teenagerModePresenter = new TeenagerModePresenter();
        this.e = teenagerModePresenter;
        teenagerModePresenter.LIZJ = this;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, getLayoutId(), viewGroup, false);
    }
}
