package com.bytedance.android.annie.xbridge.mix;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class JSB2ConvertUtilsKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> JSONObject LIZ(T t2) throws JSONException {
        if (t2 != 0 && (t2 instanceof JSONObject)) {
            try {
                ((JSONObject) t2).put("code", 1);
                return (JSONObject) t2;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.xb.mix1.jsb15", "gsures1j", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static final IStatefulToXBridge getStatefulMethodV2(final BaseStatefulMethod<?, ?> method, final String methodName, final ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return new IStatefulToXBridge(methodName, contextProviderFactory) { // from class: X.0nBZ
            public final String a;

            @Override // com.bytedance.android.annie.xbridge.mix.IStatefulToXBridge, com.bytedance.android.annie.xbridge.mix.BaseA2BBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.android.annie.xbridge.mix.IStatefulToXBridge
            public final BaseStatefulMethod<?, ?> createStatefulMethod(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                return this.b;
            }

            {
                super(contextProviderFactory);
                this.a = methodName;
            }
        };
    }

    public static final IStatelessToXBridge getStatelessMethodV2(final BaseStatelessMethod<?, ?> method, final String methodName, final ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return new IStatelessToXBridge(methodName, contextProviderFactory) { // from class: X.0nBa
            public final String d;

            @Override // com.bytedance.android.annie.xbridge.mix.IStatelessToXBridge, com.bytedance.android.annie.xbridge.mix.BaseA2BBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.d;
            }

            @Override // com.bytedance.android.annie.xbridge.mix.IStatelessToXBridge
            public final BaseStatelessMethod<?, ?> LIZ(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                return this.e;
            }

            {
                super(contextProviderFactory);
                this.d = methodName;
            }
        };
    }
}
