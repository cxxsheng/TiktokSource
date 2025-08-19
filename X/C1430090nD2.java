package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nD2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430090nD2 extends MethodFinder {
    public final ContextProviderFactory LIZ;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final String getPrefix() {
        return "bullet";
    }

    public C1430090nD2(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.LIZ = contextProviderFactory;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final IDLXBridgeMethod loadMethod(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        try {
            Class<?> clsFindCreatorClass = findCreatorClass(methodName);
            if (clsFindCreatorClass == null) {
                return null;
            }
            Method declaredMethod = clsFindCreatorClass.getDeclaredMethod("create", ContextProviderFactory.class);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{this.LIZ});
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod");
            BridgeMethod bridgeMethod = (BridgeMethod) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            if (!(bridgeMethod instanceof StatefulMethod)) {
                bridgeMethod.setContextProviderFactory(new ContextProviderFactory());
            }
            return IDLBridgeTransformer.INSTANCE.bulletBridge2IDLXBridgeMethod(bridgeMethod);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ba.br.bul55", "lomet", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
