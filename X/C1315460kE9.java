package X;

import Y.ACListenerS65S0100000_28;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.fragment.TeenagerLockOptionsFragmentV2_ViewBinding;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.widget.TimeLockDesc;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;

/* renamed from: X.0kE9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1315460kE9 extends AbstractC1315420kE5 {
    public static final /* synthetic */ int n = 0;
    public TimeLockDesc g;
    public TimeLockDesc h;
    public TimeLockDesc j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public Button f3158m;

    @Override // X.AbstractC1315420kE5
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d0a68;
    }

    @Override // X.AbstractC1315420kE5, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/teenmode/ui/fragment/TeenagerLockOptionsFragmentV2";
    }

    @Override // X.AbstractC1315420kE5, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenagerLockOptionsFragmentV2";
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
                C837210Wm4.LIZIZ(view, activity.findViewById(R.id.root));
                C837210Wm4.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rhh), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id._0jp_res_0x7f0aaced), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id._0jp_res_0x7f0aaced), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.j, R.id._0jp_res_0x7f0aaced));
                C837210Wm4.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rhd), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.yyl), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id.yyl), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.j, R.id.yyl));
            }
        }
    }

    @Override // X.AbstractC1315420kE5, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        this.mUnBinder = new TeenagerLockOptionsFragmentV2_ViewBinding(this, view);
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z8s);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        if (C818910Vxe.LIZ.LJI().getCache().booleanValue()) {
            this.g.setText(getString(R.string.__res_0x7f116286));
            this.g.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f081668));
            this.h.setText(getString(R.string.__res_0x7f11628d));
            this.h.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f081666));
            ViewUtils.LJIILL(false, this.l);
            ViewUtils.LJIILL(true, this.f3158m);
        } else {
            C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
            if (C819790Vz4.LIZIZ() == IParentalPlatformService.Role.PARENT && AccountProxyService.userService().isLogin()) {
                this.g.setText(getString(R.string.__res_0x7f11628e));
                ViewUtils.LJIILL(true, this.l);
                ViewUtils.LJIILL(false, this.f3158m);
            } else {
                this.g.setText(getString(R.string.__res_0x7f11628d));
                ViewUtils.LJIILL(true, this.l);
                ViewUtils.LJIILL(false, this.f3158m);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS65S0100000_28(this, 0));
        if (wV()) {
            this.c.setVisibility(8);
            this.d.setBackgroundResource(R.drawable.__res_0x7f080181);
            this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060095));
            this.d.setText(getString(R.string.__res_0x7f11625a));
            this.j.setVisibility(0);
            this.j.setText(getString(R.string.__res_0x7f11626b));
            this.j.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f081669));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f3158m, new ACListenerS65S0100000_28(this, 1));
    }
}
