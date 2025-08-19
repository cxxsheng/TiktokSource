package X;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_DISABLE_ANNIE_IM_USAGE_RELASE;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aOh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937600aOh extends FrameLayout implements InterfaceC204916150d, InterfaceC1418980mv7 {
    public final Function2<Integer, Integer, Unit> a;
    public final HybridCard b;
    public boolean c;

    @Override // X.InterfaceC204916150d
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC204916150d
    public final void onPause() {
    }

    @Override // X.InterfaceC204916150d
    public final void onResume() {
    }

    public final boolean getInited() {
        return this.c;
    }

    public final Function2<Integer, Integer, Unit> getSizeChangeCallback() {
        return this.a;
    }

    @Override // X.InterfaceC204916150d
    public final void release() {
        HybridCard hybridCard;
        if (!LIVE_DISABLE_ANNIE_IM_USAGE_RELASE.INSTANCE.getValue().booleanValue() && (hybridCard = this.b) != null) {
            hybridCard.release();
        }
    }

    public final void setInited(boolean z) {
        this.c = z;
    }

    @Override // X.InterfaceC1418980mv7
    public final void onJSBridgeCreated(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        manager.registerMethod("setIMCardSize", new BaseStatelessMethod<C20976083n, Object>(this) { // from class: X.08Cc
            public final C937600aOh a;

            {
                Intrinsics.checkNotNullParameter(this, "parentView");
                this.a = this;
            }

            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final Object invoke(C20976083n c20976083n, CallContext context) {
                C20976083n params = c20976083n;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                C20975083m c20975083mLIZ = params.LIZ();
                if (c20975083mLIZ == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("JSB_ERROR,  null args: ");
                    sb.append(params);
                    C1621790sCE.LIZ(StringBuilderCache.release(sb), null);
                } else {
                    Integer numLIZIZ = c20975083mLIZ.LIZIZ();
                    Integer numLIZ = c20975083mLIZ.LIZ();
                    if (numLIZIZ != null && numLIZ != null) {
                        C937600aOh c937600aOh = this.a;
                        int iIntValue = numLIZIZ.intValue();
                        int iIntValue2 = numLIZ.intValue();
                        Function2<Integer, Integer, Unit> function2 = c937600aOh.a;
                        if (function2 != null) {
                            function2.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                            return null;
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("JSB_ERROR, null args : ");
                        sb2.append(c20975083mLIZ);
                        C1621790sCE.LIZ(StringBuilderCache.release(sb2), null);
                        return null;
                    }
                }
                return null;
            }
        });
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.i.pro15.HybridCardProxy", "com_bytedance_android_livesdk_interactivity_im_proxy_HybridCardProxy_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C937600aOh(Context context, Function2<? super Integer, ? super Integer, Unit> function2) {
        HybridCard hybridCard;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = function2;
        CommonLifecycle commonLifecycle = new CommonLifecycle() { // from class: X.0q2W
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onBeforeOpenContainer() {
                super.onBeforeOpenContainer();
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onContainerInitEnd() {
                super.onContainerInitEnd();
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onContainerInitStart() {
                super.onContainerInitStart();
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareComponentEnd() {
                super.onPrepareComponentEnd();
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareComponentStart() {
                super.onPrepareComponentStart();
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareInitDataEnd() {
                super.onPrepareInitDataEnd();
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareTemplateStart() {
                super.onPrepareTemplateStart();
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onRelease() {
                super.onRelease();
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                super.onLoadSuccess(view);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareTemplateEnd(boolean z) {
                super.onPrepareTemplateEnd(z);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadStart(View view, boolean z) {
                super.onLoadStart(view, z);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final boolean onFallback(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on hybrid fall back. code ");
                sb.append(i);
                sb.append(",  msg : ");
                sb.append(errorMessage);
                C1621790sCE.LIZ(StringBuilderCache.release(sb), null);
                return super.onFallback(i, errorMessage);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onInnerFallback(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on hybrid inner im fall back. code ");
                sb.append(i);
                sb.append(",  msg : ");
                sb.append(errorMessage);
                C1621790sCE.LIZ(StringBuilderCache.release(sb), null);
                super.onInnerFallback(i, errorMessage);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onAttachView(View view, IHybridComponent.HybridType hybridType, String str) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(hybridType, "hybridType");
                super.onAttachView(view, hybridType, str);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareInitDataStart(String scheme, String fallbackUrl, boolean z) {
                Intrinsics.checkNotNullParameter(scheme, "scheme");
                Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
                super.onPrepareInitDataStart(scheme, fallbackUrl, z);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onContainerError(View view, int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on hybrid onContainerError im fall back. view: ");
                sb.append(view);
                sb.append(" code  ");
                sb.append(i);
                sb.append(",  msg : ");
                sb.append(errorMessage);
                C1621790sCE.LIZ(StringBuilderCache.release(sb), null);
                super.onContainerError(view, i, errorMessage);
            }
        };
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService != null) {
            hybridCard = iBaseBrowserService.getHybridCard(context, AnnieHelper.createLynxSchemeByUrl(""), commonLifecycle);
        } else {
            hybridCard = null;
        }
        this.b = hybridCard;
        if (hybridCard != null) {
            addView(hybridCard);
            hybridCard.setJSBridgeListener(this);
        }
    }

    @Override // X.InterfaceC204916150d
    public final void LIZ(String url, String fallbackUrl) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
        HybridCard hybridCard = this.b;
        if (hybridCard != null) {
            Uri.Builder builderAppendQueryParameter = Uri.parse("sslocal://webcast_lynxview?hybrid_type=lynx").buildUpon().appendQueryParameter("url", url);
            Intrinsics.checkNotNullExpressionValue(builderAppendQueryParameter, "appendQueryParameter(...)");
            Uri uriBuild = builderAppendQueryParameter.appendQueryParameter("fallback_url", fallbackUrl).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            HybridCard.loadSchema$default(hybridCard, uriBuild, null, 2, null);
        }
    }
}
