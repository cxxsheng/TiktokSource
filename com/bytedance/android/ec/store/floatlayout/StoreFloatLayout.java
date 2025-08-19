package com.bytedance.android.ec.store.floatlayout;

import X.C0NU4;
import X.C0XNL;
import X.C337620D5h;
import X.C357840Dtj;
import X.C599700NXh;
import X.C599720NXj;
import X.C599730NXk;
import X.InterfaceC599860NXx;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.adapter.api.browser.IExternalJsBridgeMethodInjectorAdapter;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.home.datasource.ECShopDataStorageForRemote;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class StoreFloatLayout extends FrameLayout implements InterfaceC599860NXx, ByteXGenericLifecycleObserver {
    public static final Map<String, Stack<WeakReference<StoreFloatLayout>>> h = new LinkedHashMap();
    public final DialogFragment a;
    public final JSONObject b;
    public final String c;
    public IECLiveHybridComponent d;
    public final C599730NXk e;
    public final C599720NXj f;
    public final Lazy g;

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final String getContainerID() {
        return this.c;
    }

    public final JSONObject getData() {
        return this.b;
    }

    public final DialogFragment getDialogFragment() {
        return this.a;
    }

    private final IECLiveHybridCallback getLynxCallback() {
        return (IECLiveHybridCallback) this.g.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        IECLiveHybridComponent iECLiveHybridComponent = this.d;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.release();
        }
        ECLiveHybridUtil.unregisterJsEventSubscriber("store_float_layout_close", this.e);
        ECLiveHybridUtil.unregisterJsEventSubscriber("store_float_layout_click", this.f);
        C599700NXh.LIZ(this.c);
    }

    public final ViewGroup getStoreRootView() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        DialogFragment dialogFragment = this.a;
        if (dialogFragment != null) {
            Dialog dialog = dialogFragment.getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
            if (!(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup)) {
                return null;
            }
            return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        }
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(getContext());
        if (activityFindActivity == null) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityFindActivity.getWindow());
        if (!(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.floatlayout.StoreFloatLayout", "com_bytedance_android_ec_store_floatlayout_StoreFloatLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZJ(StoreFloatLayout storeFloatLayout, String str, Map dataMap) {
        Lifecycle lifecycle;
        final BaseStatefulMethod<JSONObject, Object> baseStatefulMethodLiveBridgeMethodAdapter;
        IExternalHybridServiceAdapter iExternaHybridService;
        IExternalJsBridgeMethodInjectorAdapter externalJsBridgeMethodInjectorAdapter;
        ComponentActivity componentActivity;
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        if (str != null) {
            Context context = storeFloatLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            IECLiveHybridCallback lynxCallback = storeFloatLayout.getLynxCallback();
            ECLiveHybridUtil.HybridType hybridType = ECLiveHybridUtil.HybridType.LYNX;
            if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                lifecycle = componentActivity.getLifecycle();
            } else {
                lifecycle = null;
            }
            IECLiveHybridComponent iECLiveHybridComponentCreateLiveHybridComponent = ECLiveHybridUtil.createLiveHybridComponent(context, str, dataMap, storeFloatLayout, lynxCallback, hybridType, lifecycle, true, false, null, null);
            storeFloatLayout.d = iECLiveHybridComponentCreateLiveHybridComponent;
            IAdapterService iAdapterService = (IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null && (iExternaHybridService = iAdapterService.getIExternaHybridService()) != null && (externalJsBridgeMethodInjectorAdapter = iExternaHybridService.getExternalJsBridgeMethodInjectorAdapter()) != null) {
                baseStatefulMethodLiveBridgeMethodAdapter = externalJsBridgeMethodInjectorAdapter.liveBridgeMethodAdapter(new ECBaseBridgeMethod() { // from class: X.0NSP
                    public final String a = "ecom.shop.handle_native_for_remote_data";

                    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
                    public final String getName() {
                        return this.a;
                    }

                    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
                    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                        try {
                            int iOptInt = params.optInt("action_type");
                            String strOptString = params.optString("business_id");
                            String strLJIIJ = C337620D5h.LJIIJ(params.optString("sec_shop_id"), GeckoXAdapter.INVALID_BUCKET_ID);
                            String strLJIIJ2 = C337620D5h.LJIIJ(params.optString("user_id"), GeckoXAdapter.INVALID_BUCKET_ID);
                            String strOptString2 = params.optString("data");
                            if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString) && ((iOptInt == 0 || iOptInt == 1 || iOptInt == 2 || iOptInt == 3) && strOptString2 != null && !StringsKt__StringsKt.isBlank(strOptString2))) {
                                iReturn.onSuccess("ok");
                                Result.m1866constructorimpl(ECShopDataStorageForRemote.LIZ.LIZJ(iOptInt, strLJIIJ, strLJIIJ2, strOptString, strOptString2));
                            } else {
                                iReturn.onFailed(0, "check your params");
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.floatlayout.StoreFloatLayout$registerJsbSaveData$method$1", "h", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                });
            } else {
                baseStatefulMethodLiveBridgeMethodAdapter = null;
            }
            if (iECLiveHybridComponentCreateLiveHybridComponent != null) {
                iECLiveHybridComponentCreateLiveHybridComponent.registerMethod("ecom.shop.handle_native_for_remote_data", new BaseStatefulMethod.Provider() { // from class: X.0NXr
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return baseStatefulMethodLiveBridgeMethodAdapter;
                    }
                });
            }
            ECLiveHybridUtil.registerJsEventSubscriber("store_float_layout_close", storeFloatLayout.e);
            ECLiveHybridUtil.registerJsEventSubscriber("store_float_layout_click", storeFloatLayout.f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0NXk] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0NXj] */
    public StoreFloatLayout(Context context, DialogFragment dialogFragment, JSONObject jSONObject, String str, int i) {
        FragmentActivity fragmentActivityFindFragmentActivity;
        Lifecycle lifecycle;
        FrameLayout.LayoutParams layoutParams;
        int iLIZIZ;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = dialogFragment;
        this.b = jSONObject;
        this.c = str;
        this.e = new IECJsEventSubscriber() { // from class: X.0NXk
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (Intrinsics.areEqual(params.optString("tag"), this.LIZ.getContainerID())) {
                    this.LIZ.LIZIZ(params);
                }
            }
        };
        this.f = new IECJsEventSubscriber() { // from class: X.0NXj
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (Intrinsics.areEqual(params.optString("tag"), this.LIZ.getContainerID())) {
                    this.LIZ.LIZ(params);
                }
            }
        };
        if ((dialogFragment != null && (lifecycle = dialogFragment.getLifecycle()) != null) || ((fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(getContext())) != null && (lifecycle = fragmentActivityFindFragmentActivity.getLifecycle()) != null)) {
            lifecycle.addObserver(this);
        }
        ViewGroup storeRootView = getStoreRootView();
        if (storeRootView != null) {
            if (jSONObject != null) {
                JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(jSONObject.optString("layout_info"));
                if (jSONObjectLJIJI != null) {
                    boolean zOptBoolean = jSONObjectLJIJI.optBoolean("is_rpx", false);
                    double dOptDouble = jSONObjectLJIJI.optDouble("width", 0.0d);
                    int iLIZIZ2 = -1;
                    if (dOptDouble > 0.0d) {
                        Double number = Double.valueOf(dOptDouble);
                        Intrinsics.checkNotNullParameter(number, "number");
                        if (zOptBoolean) {
                            iLIZIZ = C0NU4.LIZIZ(number);
                        } else {
                            iLIZIZ = C357840Dtj.LIZIZ(number);
                        }
                    } else {
                        iLIZIZ = -1;
                    }
                    double dOptDouble2 = jSONObjectLJIJI.optDouble("height", 0.0d);
                    if (dOptDouble2 > 0.0d) {
                        Double number2 = Double.valueOf(dOptDouble2);
                        Intrinsics.checkNotNullParameter(number2, "number");
                        if (zOptBoolean) {
                            iLIZIZ2 = C0NU4.LIZIZ(number2);
                        } else {
                            iLIZIZ2 = C357840Dtj.LIZIZ(number2);
                        }
                    }
                    layoutParams = new FrameLayout.LayoutParams(iLIZIZ, iLIZIZ2);
                    layoutParams.gravity = 8388691;
                    int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(DimensUtilKt.getDp(Double.valueOf(jSONObjectLJIJI.optDouble("left", 0.0d))), 0);
                    int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(DimensUtilKt.getDp(Double.valueOf(jSONObjectLJIJI.optDouble("top", 0.0d))), 0);
                    int iCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast(DimensUtilKt.getDp(Double.valueOf(jSONObjectLJIJI.optDouble("right", 0.0d))), 0);
                    int iCoerceAtLeast4 = RangesKt___RangesKt.coerceAtLeast(DimensUtilKt.getDp(Double.valueOf(jSONObjectLJIJI.optDouble("bottom", 0.0d))), 0) + i;
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    layoutParams.setMargins(iCoerceAtLeast, iCoerceAtLeast2, iCoerceAtLeast3, iCoerceAtLeast4 + ECUIExtensionsKt.navigationOrGestureBarHeight(context2));
                }
            } else {
                layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 8388691;
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                int iDp2Px = DimensUtilKt.dp2Px(context3, 12.0f);
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                layoutParams.setMargins(0, 0, iDp2Px, DimensUtilKt.dp2Px(context4, 120.0f));
            }
            storeRootView.addView(this, layoutParams);
            if (str != null) {
                Map<String, Stack<WeakReference<StoreFloatLayout>>> map = h;
                Stack<WeakReference<StoreFloatLayout>> stack = (Stack) ((LinkedHashMap) map).get(str);
                if (stack == null) {
                    stack = new Stack<>();
                    map.put(str, stack);
                }
                stack.push(new WeakReference<>(this));
            }
        }
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 50));
    }
}
