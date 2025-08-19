package X;

import Y.ACListenerS65S0100000_28;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.widget.TimeLockDesc;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;

/* renamed from: X.0kE8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1315450kE8 extends AbstractC1315420kE5 {
    public static final /* synthetic */ int l = 0;
    public TimeLockDesc g;
    public TimeLockDesc h;
    public TimeLockDesc j;
    public int k;

    @Override // X.AbstractC1315420kE5
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d0a6b;
    }

    @Override // X.AbstractC1315420kE5, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/timelock/ui/fragment/TimeLockOptionsFragmentV2";
    }

    @Override // X.AbstractC1315420kE5, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TimeLockOptionsFragmentV2";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (wV() && TiktokSkinHelper.isNightMode()) {
            FragmentActivity activity = getActivity();
            View view = getView();
            if (view != null && activity != null) {
                ImmersionBar immersionBarWith = ImmersionBar.with(this);
                immersionBarWith.statusBarDarkFont(true);
                immersionBarWith.init();
                C837210Wm4.LIZIZ(view, activity.findViewById(R.id.root), this.c);
                C837210Wm4.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rhh), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id._0jp_res_0x7f0aaced), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id._0jp_res_0x7f0aaced), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.j, R.id._0jp_res_0x7f0aaced), this.c);
                C837210Wm4.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rhd), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.yyl), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id.yyl), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.j, R.id.yyl));
            }
        }
    }

    @Override // X.AbstractC1315420kE5, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        boolean zLJII;
        super.onViewCreated(view, bundle);
        this.g = (TimeLockDesc) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0jl_res_0x7f0aace9);
        this.h = (TimeLockDesc) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0jm_res_0x7f0aacea);
        this.j = (TimeLockDesc) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0jk_res_0x7f0aace8);
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
            zLJII = TeenageModeManagerNew.LJII();
        } else {
            TeenageModeManager.LIZ.getClass();
            zLJII = TeenageModeManager.LJII();
        }
        if (!wV() && !zLJII) {
            return;
        }
        if (wV()) {
            C837200Wm3 value = ((C837190Wm2) ViewModelProviders.of(getActivity()).get(C837190Wm2.class)).a.getValue();
            if (value != null) {
                this.k = value.LIZ;
            }
        } else if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew2 = TeenageModeManagerNew.LIZ;
            this.k = TeenageModeManagerNew.LJFF();
        } else {
            TeenageModeManager.LIZ.getClass();
            this.k = TeenageModeManager.LJFF();
        }
        this.g.setText(getString(R.string.__res_0x7f118b5d, Integer.valueOf(this.k)));
        this.h.setText(getString(R.string.__res_0x7f112efd));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS65S0100000_28(this, 25));
        if (wV()) {
            this.c.setText(getString(R.string.__res_0x7f1135fc));
            this.g.setText(getString(R.string.__res_0x7f11662a, Integer.valueOf(this.k)));
            this.h.setText(getString(R.string.__res_0x7f112efd));
            this.j.setVisibility(0);
            this.j.setText(getString(R.string.__res_0x7f112eff));
            this.d.setText(getString(R.string.__res_0x7f112ef5));
        }
    }
}
