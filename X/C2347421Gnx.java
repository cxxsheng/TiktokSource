package X;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalEntryEvent;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalEntryView;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconModel;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconTemplate;
import com.bytedance.android.ec.core.hybrid.events.NotifyCouponStateEvent;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.model.ECV2CouponInfo;
import com.bytedance.android.livesdk.livecommerce.model.LiveMarketingMessage;
import com.bytedance.android.livesdk.livecommerce.room.coupon.CouponEventDispatcher;
import com.bytedance.android.livesdk.livecommerce.room.model.ShortTouchCouponMsgEvent;
import com.bytedance.android.livesdk.livecommerce.room.utils.json.JSONDslUtilKt;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Gnx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2347421Gnx extends IECExternalIconModel<AbstractC2347501Go5> implements InterfaceC2344321Gix, ByteXGenericLifecycleObserver {
    public final AbstractC2347501Go5 a;
    public final int b;
    public final Context c;
    public final C2346411GmK d;
    public final String e;
    public final C0OV6 f;
    public C282390AvK g;
    public IECLiveHybridComponent h;
    public IECLiveHybridComponent i;
    public FrameLayout j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f4924m;
    public boolean n;
    public JSONObject o;
    public boolean p;
    public final TransmitHandler q;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onLifeCycleDestroy();
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconModel
    public final AbstractC2347501Go5 getInitialState() {
        return this.a;
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconModel
    public final int getTypeId() {
        return this.b;
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconModel
    public final void onClick() {
        IECLiveHybridComponent iECLiveHybridComponent = this.h;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.sendJsEvent("onClick", new JSONObject());
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onLifeCycleDestroy() {
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            iECMonitorService.monitorEvent("livecommerce_lynx_coupon_on_destroy", null, null, null);
        }
        onDestroy();
    }

    public final void LIZIZ() {
        String strValueOf = null;
        if (this.p) {
            C282390AvK c282390AvK = this.g;
            if (c282390AvK != null) {
                c282390AvK.setSuperscript(null);
                return;
            }
            return;
        }
        C282390AvK c282390AvK2 = this.g;
        if (c282390AvK2 == null) {
            return;
        }
        int i = this.k;
        if (i > 10) {
            strValueOf = "10+";
        } else if (i > 1) {
            strValueOf = String.valueOf(i);
        }
        c282390AvK2.setSuperscript(strValueOf);
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconModel
    public final void onDestroy() {
        EventBus.getDefault().unregister(this);
        this.d.ml1().getValue().bW().removeObserver(this);
        IECLiveHybridComponent iECLiveHybridComponent = this.h;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.release();
        }
        IECLiveHybridComponent iECLiveHybridComponent2 = this.i;
        if (iECLiveHybridComponent2 != null) {
            iECLiveHybridComponent2.release();
        }
        this.i = null;
        this.h = null;
        this.g = null;
        this.j = null;
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconModel
    public final void onHideTempState() {
        C671550QFq contentContainer;
        super.onHideTempState();
        CouponEventDispatcher.LIZ("onHideTempState");
        C282390AvK c282390AvK = this.g;
        if (c282390AvK != null && (contentContainer = c282390AvK.getContentContainer()) != null) {
            contentContainer.setTempShortTouch(false);
        }
        this.p = false;
        LIZIZ();
        ECLiveHybridUtil.enqueueEvent("ecom.coupon.tempShortTouch.hide", JSONDslUtilKt.LIZ(new AnonymousClass0334[0]));
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconModel
    public final void onCreate() {
        super.onCreate();
        ECLiveEntranceMonitor.trace("onCreate", "ShortTouchLynxCoupon", false);
        EventBus.getDefault().register(this);
        C2344151Gig.LIZJ(this.f, this.d.pl1().getValue()).LJJIIJ().LJJJJLL("LiveMarketingMessage", this);
        this.d.ml1().getValue().a.addObserver(this);
        HashMap map = new HashMap();
        map.put("app_name", "douyin");
        map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        map.put("enter_from", "live");
        map.put("_param_live_platform", "live");
        map.put("num", Integer.valueOf(this.k));
        map.put("isD3", Boolean.valueOf(this.d.il1().getValue().getBoolean("EXTRA_IS_D_ROOM")));
        map.put("roomID", this.d.pl1().getValue());
        map.put("UID", this.d.Zk1().getValue());
        map.put("secUID", this.d.al1().getValue());
        map.put("ecLiveVersion", this.d.ol1().getValue());
        map.put("preViewCouponID", this.e);
        FrameLayout frameLayout = new FrameLayout(this.c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(UtilityKotlinExtentionsKt.LIZJ(88), UtilityKotlinExtentionsKt.LIZJ(96)));
        this.j = frameLayout;
        Context context = this.c;
        String strLIZIZ = EComABUtils.getShortTouchCouponLynxConfig().LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = C2347371Gns.LJFF;
        }
        this.i = ECLiveHybridUtil.createLiveHybridComponent(context, strLIZIZ, map, this.j, new IECLiveHybridCallback() { // from class: X.1Iz2
            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onTemplateLoaded(View view, boolean z) {
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onFirstScreen(View view) {
                IECLiveHybridCallback.DefaultImpls.onFirstScreen(this, view);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onRuntimeReady(View view) {
                IECLiveHybridCallback.DefaultImpls.onRuntimeReady(this, view);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onLoadSuccess(View lynxView) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                IECLiveHybridCallback.DefaultImpls.onLoadSuccess(this, lynxView);
                CouponEventDispatcher.LIZ("lynx entry load success");
                new C1GW0().LJII();
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onInnerFallback(int i, String str) {
                IECLiveHybridCallback.DefaultImpls.onInnerFallback(this, i, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onPageFinished(View view, String str) {
                IECLiveHybridCallback.DefaultImpls.onPageFinished(this, view, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onPageStart(View view, String str) {
                IECLiveHybridCallback.DefaultImpls.onPageStart(this, view, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final boolean onFallback(int i, String str) {
                return IECLiveHybridCallback.DefaultImpls.onFallback(this, i, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onLoadFailed(View lynxView, String str) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                IECLiveHybridCallback.DefaultImpls.onLoadFailed(this, lynxView, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lynx entry load fail: ");
                sb.append(str);
                CouponEventDispatcher.LIZ(StringBuilderCache.release(sb));
                new C1GW0(1, str).LJII();
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onTemplateLoaded(View view, boolean z, String str) {
                IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final boolean enableInvoke(String str, JSONObject jSONObject, String str2) {
                return IECLiveHybridCallback.DefaultImpls.enableInvoke(this, str, jSONObject, str2);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onReceivedError(View view, String str, String str2) {
                Intrinsics.checkNotNullParameter(view, "view");
                IECLiveHybridCallback.DefaultImpls.onReceivedError(this, view, str, str2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lynx entry load error: ");
                sb.append(str2);
                CouponEventDispatcher.LIZ(StringBuilderCache.release(sb));
                new C1GW0(2, str2).LJII();
            }
        }, ECLiveHybridUtil.HybridType.LYNX, this.d.ml1().getValue().a, true, false, null, null);
        FrameLayout frameLayout2 = new FrameLayout(this.c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, new ViewGroup.LayoutParams(-1, -1));
        Context context2 = this.c;
        String strLIZJ = EComABUtils.getShortTouchCouponLynxConfig().LIZJ();
        if (strLIZJ == null) {
            strLIZJ = C2347371Gns.LJ;
        }
        this.h = ECLiveHybridUtil.createLiveHybridComponent(context2, strLIZJ, map, frameLayout2, new IECLiveHybridCallback() { // from class: X.1Iz3
            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onTemplateLoaded(View view, boolean z) {
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onFirstScreen(View view) {
                IECLiveHybridCallback.DefaultImpls.onFirstScreen(this, view);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onRuntimeReady(View view) {
                IECLiveHybridCallback.DefaultImpls.onRuntimeReady(this, view);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onLoadSuccess(View lynxView) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                IECLiveHybridCallback.DefaultImpls.onLoadSuccess(this, lynxView);
                CouponEventDispatcher.LIZ("lynx entry load success");
                new C1GW0().LJII();
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onInnerFallback(int i, String str) {
                IECLiveHybridCallback.DefaultImpls.onInnerFallback(this, i, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onPageFinished(View view, String str) {
                IECLiveHybridCallback.DefaultImpls.onPageFinished(this, view, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onPageStart(View view, String str) {
                IECLiveHybridCallback.DefaultImpls.onPageStart(this, view, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final boolean onFallback(int i, String str) {
                return IECLiveHybridCallback.DefaultImpls.onFallback(this, i, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onLoadFailed(View lynxView, String str) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                IECLiveHybridCallback.DefaultImpls.onLoadFailed(this, lynxView, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lynx entry load fail: ");
                sb.append(str);
                CouponEventDispatcher.LIZ(StringBuilderCache.release(sb));
                new C1GW0(1, str).LJII();
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onTemplateLoaded(View view, boolean z, String str) {
                IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final boolean enableInvoke(String str, JSONObject jSONObject, String str2) {
                return IECLiveHybridCallback.DefaultImpls.enableInvoke(this, str, jSONObject, str2);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onReceivedError(View view, String str, String str2) {
                Intrinsics.checkNotNullParameter(view, "view");
                IECLiveHybridCallback.DefaultImpls.onReceivedError(this, view, str, str2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lynx entry load error: ");
                sb.append(str2);
                CouponEventDispatcher.LIZ(StringBuilderCache.release(sb));
                new C1GW0(2, str2).LJII();
            }
        }, ECLiveHybridUtil.HybridType.LYNX, this.d.ml1().getValue().a, true, false, null, null);
        C282390AvK c282390AvK = new C282390AvK(this.c);
        c282390AvK.setContentView(frameLayout2);
        this.g = c282390AvK;
    }

    @Subscribe
    public final void afterAutoApplyCoupon(C0US7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        CouponEventDispatcher.LIZ("afterAutoApplyCoupon");
        ECLiveHybridUtil.enqueueEvent("ecom.coupon.setApplyCouponResp", JSONDslUtilKt.LIZ(JSONDslUtilKt.LIZJ("roomID", this.d.pl1().getValue()), JSONDslUtilKt.LIZLLL("couponInfo", event.LIZ)));
    }

    @Subscribe
    public final void changeTempWidthEvent(final C813202zn event) {
        C671550QFq contentContainer;
        Intrinsics.checkNotNullParameter(event, "event");
        CouponEventDispatcher.LIZ("changeTempWidthEvent");
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.q.post(new Runnable() { // from class: X.1Gnz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.changeTempWidthEvent(event);
                }
            });
            return;
        }
        C282390AvK c282390AvK = this.g;
        if (c282390AvK != null && (contentContainer = c282390AvK.getContentContainer()) != null) {
            contentContainer.setTempShortTouch(true);
        }
        this.p = true;
        LIZIZ();
        changeTempWidth();
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconModel
    public final void onShowTempState(int i) {
        super.onShowTempState(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowTempState strategy = ");
        sb.append(i);
        CouponEventDispatcher.LIZ(StringBuilderCache.release(sb));
        ECLiveHybridUtil.enqueueEvent("ecom.coupon.tempShortTouch.show", JSONDslUtilKt.LIZ(JSONDslUtilKt.LIZIZ(i, "strategy")));
    }

    @Subscribe
    public final void showNormalStateEvent(final C813302zo event) {
        C671550QFq contentContainer;
        Intrinsics.checkNotNullParameter(event, "event");
        CouponEventDispatcher.LIZ("showNormalStateEvent");
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.q.post(new Runnable() { // from class: X.1Go1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.showNormalStateEvent(event);
                }
            });
            return;
        }
        C282390AvK c282390AvK = this.g;
        if (c282390AvK != null && (contentContainer = c282390AvK.getContentContainer()) != null) {
            contentContainer.setTempShortTouch(false);
        }
        this.p = false;
        LIZIZ();
        showNormalState();
    }

    @Subscribe
    public final void updateShortTouchCouponMsg(ShortTouchCouponMsgEvent event) {
        C2346411GmK c2346411GmKLIZ;
        InterfaceC1162704Zy<ShortTouchCouponMsgEvent> interfaceC1162704ZyQl1;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.getRoomId(), this.d.pl1().getValue()) && (c2346411GmKLIZ = C2346551GmY.LIZ(null, false)) != null && (interfaceC1162704ZyQl1 = c2346411GmKLIZ.ql1()) != null) {
            interfaceC1162704ZyQl1.setValue(event);
        }
    }

    public final void LIZ(boolean z) {
        AnonymousClass0334[] anonymousClass0334Arr = new AnonymousClass0334[6];
        anonymousClass0334Arr[0] = JSONDslUtilKt.LIZIZ(this.k, "num");
        anonymousClass0334Arr[1] = JSONDslUtilKt.LJ("animate", z);
        anonymousClass0334Arr[2] = JSONDslUtilKt.LJ("isD3", this.l);
        anonymousClass0334Arr[3] = JSONDslUtilKt.LIZJ("couponShowType", this.f4924m);
        anonymousClass0334Arr[4] = JSONDslUtilKt.LJ("useNative", this.n);
        JSONObject jSONObject = this.o;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        anonymousClass0334Arr[5] = JSONDslUtilKt.LIZLLL("logData", jSONObject);
        ECLiveHybridUtil.enqueueEvent("ecom.coupon.refresh", JSONDslUtilKt.LIZ(anonymousClass0334Arr));
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconModel
    public final IECExternalIconTemplate getViewForState(AbstractC2347501Go5 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        C2346411GmK c2346411GmK = this.d;
        boolean zBooleanValue = ((Boolean) ((InterfaceC1162304Zu) c2346411GmK.e.LIZ(c2346411GmK, C2346411GmK.G[2])).getValue()).booleanValue();
        String strValueOf = null;
        if (zBooleanValue && !Intrinsics.areEqual(state, C2347521Go7.LIZ)) {
            if (Intrinsics.areEqual(state, C2347531Go8.LIZ)) {
                C282390AvK c282390AvK = this.g;
                if (c282390AvK != null) {
                    Boolean boolValueOf = Boolean.valueOf(this.n);
                    if (boolValueOf.booleanValue()) {
                        boolValueOf.booleanValue();
                        int i = this.k;
                        if (i > 10) {
                            strValueOf = "10+";
                        } else if (i > 1) {
                            strValueOf = String.valueOf(i);
                        }
                        c282390AvK.setSuperscript(strValueOf);
                    }
                    return c282390AvK;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        return null;
    }

    @Subscribe
    public final void registerTempShortTouchEvent(final C361580Dzl event) {
        Intrinsics.checkNotNullParameter(event, "event");
        CouponEventDispatcher.LIZ("registerTempShortTouchEvent start");
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.q.post(new Runnable() { // from class: X.1Go0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.registerTempShortTouchEvent(event);
                }
            });
            return;
        }
        int iOptInt = event.LIZ.optInt("strategy");
        long jOptLong = event.LIZ.optLong("showTime");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerTempShortTouchEvent strategy = ");
        sb.append(iOptInt);
        sb.append(" showTime = ");
        sb.append(jOptLong);
        CouponEventDispatcher.LIZ(StringBuilderCache.release(sb));
        ECLiveHybridUtil.enqueueEvent("ecom.coupon.registerTempShortTouch.result", JSONDslUtilKt.LIZ(JSONDslUtilKt.LIZIZ(registerShowTempState(iOptInt, jOptLong), "result")));
    }

    @Subscribe
    public final void moveToState(NotifyCouponStateEvent state) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl12;
        Intrinsics.checkNotNullParameter(state, "state");
        this.o = state.getLogData();
        String state2 = state.getState();
        if (Intrinsics.areEqual(state2, "HIDE")) {
            this.k = state.getNum();
            moveToState((C2347421Gnx) C2347521Go7.LIZ);
            C2346411GmK c2346411GmKLIZ = C2346551GmY.LIZ(null, false);
            if (c2346411GmKLIZ != null && (interfaceC1162204ZtKl12 = c2346411GmKLIZ.kl1()) != null) {
                interfaceC1162204ZtKl12.setValue(Boolean.FALSE);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(state2, "SHOW")) {
            return;
        }
        this.k = state.getNum();
        this.n = state.getUseNative();
        this.l = state.isSpecialRoom();
        this.f4924m = state.getCouponShowType();
        C2346411GmK c2346411GmKLIZ2 = C2346551GmY.LIZ(null, false);
        if (c2346411GmKLIZ2 != null && (interfaceC1162204ZtKl1 = c2346411GmKLIZ2.kl1()) != null) {
            interfaceC1162204ZtKl1.setValue(Boolean.TRUE);
        }
        if (state.getAnimate()) {
            moveToState((C2347421Gnx) C2347521Go7.LIZ);
            moveToState((C2347421Gnx) C2347531Go8.LIZ);
        } else if (this.n) {
            LIZIZ();
            activateIcon();
        } else {
            LIZ(false);
        }
    }

    @Override // X.InterfaceC2344321Gix
    public final void onReceive(C0OTH c0oth) throws JSONException {
        LiveMarketingMessage liveMarketingMessage;
        ECV2CouponInfo eCV2CouponInfo;
        if ((c0oth instanceof LiveMarketingMessage) && (liveMarketingMessage = (LiveMarketingMessage) c0oth) != null && (eCV2CouponInfo = liveMarketingMessage.h) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("msg_type", ((LiveMarketingMessage) c0oth).b);
            jSONObject.put("meta_id", eCV2CouponInfo.metaId);
            jSONObject.put("server_time", eCV2CouponInfo.serverTime);
            jSONObject.put("countdown", eCV2CouponInfo.countDown);
            jSONObject.put("activity_json_str", eCV2CouponInfo.activity);
            jSONObject.put("coupon_type", eCV2CouponInfo.couponType);
            jSONObject.put("meta_id_str", eCV2CouponInfo.metaIdString);
            try {
                Result.m1866constructorimpl(jSONObject.put("activity_info", FastJSONObject.anyToJSONObject(C19871112iA.LIZIZ, eCV2CouponInfo.activityData)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.cou.sho48", "orec1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            try {
                Result.m1866constructorimpl(jSONObject.put("coupon_meta", FastJSONObject.anyToJSONObject(C19871112iA.LIZIZ, eCV2CouponInfo.couponMeta)));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.li.liv.r.cou.sho48", "orec1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            ECLiveHybridUtil.enqueueEvent("ecom.coupon.setMessage", jSONObject);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconModel
    public final IECExternalEntryView getEntryViewForState(AbstractC2347501Go5 state, AbstractC2347501Go5 abstractC2347501Go5) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!Intrinsics.areEqual(state, C2347521Go7.LIZ)) {
            if (Intrinsics.areEqual(state, C2347531Go8.LIZ)) {
                FrameLayout frameLayout = this.j;
                if (frameLayout != null) {
                    return new IECExternalEntryView(frameLayout, 1000L);
                }
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        return null;
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconModel
    public void onEntryEvent(View entryView, IECExternalEntryEvent event) {
        Intrinsics.checkNotNullParameter(entryView, "entryView");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C1627870sM2.LIZ[event.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                ECLiveHybridUtil.enqueueEvent("ecom.coupon.prepareAnimation", JSONDslUtilKt.LIZ(new AnonymousClass0334[0]));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        LIZ(true);
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.sti.IECExternalIconModel
    public final void applyState(AbstractC2347501Go5 abstractC2347501Go5, AbstractC2347501Go5 curState, IECExternalIconTemplate iECExternalIconTemplate) {
        Intrinsics.checkNotNullParameter(curState, "curState");
    }

    public C2347421Gnx(C2347521Go7 initialState, Context context, C2346411GmK ecContext, String previewCouponId, C0OV6 roomContextController) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ecContext, "ecContext");
        Intrinsics.checkNotNullParameter(previewCouponId, "previewCouponId");
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        this.a = initialState;
        this.b = 8;
        this.c = context;
        this.d = ecContext;
        this.e = previewCouponId;
        this.f = roomContextController;
        this.f4924m = "auto";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ShortTouchLynxCoupon_<init>_mMainHandler");
        this.q = transmitHandler;
        CouponEventDispatcher.LIZJ();
    }
}
