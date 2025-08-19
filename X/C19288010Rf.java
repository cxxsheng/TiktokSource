package X;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IPrefetchService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.base.IHunterView;
import com.bytedance.ies.hunter.bullet.HunterBulletDelegate;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment;
import com.ss.android.ugc.aweme.profile.tab.lynx.HunterTabView;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.10Rf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19288010Rf extends BaseLynxTabFragment {
    public HunterTabView I;

    /* renamed from: J, reason: collision with root package name */
    public HunterDynamicData f3916J;
    public final C2322571Foy K = new IHunterAbility() { // from class: X.1Foy
        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final IAnnieXLifeCycle getAnnieXLifecycle() {
            return null;
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onDestroy() {
            IHunterAbility.DefaultImpls.onDestroy(this);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onJSRuntimeReady() {
            IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterAbility
        public final String getAbilityId() {
            return IHunterAbility.DefaultImpls.getAbilityId(this);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final IBulletLifeCycle getBulletLifecycle() {
            final C19288010Rf c19288010Rf = this.a;
            return new IBulletLifeCycle.Base() { // from class: X.0qPh
                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                    JSONObject cacheByScheme;
                    BulletContext bulletContext;
                    BulletContainerContext containerContext;
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                    IPrefetchService iPrefetchService = (IPrefetchService) ServiceCenter.Companion.instance().get(IPrefetchService.class);
                    if (iPrefetchService != null && (cacheByScheme = iPrefetchService.getCacheByScheme(uri)) != null) {
                        C19288010Rf c19288010Rf2 = c19288010Rf;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("prefetchInitData", cacheByScheme);
                        HunterTabView hunterTabView = c19288010Rf2.I;
                        if (hunterTabView != null && (bulletContext = hunterTabView.getBulletContext()) != null && (containerContext = bulletContext.getContainerContext()) != null) {
                            containerContext.setGlobalProps(linkedHashMap);
                        }
                    }
                    super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
                }
            };
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final IBulletPerfClient getBulletPerfClient() {
            return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterAbility
        public final List<View> getChildViews() {
            return IHunterAbility.DefaultImpls.getChildViews(this);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterBind(HunterContext hunterContext) {
            IHunterAbility.DefaultImpls.onHunterBind(this, hunterContext);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterBindEnd(HunterBindParams hunterBindParams) {
            IHunterAbility.DefaultImpls.onHunterBindEnd(this, hunterBindParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterBindStart(HunterBindParams hunterBindParams) {
            IHunterAbility.DefaultImpls.onHunterBindStart(this, hunterBindParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterCreateViewEnd(HunterCreateViewParams hunterCreateViewParams) {
            IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, hunterCreateViewParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams) {
            IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, hunterCreateViewParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterLoadEnd(HunterLoadParams hunterLoadParams) {
            IHunterAbility.DefaultImpls.onHunterLoadEnd(this, hunterLoadParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterLoadStart(HunterLoadParams hunterLoadParams) {
            IHunterAbility.DefaultImpls.onHunterLoadStart(this, hunterLoadParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterProcessEnd(HunterProcessParams hunterProcessParams) {
            IHunterAbility.DefaultImpls.onHunterProcessEnd(this, hunterProcessParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterProcessStart(HunterProcessParams hunterProcessParams) {
            IHunterAbility.DefaultImpls.onHunterProcessStart(this, hunterProcessParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
            IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterProcessUri(IHunterUri iHunterUri) {
            IHunterAbility.DefaultImpls.onHunterProcessUri(this, iHunterUri);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterAbility
        public final void processRawSchema(IHunterUri iHunterUri) {
            IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        @Deprecated(message = "废弃，不建议使用")
        public final void LLIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterAbility
        public final boolean matchRules(HunterContext hunterContext) {
            return IHunterAbility.DefaultImpls.matchRules(this, hunterContext);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
            if (contextProviderFactory != null) {
                this.a.IV(contextProviderFactory);
            }
            IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onLoadFail(Throwable th) {
            this.a.OV("hunter", false);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onLoadSuccess(String str) {
            IHunterAbility.DefaultImpls.onLoadSuccess(this, str);
            this.a.OV("hunter", true);
        }
    };

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2aae;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab/lynx/HunterLynxTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HunterLynxTabFragment";
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        return this.I;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final void release() {
        HunterTabView hunterTabView = this.I;
        if (hunterTabView != null) {
            hunterTabView.LJIJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final String getSessionId() {
        IHunterView hunterView;
        HunterBulletDelegate hunterBulletDelegate;
        BulletContainerView bulletContainerView;
        HunterTabView hunterTabView = this.I;
        if (hunterTabView != null) {
            hunterView = hunterTabView.getHunterView();
        } else {
            hunterView = null;
        }
        if (!(hunterView instanceof HunterBulletDelegate) || (hunterBulletDelegate = (HunterBulletDelegate) hunterView) == null || (bulletContainerView = hunterBulletDelegate.LIZIZ) == null) {
            return null;
        }
        return bulletContainerView.getSessionId();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final void RV() {
        HunterTabView hunterTabView = this.I;
        if (hunterTabView != null) {
            hunterTabView.unregisterListener(hunterTabView.w, hunterTabView.y);
            hunterTabView.unregisterListener(hunterTabView.x, hunterTabView.z);
        }
        EventCenter.unregisterJsEventSubscriber("profile_lynx_tab_btn_show", this.B);
        EventCenter.unregisterJsEventSubscriber("fe_feature_for_client_ai", this.C);
        EventCenter.unregisterJsEventSubscriber("profile_lynx_tab_scroll_to_top", this.D);
        EventCenter.unregisterJsEventSubscriber("profile_lynx_tab_count_update", this.E);
        EventCenter.unregisterJsEventSubscriber("profile_lynx_tab_show_quick_top", this.F);
        EventCenter.unregisterJsEventSubscriber("profile_lynx_tab_hide_quick_top", this.G);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final void load() {
        Uri uriNV = NV();
        if (uriNV == null) {
            return;
        }
        this.f3916J = new HunterDynamicData(null, null, null, null, null, null, null, null, 1023);
        HunterTabView hunterTabView = this.I;
        if (hunterTabView != null) {
            hunterTabView.LIZ(uriNV, this.f3916J, new HunterConfig(null, null, null, null, false, null, null, NitaOptAB.OPEN_ALL), this.K);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final void registerJsEvent() {
        HunterTabView hunterTabView = this.I;
        if (hunterTabView != null) {
            hunterTabView.registerListener(hunterTabView.w, hunterTabView.y);
            hunterTabView.registerListener(hunterTabView.x, hunterTabView.z);
        }
        EventCenter.registerJsEventSubscriber("profile_lynx_tab_btn_show", this.B);
        EventCenter.registerJsEventSubscriber("fe_feature_for_client_ai", this.C);
        EventCenter.registerJsEventSubscriber("profile_lynx_tab_scroll_to_top", this.D);
        EventCenter.registerJsEventSubscriber("profile_lynx_tab_count_update", this.E);
        EventCenter.registerJsEventSubscriber("profile_lynx_tab_show_quick_top", this.F);
        EventCenter.registerJsEventSubscriber("profile_lynx_tab_hide_quick_top", this.G);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        HunterTabView hunterTabView = (HunterTabView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.kwg);
        this.I = hunterTabView;
        this.f11848m = hunterTabView;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final void PV(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        HunterTabView hunterTabView = this.I;
        if (hunterTabView != null) {
            hunterTabView.LJIIZILJ(event, jSONObject);
        }
    }
}
