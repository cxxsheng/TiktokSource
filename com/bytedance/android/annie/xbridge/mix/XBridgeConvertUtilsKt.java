package com.bytedance.android.annie.xbridge.mix;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class XBridgeConvertUtilsKt {
    public static final IJavaMethod2Annie getIJavaMethodToXBridge(final String methodName, final IJavaMethod methodInstance, final ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(methodInstance, "methodInstance");
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return new IJavaMethod2Annie(methodName, methodInstance, contextProviderFactory) { // from class: X.0hmo
            public final String c;
            public final /* synthetic */ IJavaMethod d;

            @Override // com.bytedance.android.annie.xbridge.mix.IJavaMethod2Annie, com.bytedance.android.annie.xbridge.mix.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.c;
            }

            @Override // com.bytedance.android.annie.xbridge.mix.IJavaMethod2Annie
            public final IJavaMethod createIJavaMethod(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                this.d = methodInstance;
                this.c = methodName;
            }
        };
    }

    public static final IStatefulToXBridge getJSB2ToXBridge(final String methodName, final BaseStatefulMethod<?, ?> methodInstance, final ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(methodInstance, "methodInstance");
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return new IStatefulToXBridge(methodName, contextProviderFactory) { // from class: X.0nBc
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

    public static final IStatelessToXBridge getJSB2ToXBridge(final String methodName, final BaseStatelessMethod<?, ?> methodInstance, final ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(methodInstance, "methodInstance");
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return new IStatelessToXBridge(methodName, contextProviderFactory) { // from class: X.0nBb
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
