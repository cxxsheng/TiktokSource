package X;

import Y.ACListenerS57S0100000_20;
import Y.AConsumerS107S0100000_20;
import Y.AOSubscribeS769S0100000_20;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.wallet.SideBarWalletViewModel;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WPy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C827110WPy extends BaseSideBarCellComponent {
    public InterfaceC828980WXd<C829490WZc> p;
    public SideBarWalletViewModel q;
    public C829490WZc r;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIJZLJL() {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJIIJIL() {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void onDestroy() {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        this.q = (SideBarWalletViewModel) ViewModelProviders.of(this.a.LIZ).get(SideBarWalletViewModel.class);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS769S0100000_20(this, 16)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20(this, 74));
        Intrinsics.checkNotNull(disposableSubscribe);
        LJJJJJ(disposableSubscribe);
        InterfaceC828980WXd<C829490WZc> interfaceC828980WXd = this.p;
        if (interfaceC828980WXd != null) {
            interfaceC828980WXd.setClickListener(new ACListenerS57S0100000_20(this, 172));
        }
    }

    public final void LJJJJL() {
        String strCurrentShowTab;
        InterfaceC828980WXd<C829490WZc> interfaceC828980WXd = this.p;
        if (interfaceC828980WXd != null) {
            Uri.Builder builderAppendQueryParameter = Uri.parse("aweme://wallet_index").buildUpon().appendQueryParameter("wallet_enter_from", "homepage_navigation_panel");
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
                strCurrentShowTab = "";
            }
            String string = builderAppendQueryParameter.appendQueryParameter("show_page", strCurrentShowTab).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            interfaceC828980WXd.LJJLIIIJJIZ(null, string);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        SideBarWalletViewModel sideBarWalletViewModel = this.q;
        if (sideBarWalletViewModel != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", sideBarWalletViewModel.getEnterFrom());
            eventMapBuilderNewBuilder.appendParam("sub_title", "");
            eventMapBuilderNewBuilder.appendParam("params_for_special", "tppp");
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            eventMapBuilderNewBuilder.appendParam("aid", appContextManager.getAppId());
            eventMapBuilderNewBuilder.appendParam(Constants.EXTRA_KEY_APP_VERSION, appContextManager.getVersionCode());
            eventMapBuilderNewBuilder.appendParam("app_platform", "native");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.wallet.SideBarWalletViewModel", "com.ss.android.ugc.aweme.sidebar.component.wallet.SideBarWalletViewModel", "reportWalletShow", "()V", "0");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C827110WPy(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Object obj = this.p;
        if (obj != null) {
            if (!(obj instanceof View)) {
                return null;
            }
            return (View) obj;
        }
        String string = bundle.getString("module_ui_type", "");
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        Intrinsics.checkNotNull(string);
        InterfaceC828980WXd<C829490WZc> interfaceC828980WXdCreateTemplateCellView = homeSideBarServiceProxy.createTemplateCellView(string, this.a);
        this.p = interfaceC828980WXdCreateTemplateCellView;
        if (!(interfaceC828980WXdCreateTemplateCellView instanceof View)) {
            return null;
        }
        return (View) interfaceC828980WXdCreateTemplateCellView;
    }
}
