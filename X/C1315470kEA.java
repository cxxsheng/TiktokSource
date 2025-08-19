package X;

import Y.AObjectS165S0100000_28;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.widget.NewSettingItem;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.widget.TimeLockDesc;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.0kEA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1315470kEA extends AbstractC1315490kEC {
    public TimeLockDesc h;
    public TimeLockDesc j;
    public TimeLockDesc k;
    public NewSettingItem l;

    @Override // X.AbstractC1315490kEC
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d0a6a;
    }

    @Override // X.AbstractC1315490kEC, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/timelock/ui/fragment/TimeLockAboutFragmentV2";
    }

    @Override // X.AbstractC1315490kEC, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TimeLockAboutFragmentV2";
    }

    @Override // X.AbstractC1315490kEC
    public final void onClickOpen() {
        String str;
        if (TeenageEERefactorExp.LIZIZ()) {
            str = TeenageModeManagerNew.LJIIIZ;
        } else {
            TeenageModeManager.LIZ.getClass();
            str = TeenageModeManager.LJIIJJI;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("open_time_lock", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockAboutFragmentV2", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockAboutFragmentV2", "onClickOpen", "()V", "0");
        super.onClickOpen();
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
                C837210Wm4.LIZIZ(view, activity.findViewById(R.id.root), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.root_layout));
                C837210Wm4.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id._0jp_res_0x7f0aaced), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.j, R.id._0jp_res_0x7f0aaced), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id._0jp_res_0x7f0aaced), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.tv_left_text));
                C837210Wm4.LJFF(-1726605277, ArraysKt___ArraysKt.toList(new View[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0jd_res_0x7f0aace1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.tv_right_text)}));
                C837210Wm4.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0je_res_0x7f0aace2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id.yyl), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.j, R.id.yyl), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id.yyl));
                C837210Wm4.LIZLLL(-1726605277, ArraysKt___ArraysKt.toList(new View[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.iv_right_icon)}));
                C837210Wm4.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.divider));
            }
        }
    }

    @Override // X.AbstractC1315490kEC, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        String str;
        super.onViewCreated(view, bundle);
        this.h = (TimeLockDesc) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0jg_res_0x7f0aace4);
        this.j = (TimeLockDesc) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ji_res_0x7f0aace6);
        this.k = (TimeLockDesc) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0jj_res_0x7f0aace7);
        NewSettingItem newSettingItem = (NewSettingItem) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.me8);
        this.l = newSettingItem;
        newSettingItem.setOnSettingItemClickListener(new C1313730kBM(this));
        C837190Wm2 c837190Wm2 = (C837190Wm2) ViewModelProviders.of(getActivity()).get(C837190Wm2.class);
        c837190Wm2.a.observe(this, new AObjectS165S0100000_28(this, 37));
        if (c837190Wm2.a.getValue() == null) {
            c837190Wm2.a.setValue(new C837200Wm3(60));
        }
        if (wV()) {
            this.c.setText(getString(R.string.__res_0x7f11662c));
            this.h.setVisibility(0);
            this.h.setText(getString(R.string.__res_0x7f112efe));
            this.j.setText(getString(R.string.__res_0x7f118b60));
            this.k.setText(getString(R.string.__res_0x7f112eff));
        } else {
            this.j.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f08166a));
            this.k.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f08166b));
        }
        if (TeenageEERefactorExp.LIZIZ()) {
            str = TeenageModeManagerNew.LJIIIZ;
        } else {
            TeenageModeManager.LIZ.getClass();
            str = TeenageModeManager.LJIIJJI;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_time_lock", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockAboutFragmentV2", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockAboutFragmentV2", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
    }
}
