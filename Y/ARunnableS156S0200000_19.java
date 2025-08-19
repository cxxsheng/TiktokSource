package Y;

import X.C0VPW;
import X.C1231970i3U;
import X.C801550VPq;
import X.C802250VSi;
import X.C803820VYj;
import X.C923160a1P;
import X.C937470aOU;
import X.InterfaceC801320VOt;
import android.text.TextUtils;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.accountmanager.AccountManagerActivity;
import com.ss.android.ugc.aweme.account.business.logout.LogoutManager;
import com.ss.android.ugc.aweme.account.business.popview.SubAccountBackupDialogSettings;
import com.ss.android.ugc.aweme.account.business.popview.SubAccountConfigData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedRightModule;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.flame.api.IFlameService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity;
import com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleHelper;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public class ARunnableS156S0200000_19 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$2(ARunnableS156S0200000_19 aRunnableS156S0200000_19) {
        ((LogoutManager) aRunnableS156S0200000_19.l0).lambda$checkHotsoonOnlyBindQQ$4((Function1) aRunnableS156S0200000_19.l1);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS156S0200000_19 aRunnableS156S0200000_19) {
        ((AccountManagerActivity) aRunnableS156S0200000_19.l0).e.setRightText(((C802250VSi) aRunnableS156S0200000_19.l1).LIZIZ);
    }

    public static final void run$1(ARunnableS156S0200000_19 aRunnableS156S0200000_19) {
        C801550VPq.LIZ((C0VPW) aRunnableS156S0200000_19.l0, (InterfaceC801320VOt) aRunnableS156S0200000_19.l1);
    }

    public static final void run$7(ARunnableS156S0200000_19 aRunnableS156S0200000_19) {
        ((C937470aOU) aRunnableS156S0200000_19.l0).LIZJ((C923160a1P) aRunnableS156S0200000_19.l1);
    }

    public static final void run$3(ARunnableS156S0200000_19 aRunnableS156S0200000_19) {
        C1231970i3U c1231970i3U = (C1231970i3U) aRunnableS156S0200000_19.l0;
        List<Aweme> list = (List) aRunnableS156S0200000_19.l1;
        c1231970i3U.getClass();
        LiveStateManagerV2 liveStateManagerV2LLLIILIL = LiveOuterService.LLLLLLIL().LLLIILIL();
        liveStateManagerV2LLLIILIL.LJIILIIL(c1231970i3U.getEventType(), c1231970i3U.LLLIIL(liveStateManagerV2LLLIILIL, list));
    }

    public static final void run$6(ARunnableS156S0200000_19 aRunnableS156S0200000_19) {
        HpSpecactDecoupleHelper.AnonymousClass1 anonymousClass1 = (HpSpecactDecoupleHelper.AnonymousClass1) aRunnableS156S0200000_19.l0;
        AbsFragment absFragment = (AbsFragment) aRunnableS156S0200000_19.l1;
        HpSpecactDecoupleHelper.this.getClass();
        HpSpecactDecoupleHelper.LIZ(absFragment);
    }

    public static final void run$4(ARunnableS156S0200000_19 aRunnableS156S0200000_19) {
        FeedRightModule feedRightModule = (FeedRightModule) aRunnableS156S0200000_19.l0;
        List list = (List) aRunnableS156S0200000_19.l1;
        feedRightModule.getClass();
        list.add(((IFlameService) ServiceManager.get().getService(IFlameService.class)).getFeedSendFlameModule(R.id.i91, feedRightModule.c));
    }

    public static final void run$5(ARunnableS156S0200000_19 aRunnableS156S0200000_19) {
        CommonItemView commonItemView;
        SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = (SettingAccountAndSafetyActivity) aRunnableS156S0200000_19.l0;
        C803820VYj c803820VYj = (C803820VYj) aRunnableS156S0200000_19.l1;
        if (settingAccountAndSafetyActivity.isViewValid()) {
            if (!TextUtils.isEmpty(c803820VYj.LIZ)) {
                String str = c803820VYj.LIZ;
                if (c803820VYj.LIZJ) {
                    settingAccountAndSafetyActivity.y = true;
                    commonItemView = settingAccountAndSafetyActivity.g;
                    settingAccountAndSafetyActivity.F = str;
                } else {
                    settingAccountAndSafetyActivity.w = true;
                    commonItemView = settingAccountAndSafetyActivity.f;
                    settingAccountAndSafetyActivity.x = str;
                }
                if (commonItemView != null) {
                    commonItemView.setRightText(str);
                    return;
                }
                return;
            }
            if (!c803820VYj.LIZJ || settingAccountAndSafetyActivity.g == null) {
                return;
            }
            settingAccountAndSafetyActivity.y = false;
            if (AccountProxyService.userService().isAccountAssistRegister(AccountProxyService.userService().getCurUserId())) {
                AccountProxyService.get().accountExperimentService().getClass();
                SubAccountConfigData subAccountConfigDataLIZ = SubAccountBackupDialogSettings.LIZ();
                if (subAccountConfigDataLIZ != null && subAccountConfigDataLIZ.getUnbindSafePhoneEnable()) {
                    settingAccountAndSafetyActivity.v4(settingAccountAndSafetyActivity.g, 8);
                    return;
                } else {
                    settingAccountAndSafetyActivity.g.setRightText(settingAccountAndSafetyActivity.getString(R.string.__res_0x7f1162fc));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(settingAccountAndSafetyActivity.g, R.id._3mf_res_0x7f0ac052)).setCompoundDrawables(null, null, null, null);
                    return;
                }
            }
            settingAccountAndSafetyActivity.g.setRightText(settingAccountAndSafetyActivity.getString(R.string.__res_0x7f1162fc));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(settingAccountAndSafetyActivity.g, R.id._3mf_res_0x7f0ac052)).setCompoundDrawables(null, null, null, null);
        }
    }

    public ARunnableS156S0200000_19(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
