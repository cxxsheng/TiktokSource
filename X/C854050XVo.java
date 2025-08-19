package X;

import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.sidebar.SideBarConst$ModuleUiType;
import com.ss.android.ugc.aweme.slide.api.WalletSubData;
import com.ss.android.ugc.aweme.slide.viewmodel.WalletSubViewModel;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XVo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854050XVo extends C852090XOa {
    public WalletSubViewModel q;
    public WalletSubData r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public String f2442t;

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        MutableLiveData<WalletSubData> mutableLiveData;
        super.LJJIL();
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            this.q = (WalletSubViewModel) ViewModelProviders.of(activity).get(WalletSubViewModel.class);
        }
        WalletSubViewModel walletSubViewModel = this.q;
        if (walletSubViewModel != null && (mutableLiveData = walletSubViewModel.c) != null) {
            mutableLiveData.observe(this, new C865403Jp(new ALambdaS904S0100000_20(this, 312)));
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("position", "navigation");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileWalletComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileWalletComponent", "onSideBarOpen", "()V", "0");
        if (ABManager.getInstance().getBooleanValue(true, "aweme_wallet_dot_display", 31744, false) && !C854070XVq.LIZ) {
            LJJJLZIJ(true);
        }
        if (!Intrinsics.areEqual(LJJIFFI(), SideBarConst$ModuleUiType.PROFILE_VERTICAL_LIST.getValue())) {
            WalletSubViewModel walletSubViewModel = this.q;
            if (walletSubViewModel != null) {
                WalletSubViewModel.Zk1(walletSubViewModel);
                return;
            }
            return;
        }
        WalletSubViewModel walletSubViewModel2 = this.q;
        if (walletSubViewModel2 == null) {
            return;
        }
        WalletSubViewModel.Yk1(walletSubViewModel2);
    }

    public final void LJJLI() {
        String enterFrom;
        String subTitle;
        String subTitleType;
        String strCurrentShowTab;
        String subTitleExtra;
        String strLJJJJZ;
        MutableLiveData<WalletSubData> mutableLiveData;
        WalletSubData value;
        MutableLiveData<WalletSubData> mutableLiveData2;
        WalletSubData value2;
        if (this.f2442t.length() > 0 && Intrinsics.areEqual(LJJJJZ(), this.f2442t)) {
            this.s = System.currentTimeMillis();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        WalletSubViewModel walletSubViewModel = this.q;
        if (walletSubViewModel == null) {
            enterFrom = "navigation_panel";
        } else {
            enterFrom = walletSubViewModel.getEnterFrom();
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        WalletSubViewModel walletSubViewModel2 = this.q;
        String subTitleExtra2 = null;
        if (walletSubViewModel2 != null && (mutableLiveData2 = walletSubViewModel2.c) != null && (value2 = mutableLiveData2.getValue()) != null) {
            subTitle = value2.getSubTitle();
        } else {
            subTitle = null;
        }
        eventMapBuilderNewBuilder.appendParam("sub_title", subTitle);
        WalletSubViewModel walletSubViewModel3 = this.q;
        if (walletSubViewModel3 != null && (mutableLiveData = walletSubViewModel3.c) != null && (value = mutableLiveData.getValue()) != null) {
            subTitleType = value.getSubTitleType();
        } else {
            subTitleType = null;
        }
        eventMapBuilderNewBuilder.appendParam("sub_title_type", subTitleType);
        eventMapBuilderNewBuilder.appendParam("params_for_special", "tppp");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        eventMapBuilderNewBuilder.appendParam("aid", appContextManager.getAppId());
        eventMapBuilderNewBuilder.appendParam(Constants.EXTRA_KEY_APP_VERSION, appContextManager.getVersionCode());
        eventMapBuilderNewBuilder.appendParam("app_platform", "native");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileWalletComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileWalletComponent", "clickWalletForDouYin", "()V", "0");
        SecApiImpl.LIZ().reportData("withdraw_money");
        Uri.Builder builderAppendQueryParameter = Uri.parse("aweme://wallet_index").buildUpon().appendQueryParameter("wallet_enter_from", "navigation_panel");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("show_page", strCurrentShowTab);
        WalletSubData walletSubData = this.r;
        if (walletSubData != null && (subTitleExtra = walletSubData.getSubTitleExtra()) != null && subTitleExtra.length() != 0 && (strLJJJJZ = LJJJJZ()) != null && strLJJJJZ.length() != 0) {
            WalletSubData walletSubData2 = this.r;
            if (walletSubData2 != null) {
                subTitleExtra2 = walletSubData2.getSubTitleExtra();
            }
            builderAppendQueryParameter2.appendQueryParameter("sub_title_extra", subTitleExtra2);
        }
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJI(this.a.LIZ.getActivity(), builderAppendQueryParameter2.toString());
        MobClick mobClick = new MobClick();
        mobClick.setEventName("wallet");
        mobClick.setLabelName("setting");
        MobClickHelper.onEvent(mobClick);
        C854070XVq.LIZ = true;
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            activity.overridePendingTransition(R.anim.__res_0x7f0102ad, R.anim.__res_0x7f0102ae);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C854050XVo(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.f2442t = "";
    }

    public final void LJJLIIIIJ(String str) {
        if (str.length() == 0) {
            LJJJZ(null);
        } else {
            LJJJZ(str);
        }
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        C854080XVr.LIZ().getIntegration_control().LIZ.getClass();
        C854080XVr.LIZ().getIntegration_control().LIZ.getClass();
        LJJLI();
    }
}
