package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.net.Uri;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment;
import com.ss.android.ugc.aweme.profile.tab.lynx.LynxTabBulletView;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.10QZ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10QZ extends BaseLynxTabFragment {
    public DmtStatusView I;

    /* renamed from: J, reason: collision with root package name */
    public LynxTabBulletView f3914J;
    public DmtStatusView.Builder K;
    public ContextProviderFactory L;
    public final C19285010Qb M = new IBulletLifeCycle.Base() { // from class: X.10Qb
        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
        public final void onOpen() {
            super.onOpen();
            DmtStatusView dmtStatusView = this.a.I;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            super.onLoadUriSuccess(uri, iKitViewService);
            DmtStatusView dmtStatusView = this.a.I;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            this.a.OV("bullet", true);
        }

        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
        public final void onLoadFail(Uri uri, Throwable e) throws JSONException {
            String uid;
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
            super.onLoadFail(uri, e);
            DmtStatusView dmtStatusView = this.a.I;
            if (dmtStatusView != null) {
                dmtStatusView.showError();
            }
            ProfileTabItem profileTabItem = this.a.q;
            if (profileTabItem != null && profileTabItem.getId() == 30) {
                User user = this.a.p;
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                C540801wx.LIZ("lvideo_profile_auto_landing_error_monitor", uid, MapsKt__MapsKt.mapOf(TuplesKt.to("lynx_url", uri.toString()), TuplesKt.to("error_desc", String.valueOf(e.getMessage()))));
            }
            this.a.OV("bullet", false);
        }
    };

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2ab1;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab/lynx/BulletLynxTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BulletLynxTabFragment";
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        return this.f3914J;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final void release() {
        LynxTabBulletView lynxTabBulletView = this.f3914J;
        if (lynxTabBulletView != null) {
            lynxTabBulletView.release();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final String getSessionId() {
        LynxTabBulletView lynxTabBulletView = this.f3914J;
        if (lynxTabBulletView != null) {
            return lynxTabBulletView.getSessionId();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final void RV() {
        LynxTabBulletView lynxTabBulletView = this.f3914J;
        if (lynxTabBulletView != null) {
            EventCenter.unregisterJsEventSubscriber(lynxTabBulletView.b, lynxTabBulletView.d);
            EventCenter.unregisterJsEventSubscriber(lynxTabBulletView.c, lynxTabBulletView.e);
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
        DmtStatusView dmtStatusView = this.I;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        Uri uriNV = NV();
        if (uriNV == null) {
            return;
        }
        if (this.L == null) {
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            IV(contextProviderFactory);
            this.L = contextProviderFactory;
        }
        LynxTabBulletView lynxTabBulletView = this.f3914J;
        if (lynxTabBulletView != null) {
            lynxTabBulletView.loadUri(uriNV, null, this.L, this.M);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final void registerJsEvent() {
        LynxTabBulletView lynxTabBulletView = this.f3914J;
        if (lynxTabBulletView != null) {
            EventCenter.registerJsEventSubscriber(lynxTabBulletView.b, lynxTabBulletView.d);
            EventCenter.registerJsEventSubscriber(lynxTabBulletView.c, lynxTabBulletView.e);
        }
        EventCenter.registerJsEventSubscriber("profile_lynx_tab_btn_show", this.B);
        EventCenter.registerJsEventSubscriber("fe_feature_for_client_ai", this.C);
        EventCenter.registerJsEventSubscriber("profile_lynx_tab_scroll_to_top", this.D);
        EventCenter.registerJsEventSubscriber("profile_lynx_tab_count_update", this.E);
        EventCenter.registerJsEventSubscriber("profile_lynx_tab_show_quick_top", this.F);
        EventCenter.registerJsEventSubscriber("profile_lynx_tab_hide_quick_top", this.G);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, com.bytedance.ies.dmt.ui.widget.DmtTextView] */
    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final void initView(View rootView) {
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.I = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.uje);
        LynxTabBulletView lynxTabBulletView = (LynxTabBulletView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.csd);
        this.f3914J = lynxTabBulletView;
        this.f11848m = lynxTabBulletView;
        this.K = DmtStatusView.Builder.createDefaultBuilder(getContext());
        ProfileTabItem profileTabItem = this.q;
        if (profileTabItem != null && profileTabItem.getId() == 30) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C1228804kd c1228804kd = new C1228804kd(contextRequireContext);
            c1228804kd.setRetryListener(new ALambdaS835S0100000_4(this, 631));
            DmtStatusView.Builder builder = this.K;
            if (builder != null) {
                builder.setErrorView(c1228804kd);
            }
            LynxTabBulletView lynxTabBulletView2 = this.f3914J;
            if (lynxTabBulletView2 != null) {
                layoutParams = lynxTabBulletView2.getLayoutParams();
                if (layoutParams != null) {
                    C10RI c10ri = C10RI.LIZ;
                    boolean z2 = this.g;
                    c10ri.getClass();
                    layoutParams.height = (int) C10RI.LJFF(this, z2);
                }
            } else {
                layoutParams = null;
            }
            LynxTabBulletView lynxTabBulletView3 = this.f3914J;
            if (lynxTabBulletView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lynxTabBulletView3, layoutParams);
            }
        } else {
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                C2261691DXo.LIZ.getClass();
                callResult.value = new DmtTextView(new ContextThemeWrapper(contextRequireContext2, R.style.__res_0x7f120a45));
            }
            TextView textView = (TextView) callScope.getCallResult().value;
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(contextRequireContext2.getResources(), R.color.TextSecondary));
            textView.setText(R.string.__res_0x7f115413);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS42S0100000_4(this, 481));
            DmtStatusView.Builder builder2 = this.K;
            if (builder2 != null) {
                builder2.setErrorView(textView);
            }
        }
        DmtStatusView dmtStatusView = this.I;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(this.K);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment
    public final void PV(final String event, final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        LynxTabBulletView lynxTabBulletView = this.f3914J;
        if (lynxTabBulletView != null) {
            lynxTabBulletView.onEvent(new IEvent() { // from class: X.10Qa
                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return event;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 == null) {
                        return new JSONObject();
                    }
                    return jSONObject2;
                }
            });
        }
    }
}
