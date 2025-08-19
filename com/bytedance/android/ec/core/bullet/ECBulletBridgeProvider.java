package com.bytedance.android.ec.core.bullet;

import X.AbstractC1501850p4m;
import X.C0D7T;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.bullet.views.BulletOpenPanelControl;
import com.bytedance.android.ec.core.bullet.views.BulletUIContainerDialogFragment;
import com.bytedance.android.ec.core.hybrid.ECBridgeProvider;
import com.bytedance.android.ec.core.hybrid.events.CloseBulletBottomDialogEvent;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.bullet.HostBulletBuilder;
import com.bytedance.android.ec.model.hybrid.IECBridgeMethod;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ECBulletBridgeProvider {
    public static final Lazy<ECBulletBridgeProvider> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(63));

    public static List LIZ(final ContextProviderFactory providerFactory) {
        List<IBridgeMethod> listInvoke;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList = new ArrayList();
        Function1<ContextProviderFactory, List<IBridgeMethod>> bridgesProvider = HostBulletBuilder.INSTANCE.getBridgesProvider();
        if (bridgesProvider != null && (listInvoke = bridgesProvider.invoke(providerFactory)) != null) {
            arrayList.addAll(listInvoke);
        }
        ECBridgeProvider.LIZIZ.getClass();
        Iterator it = ((ArrayList) C0D7T.LIZ().createBulletBridges()).iterator();
        while (it.hasNext()) {
            final IECBridgeMethod iECBridgeMethod = (IECBridgeMethod) it.next();
            arrayList.add(new AbstractC1501850p4m(providerFactory) { // from class: X.0qHV
                public IBridgeMethod.Access a;

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                }

                @Override // X.AbstractC1501850p4m, com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
                public final IBridgeMethod.Access getAccess() {
                    return this.a;
                }

                @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
                public final String getName() {
                    return this.b.getName();
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
                public final void release() {
                    this.b.release();
                }

                @Override // X.AbstractC1501850p4m, com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
                public final void setAccess(IBridgeMethod.Access access) {
                    Intrinsics.checkNotNullParameter(access, "<set-?>");
                    this.a = access;
                }

                {
                    IBridgeMethod.Access access;
                    super(providerFactory);
                    int i = C1548330qHk.LIZ[this.b.getAccess().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                access = IBridgeMethod.Access.PROTECT;
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            access = IBridgeMethod.Access.PRIVATE;
                        }
                    } else {
                        access = IBridgeMethod.Access.PUBLIC;
                    }
                    this.a = access;
                }

                @Override // X.AbstractC1501850p4m, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
                public final void handle(JSONObject params, final IBridgeMethod.ICallback callback) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    IECBridgeMethod.DefaultImpls.handle$default(this.b, getContext(), params, new IECBridgeMethod.ICallback() { // from class: X.0p9b
                        @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod.ICallback
                        public final void onComplete(JSONObject data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            callback.onComplete(data);
                        }

                        @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod.ICallback
                        public final void onError(int i, String message) {
                            Intrinsics.checkNotNullParameter(message, "message");
                            callback.onError(i, message);
                        }

                        @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod.ICallback
                        public final void onError(int i, String message, JSONObject data) {
                            Intrinsics.checkNotNullParameter(message, "message");
                            Intrinsics.checkNotNullParameter(data, "data");
                            callback.onError(i, message, data);
                        }
                    }, new IECBridgeMethod.IEventSender() { // from class: X.0qHa
                        @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod.IEventSender
                        public final void sendEvent(String name, JSONObject params2) {
                            IKitViewService kitView;
                            Intrinsics.checkNotNullParameter(name, "name");
                            Intrinsics.checkNotNullParameter(params2, "params");
                            C1548180qHV c1548180qHV = this.LIZ;
                            c1548180qHV.getClass();
                            IBulletContainer iBulletContainer = (IBulletContainer) c1548180qHV.getContextProviderFactory().provideInstance(IBulletContainer.class);
                            if (iBulletContainer != null && (kitView = iBulletContainer.getKitView()) != null) {
                                kitView.sendEvent(name, params2);
                            }
                        }
                    }, null, 16, null);
                }
            });
        }
        arrayList.add(new AbstractC1501850p4m(providerFactory) { // from class: X.0p4g
            public final String a;
            public String b;
            public String c;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "adInfo";
            }

            @Override // X.AbstractC1501850p4m
            public final void LIZIZ(JSONObject params, C1501830p4k iReturn) throws JSONException {
                Uri currentUri;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                IBulletContainer iBulletContainer = (IBulletContainer) getContextProviderFactory().provideInstance(IBulletContainer.class);
                if (iBulletContainer != null && (currentUri = iBulletContainer.getCurrentUri()) != null) {
                    this.c = currentUri.getQueryParameter("adinfojson");
                    this.b = currentUri.getQueryParameter("has_adinfojson");
                }
                JSONObject jSONObject = new JSONObject();
                if (TextUtils.equals(this.b, ProfileManager.VERSION) && !TextUtils.isEmpty(this.c)) {
                    JSONObject jSONObject2 = new JSONObject(this.c);
                    Iterator<String> itKeys = jSONObject2.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        try {
                            String next = itKeys.next();
                            jSONObject.put(next, jSONObject2.opt(next));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.e.co.bul.bri.AdInfoMethod", "puadi", "java/lang/Exception", ProfileManager.VERSION);
                            ECExceptionMonitor.ensureNotReachHere(e);
                        }
                    }
                } else {
                    jSONObject.put("code", 0);
                }
                iReturn.onRawSuccess(jSONObject);
            }
        });
        arrayList.add(new AbstractC1501850p4m(providerFactory) { // from class: X.0p4i
            public final String a;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "closeCurrentPanel";
            }

            @Override // X.AbstractC1501850p4m
            public final void LIZIZ(JSONObject params, C1501830p4k iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                EventBus eventBus = EventBus.getDefault();
                String strOptString = params.optString("containerID");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                eventBus.post(new CloseBulletBottomDialogEvent(strOptString));
                iReturn.LIZ();
            }
        });
        arrayList.add(new AbstractC1501850p4m(providerFactory) { // from class: X.0qIN
            public final String a;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "openPanel";
            }

            @Override // X.AbstractC1501850p4m
            public final void LIZIZ(JSONObject params, C1501830p4k iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                Context context = getContext();
                if (!(context instanceof Activity)) {
                    context = null;
                }
                String strOptString = params.optString("schema");
                JSONObject jSONObjectOptJSONObject = params.optJSONObject("params");
                int iOptInt = params.optInt("type", 0);
                int iOptInt2 = params.optInt("trigger_origin", 0);
                boolean zOptBoolean = params.optBoolean("show_close");
                int iOptInt3 = params.optInt("height", 0);
                String strOptString2 = params.optString("mask_color", "#00000000");
                boolean zOptBoolean2 = params.optBoolean("close_by_mask");
                boolean zOptBoolean3 = params.optBoolean("close_by_gesture");
                JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("keyboard_style");
                JSONObject jSONObjectOptJSONObject3 = params.optJSONObject("style");
                boolean zOptBoolean4 = params.optBoolean("block_back_press", false);
                boolean zOptBoolean5 = params.optBoolean("listen_keyboard", false);
                String strOptString3 = params.optString("origin_container_id");
                if (StringUtilsKt.isNonNullOrEmpty(strOptString)) {
                    if (context != null) {
                        Intrinsics.checkNotNull(strOptString);
                        int iDip2Px = (int) UIUtils.dip2Px(context, iOptInt3);
                        Intrinsics.checkNotNull(strOptString2);
                        Intrinsics.checkNotNull(strOptString3);
                        BulletOpenPanelControl.LIZ(context, C1548740qIP.LIZ(iOptInt, iOptInt2, iDip2Px, strOptString, strOptString2, strOptString3, jSONObjectOptJSONObject, jSONObjectOptJSONObject2, jSONObjectOptJSONObject3, zOptBoolean, zOptBoolean2, zOptBoolean3, zOptBoolean4, zOptBoolean5), new ALambdaS915S0100000_31(iReturn, 35), AFLambdaS389S0000000_31.get$arr$(11));
                        return;
                    }
                    return;
                }
                iReturn.onRawSuccess(JsonDslUtilKt.jsonObj(JsonDslUtilKt.objto("code", -1)));
            }
        });
        arrayList.add(new AbstractC1501850p4m(providerFactory) { // from class: X.0qIO
            public final String a;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "closePanel";
            }

            @Override // X.AbstractC1501850p4m
            public final void LIZIZ(JSONObject params, C1501830p4k iReturn) {
                int i;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String containerID = params.optString("container_id");
                if (!TextUtils.isEmpty(containerID)) {
                    Intrinsics.checkNotNull(containerID);
                    Intrinsics.checkNotNullParameter(containerID, "containerID");
                    BulletUIContainerDialogFragment.Companion.getClass();
                    BulletUIContainerDialogFragment bulletUIContainerDialogFragmentLIZ = C1548770qIS.LIZ(containerID);
                    if (bulletUIContainerDialogFragmentLIZ != null) {
                        bulletUIContainerDialogFragmentLIZ.dismissForever();
                    }
                    i = 1;
                } else {
                    i = -1;
                }
                iReturn.onRawSuccess(JsonDslUtilKt.jsonObj(JsonDslUtilKt.objto("code", i)));
            }
        });
        return arrayList;
    }
}
