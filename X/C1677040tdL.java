package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.hunter_api.IHunterPreserveData;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.aweme.hunter.utils.HunterVisibilityChangeScene;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.AlienCardMemLeakFix;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tdL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1677040tdL extends BulletHolderContainerView {
    public final C2322561Fox A;
    public HunterContainerView x;
    public C1678790tgA y;
    public Lifecycle z;

    public void LJIILLIIL() {
    }

    public int getContainerType() {
        return 0;
    }

    public final HunterContainerView getMHunterContainerView() {
        return this.x;
    }

    public final C1678790tgA getMHunterOptimizeConfig() {
        return this.y;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LJIILL() {
        super.LJIILL();
        IBulletHolderProviderFactory mFactory = getMFactory();
        if (mFactory != null) {
            if (mFactory.LJ(getMAweme(), getFeedContext())) {
                HunterContainerView hunterContainerView = this.x;
                if (hunterContainerView != null) {
                    hunterContainerView.destroy();
                    return;
                }
                return;
            }
        }
        HunterContainerView hunterContainerView2 = this.x;
        if (hunterContainerView2 == null) {
            return;
        }
        hunterContainerView2.LJIJ();
    }

    public final void setMHunterContainerView(HunterContainerView hunterContainerView) {
        this.x = hunterContainerView;
    }

    public final void setMHunterOptimizeConfig(C1678790tgA c1678790tgA) {
        this.y = c1678790tgA;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public void LJIILIIL(JSONObject jSONObject) {
        HunterContainerView hunterContainerView = this.x;
        if (hunterContainerView != null) {
            hunterContainerView.LJIIZILJ("notification", jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LJIIIIZZ(InterfaceC1659530tB6 context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LJIIIIZZ(context);
        HunterContainerView hunterContainerView = this.x;
        if (hunterContainerView != null) {
            C1677050tdM.LIZ(hunterContainerView, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LJIIIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LJIIIZ(context);
        HunterContainerView hunterContainerView = this.x;
        if (hunterContainerView != null) {
            C1677050tdM.LIZ(hunterContainerView, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.dyn12.hu.HunterCardContainerView", "com_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_hunter_HunterCardContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public void LIZJ(String str) {
        String str2;
        IHunterPreserveData preserveData;
        Bundle bundleLJIILL;
        IHunterPreserveData c2322951Fpa;
        Aweme mAweme = getMAweme();
        if (mAweme != null) {
            Aweme mAweme2 = getMAweme();
            if (mAweme2 == null || (c2322951Fpa = mAweme2.getPreserveData()) == null) {
                c2322951Fpa = new C2322951Fpa();
            }
            mAweme.setPreserveData(c2322951Fpa);
        }
        HunterContainerView hunterContainerView = this.x;
        if (hunterContainerView != null) {
            String str3 = "";
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            Uri uri = Uri.parse(str2);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            HunterCachePool hunterCachePoolLJIIIZ = null;
            AhaUtil.Companion.getClass();
            Json json = Json.INSTANCE;
            LinkedHashMap<String, Object> initData = getInitData();
            Intrinsics.checkNotNull(initData, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            JSONObject jSONObjectMap2Json = json.map2Json(initData);
            Aweme mAweme3 = getMAweme();
            String strLJIIL = null;
            if (mAweme3 != null) {
                preserveData = mAweme3.getPreserveData();
            } else {
                preserveData = null;
            }
            IBulletHolderProviderFactory mFactory = getMFactory();
            if (mFactory != null) {
                bundleLJIILL = mFactory.LJIILL(getMAweme());
            } else {
                bundleLJIILL = null;
            }
            HunterDynamicData hunterDynamicData = new HunterDynamicData(null, jSONObjectMap2Json, preserveData, null, null, bundleLJIILL, getGlobalProps(), null, 920);
            if (str != null) {
                str3 = str;
            }
            Uri uri2 = Uri.parse(str3);
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
            C1EH0 c1eh0 = new C1EH0(uri2);
            IBulletHolderProviderFactory mFactory2 = getMFactory();
            if (mFactory2 != null) {
                hunterCachePoolLJIIIZ = mFactory2.LJIIIZ(getMAweme(), getFeedContext());
            }
            IBulletHolderProviderFactory mFactory3 = getMFactory();
            if (mFactory3 != null) {
                getFeedContext();
                strLJIIL = mFactory3.LJIIL(getMAweme());
            }
            IBulletHolderProviderFactory mFactory4 = getMFactory();
            if (mFactory4 != null) {
                getContext();
                mFactory4.getScene();
            }
            HunterConfig hunterConfig = new HunterConfig(Integer.valueOf(getContainerType()), c1eh0, this.y, hunterCachePoolLJIIIZ, false, strLJIIL, null, 16);
            hunterConfig.LJIIIIZZ = new InterfaceC2322921FpX() { // from class: X.0tdN
                @Override // X.InterfaceC2322921FpX
                public final Boolean LIZ(HunterContext newHunterContext) {
                    Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                    return null;
                }

                @Override // X.InterfaceC2322921FpX
                public final Boolean LIZIZ(HunterContext oldHunterContext, HunterContext newHunterContext) {
                    Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
                    Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                    this.LIZ.LJIILLIIL();
                    return null;
                }

                @Override // X.InterfaceC2322921FpX
                public final Boolean LIZJ(HunterContext oldHunterContext, HunterContext newHunterContext) {
                    Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
                    Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                    this.LIZ.LJIILLIIL();
                    return null;
                }

                @Override // X.InterfaceC2322921FpX
                public final Boolean LIZLLL(HunterContext oldHunterContext, HunterContext newHunterContext) {
                    Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
                    Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                    IBulletHolderProviderFactory mFactory5 = this.LIZ.getMFactory();
                    if (mFactory5 != null) {
                        return mFactory5.LJI(oldHunterContext, newHunterContext);
                    }
                    return null;
                }
            };
            hunterConfig.LJIIL = this.z;
            hunterContainerView.LIZ(uri, hunterDynamicData, hunterConfig, this.A);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1Fox] */
    public C1677040tdL(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.A = new IHunterAbility() { // from class: X.1Fox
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
                return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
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
            @Deprecated(message = "废弃，不建议使用")
            public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
                IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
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
            public final void onLoadSuccess(String str) {
                IHunterAbility.DefaultImpls.onLoadSuccess(this, str);
                InterfaceC1653600t1X serviceCallback = this.a.getServiceCallback();
                if (serviceCallback != null) {
                    serviceCallback.LJII(this.a.getFeedContext(), null);
                }
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadFail(Throwable th) {
                String aid;
                C1677040tdL c1677040tdL = this.a;
                Aweme mAweme = c1677040tdL.getMAweme();
                String message = null;
                if (mAweme != null) {
                    aid = mAweme.getAid();
                } else {
                    aid = null;
                }
                if (th != null) {
                    message = th.getMessage();
                }
                c1677040tdL.LJIIJ(1, aid, message);
                InterfaceC1653600t1X serviceCallback = this.a.getServiceCallback();
                if (serviceCallback != null) {
                    serviceCallback.LJIIIZ(this.a.getFeedContext(), th);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LJFF(InterfaceC1659530tB6 context, C1690660tzJ c1690660tzJ) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LJFF(context, c1690660tzJ);
        HunterContainerView hunterContainerView = this.x;
        if (hunterContainerView != null) {
            C1677050tdM.LIZIZ(hunterContainerView, false, HunterVisibilityChangeScene.PAGE_APPEAR);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LJI(InterfaceC1659530tB6 context, C1690660tzJ c1690660tzJ) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LJI(context, c1690660tzJ);
        HunterContainerView hunterContainerView = this.x;
        if (hunterContainerView != null) {
            C1677050tdM.LIZIZ(hunterContainerView, true, HunterVisibilityChangeScene.PAGE_APPEAR);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public void LIZ(InterfaceC1659530tB6 feedContext, Aweme aweme, InterfaceC1653600t1X interfaceC1653600t1X, IBulletHolderProviderFactory iBulletHolderProviderFactory, VideoItemParams params, View view) {
        FrameLayout mHunterCardContainer;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.x == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            HunterContainerView hunterContainerView = new HunterContainerView(context, null);
            this.x = hunterContainerView;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hunterContainerView, new FrameLayout.LayoutParams(-1, -1));
        }
        FrameLayout mHunterCardContainer2 = getMHunterCardContainer();
        if ((mHunterCardContainer2 == null || mHunterCardContainer2.getChildCount() <= 0) && (mHunterCardContainer = getMHunterCardContainer()) != null) {
            mHunterCardContainer.addView(this.x);
        }
        if (((Boolean) AlienCardMemLeakFix.LIZ.getValue()).booleanValue()) {
            this.z = params.feedItemFragment.getLifecycle();
        }
        super.LIZ(feedContext, aweme, interfaceC1653600t1X, iBulletHolderProviderFactory, params, null);
    }
}
