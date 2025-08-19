package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.model.LynxViewBuilderParamsKt;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.ITrackService;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.experiment.VSTabLargeFontSetting;
import com.ss.android.ugc.aweme.profile.experiment.VSTabLargeFontSettingConfig;
import com.ss.android.ugc.aweme.profile.tab.lynx.AnnieXTabView;
import com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.10Rg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19288110Rg extends BaseLynxTabFragment {
    public AnnieXTabView I;

    /* renamed from: J, reason: collision with root package name */
    public final C1008030cEI f3917J = new IAnnieXLifeCycle() { // from class: X.0cEI
        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
            IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
            IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
            IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
            IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
            IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
            IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onTemplateBundleReady(TemplateBundle templateBundle) {
            IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onTimingSetup(Map<String, Object> map) {
            IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final String shouldRedirectImageUrl(String str) {
            return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
            IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
            IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
            IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onTemplateReady(String str, boolean z) {
            IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
            IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
            IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
            IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
            this.a.OV("AnnieX", false);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
            IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
            this.a.OV("AnnieX", true);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onLoadFail(Uri uri, Throwable e) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
            IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
            this.a.OV("AnnieX", false);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onModuleMethodInvoked(String str, String str2, int i) {
            IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
            IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
            IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
        }
    };

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2a98;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab/lynx/AnnieXLynxTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AnnieXLynxTabFragment";
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        return this.I;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final String getSessionId() {
        AnnieXTabView annieXTabView = this.I;
        if (annieXTabView != null) {
            return annieXTabView.getSessionId();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final void release() {
        AnnieXLynxView annieXLynxView;
        AnnieXTabView annieXTabView = this.I;
        if (annieXTabView != null && (annieXLynxView = annieXTabView.a) != null) {
            annieXLynxView.destroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final void RV() {
        AnnieXTabView annieXTabView = this.I;
        if (annieXTabView != null) {
            EventCenter.unregisterJsEventSubscriber(annieXTabView.f, annieXTabView.h);
            EventCenter.unregisterJsEventSubscriber(annieXTabView.g, annieXTabView.i);
        }
        EventCenter.unregisterJsEventSubscriber("profile_lynx_tab_btn_show", this.B);
        EventCenter.unregisterJsEventSubscriber("fe_feature_for_client_ai", this.C);
        EventCenter.unregisterJsEventSubscriber("profile_lynx_tab_scroll_to_top", this.D);
        EventCenter.unregisterJsEventSubscriber("profile_lynx_tab_count_update", this.E);
        EventCenter.unregisterJsEventSubscriber("profile_lynx_tab_show_quick_top", this.F);
        EventCenter.unregisterJsEventSubscriber("profile_lynx_tab_hide_quick_top", this.G);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final void registerJsEvent() {
        AnnieXTabView annieXTabView = this.I;
        if (annieXTabView != null) {
            EventCenter.registerJsEventSubscriber(annieXTabView.f, annieXTabView.h);
            EventCenter.registerJsEventSubscriber(annieXTabView.g, annieXTabView.i);
        }
        EventCenter.registerJsEventSubscriber("profile_lynx_tab_btn_show", this.B);
        EventCenter.registerJsEventSubscriber("fe_feature_for_client_ai", this.C);
        EventCenter.registerJsEventSubscriber("profile_lynx_tab_scroll_to_top", this.D);
        EventCenter.registerJsEventSubscriber("profile_lynx_tab_count_update", this.E);
        EventCenter.registerJsEventSubscriber("profile_lynx_tab_show_quick_top", this.F);
        EventCenter.registerJsEventSubscriber("profile_lynx_tab_hide_quick_top", this.G);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final void load() {
        Object parent;
        View view;
        AnnieXLynxModel annieXLynxModel;
        AnnieXLynxView annieXLynxView;
        LynxViewBuilderParams lynxViewBuilderParams;
        Map<String, ? extends Object> map;
        boolean z;
        ITrackService iTrackServiceLLLILZ;
        Uri uriNV = NV();
        if (uriNV == null) {
            return;
        }
        Map<String, Object> globalProps = JV();
        View view2 = getView();
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewPager) {
            view = (View) parent;
        } else {
            view = null;
        }
        if (view != null) {
            Integer numValueOf = Integer.valueOf(view.getTop());
            int iLJ = 0;
            if (numValueOf.intValue() > 0) {
                int screenHeight = UIUtils.getScreenHeight(getContext()) - numValueOf.intValue();
                if (this.s) {
                    int i = C14HE.LJIIL;
                    C14HE c14he = C920003bv.LIZ;
                    FragmentActivity activity = getActivity();
                    c14he.getClass();
                    iLJ = C14HE.LJ(activity);
                }
                globalProps.put("profile_scroll_bottom", Integer.valueOf(UIUtils.px2dip(getContext(), screenHeight - iLJ)));
            }
        }
        AnnieXTabView annieXTabView = this.I;
        if (annieXTabView != null) {
            TemplateData templateDataFromString = TemplateData.fromString(MV().LIZIZ);
            Intrinsics.checkNotNullExpressionValue(templateDataFromString, "fromString(...)");
            Intrinsics.checkNotNullParameter(globalProps, "globalProps");
            String queryParameter = uriNV.getQueryParameter("profile_detail_anniex_container_type");
            if (queryParameter != null) {
                annieXTabView.e = Intrinsics.areEqual(ProfileManager.VERSION, queryParameter);
            }
            AnnieX annieX = AnnieX.INSTANCE;
            Context context = annieXTabView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            annieX.ensureLynxInitialized(context);
            ArrayList arrayList = new ArrayList();
            final ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null) {
                arrayList.add(new Behavior() { // from class: X.0aXr
                    {
                        super("x-entertainment-tag");
                    }

                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        return iLiveOuterServiceLLLLLLIL.LLJLLIL().provideTagLynxView(context2);
                    }
                });
                List<Behavior> listProvideLynxLiveBehaviors = iLiveOuterServiceLLLLLLIL.provideLynxLiveBehaviors();
                if (listProvideLynxLiveBehaviors != null) {
                    arrayList.addAll(listProvideLynxLiveBehaviors);
                }
            }
            annieXTabView.c = System.currentTimeMillis();
            if (((VSTabLargeFontSettingConfig) VSTabLargeFontSetting.LIZIZ.getValue()).getEntertainmentShowTabLargeFontEnable() >= 1) {
                map = null;
                z = false;
                lynxViewBuilderParams = LynxViewBuilderParamsKt.parseUri(new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, arrayList, CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), uriNV);
            } else {
                map = null;
                z = false;
                lynxViewBuilderParams = new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, arrayList, CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f);
            }
            annieXTabView.b = new AnnieXLynxModelBuilder("default_bid", globalProps, lynxViewBuilderParams, z).build(uriNV, true, templateDataFromString, map, "annieXCard");
            if (annieXTabView.a == null) {
                if (annieXTabView.e) {
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null) {
                        Context context2 = annieXTabView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        String string = uriNV.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        AnnieXLynxView annieXLynxViewW = gameCPService.W(context2, string, MapsKt__MapsKt.emptyMap(), null);
                        if (annieXLynxViewW != null) {
                            annieXTabView.a = annieXLynxViewW;
                            IGameCPService iGameCPServiceLIZ = C19543011Rh.LIZ();
                            if (iGameCPServiceLIZ != null && (iTrackServiceLLLILZ = iGameCPServiceLIZ.LLLILZ()) != null) {
                                iTrackServiceLLLILZ.LJJLL(annieXLynxViewW, MapsKt__MapsKt.emptyMap());
                            }
                            annieXTabView.addView(annieXTabView.a, -1, -2);
                        }
                    }
                } else {
                    AnnieXLynxModel annieXLynxModel2 = annieXTabView.b;
                    if (annieXLynxModel2 != null) {
                        AnnieX annieX2 = AnnieX.INSTANCE;
                        Context context3 = annieXTabView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(annieX2, context3, annieXLynxModel2);
                        if (annieXLynxViewCreateLynxView != null) {
                            annieXTabView.addView(annieXLynxViewCreateLynxView, -1, -2);
                            annieXLynxViewCreateLynxView.markOpenTime(annieXLynxModel2, Long.valueOf(annieXTabView.c));
                        }
                        annieXTabView.a = annieXLynxViewCreateLynxView;
                    }
                }
            }
        }
        AnnieXTabView annieXTabView2 = this.I;
        if (annieXTabView2 != null) {
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            IV(contextProviderFactory);
            C1008030cEI lifeCycle = this.f3917J;
            Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
            if (!annieXTabView2.e && (annieXLynxModel = annieXTabView2.b) != null && (annieXLynxView = annieXTabView2.a) != null) {
                annieXLynxView.load(annieXLynxModel, contextProviderFactory, lifeCycle);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final void initView(View rootView) {
        C19291410Sn c19291410SnLIZLLL;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        AnnieXTabView annieXTabView = (AnnieXTabView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.azu);
        this.I = annieXTabView;
        this.f11848m = annieXTabView;
        if (!this.g && (c19291410SnLIZLLL = C19288310Ri.LIZLLL(this)) != null) {
            c19291410SnLIZLLL.LIZLLL(new Runnable() { // from class: X.10Qc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    View view;
                    int iLJ;
                    View view2 = this.a.getView();
                    Object parent = null;
                    if (view2 != null) {
                        parent = view2.getParent();
                    }
                    if ((parent instanceof ViewPager) && (view = (View) parent) != null) {
                        Integer numValueOf = Integer.valueOf(view.getTop());
                        if (numValueOf.intValue() > 0) {
                            C19288110Rg c19288110Rg = this.a;
                            int screenHeight = UIUtils.getScreenHeight(c19288110Rg.getContext()) - numValueOf.intValue();
                            if (c19288110Rg.s) {
                                int i = C14HE.LJIIL;
                                C14HE c14he = C920003bv.LIZ;
                                FragmentActivity activity = c19288110Rg.getActivity();
                                c14he.getClass();
                                iLJ = C14HE.LJ(activity);
                            } else {
                                iLJ = 0;
                            }
                            float f = screenHeight - iLJ;
                            int iPx2dip = UIUtils.px2dip(c19288110Rg.getContext(), f);
                            AnnieXTabView annieXTabView2 = c19288110Rg.I;
                            if (annieXTabView2 != null) {
                                Map<String, Object> props = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("profile_scroll_bottom", Integer.valueOf(iPx2dip)), TuplesKt.to("tab_visible_height", Integer.valueOf(iPx2dip)));
                                Intrinsics.checkNotNullParameter(props, "props");
                                AnnieXLynxView annieXLynxView = annieXTabView2.a;
                                if (annieXLynxView != null) {
                                    annieXLynxView.updateGlobalProps(props);
                                }
                            }
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("scroll_bottom", UIUtils.px2dip(c19288110Rg.getContext(), f));
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ly.AnnieXLynxTabFragment$initView$2", "ru", "org/json/JSONException", ProfileManager.VERSION);
                            }
                            c19288110Rg.PV("profileScrollBottom", jSONObject);
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final void PV(String event, JSONObject jSONObject) {
        AnnieXLynxView annieXLynxView;
        Intrinsics.checkNotNullParameter(event, "event");
        AnnieXTabView annieXTabView = this.I;
        if (annieXTabView != null && (annieXLynxView = annieXTabView.a) != null) {
            annieXLynxView.sendEvent(event, jSONObject, true);
        }
    }
}
