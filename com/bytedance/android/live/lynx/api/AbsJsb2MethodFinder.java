package com.bytedance.android.live.lynx.api;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;

/* loaded from: classes25.dex */
public abstract class AbsJsb2MethodFinder extends MethodFinder {
    public abstract void registerMethod(String str, IJavaMethod iJavaMethod, ContextProviderFactory contextProviderFactory);

    public abstract void registerMethod(String str, BaseStatefulMethod.Provider provider, ContextProviderFactory contextProviderFactory);

    public abstract <P, R> void registerMethod(String str, BaseStatelessMethod<P, R> baseStatelessMethod, ContextProviderFactory contextProviderFactory);

    public static /* synthetic */ void registerMethod$default(AbsJsb2MethodFinder absJsb2MethodFinder, String str, BaseStatefulMethod.Provider provider, ContextProviderFactory contextProviderFactory, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                contextProviderFactory = null;
            }
            absJsb2MethodFinder.registerMethod(str, provider, contextProviderFactory);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerMethod");
    }

    public static /* synthetic */ void registerMethod$default(AbsJsb2MethodFinder absJsb2MethodFinder, String str, BaseStatelessMethod baseStatelessMethod, ContextProviderFactory contextProviderFactory, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                contextProviderFactory = null;
            }
            absJsb2MethodFinder.registerMethod(str, baseStatelessMethod, contextProviderFactory);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerMethod");
    }
}
