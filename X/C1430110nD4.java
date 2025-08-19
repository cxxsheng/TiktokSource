package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nD4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430110nD4 extends MethodFinder {
    public final ContextProviderFactory LIZ;
    public XContextProviderFactory LIZIZ;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final String getPrefix() {
        return "xbridge2";
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final void release() {
        super.release();
        XContextProviderFactory xContextProviderFactory = this.LIZIZ;
        if (xContextProviderFactory != null) {
            xContextProviderFactory.removeAll();
        }
        this.LIZIZ = null;
    }

    public C1430110nD4(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        this.LIZ = providerFactory;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final IDLXBridgeMethod loadMethod(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        try {
            Class<?> clsFindCreatorClass = findCreatorClass(methodName);
            if (clsFindCreatorClass == null) {
                return null;
            }
            Method declaredMethod = clsFindCreatorClass.getDeclaredMethod("create", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type com.bytedance.ies.xbridge.IDLXBridgeMethod");
            com.bytedance.ies.xbridge.IDLXBridgeMethod iDLXBridgeMethod = (com.bytedance.ies.xbridge.IDLXBridgeMethod) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            if (iDLXBridgeMethod instanceof StatefulMethod) {
                if (IConditionCallKt.enableXBridgeContextLeakFix()) {
                    if (this.LIZIZ == null) {
                        this.LIZIZ = C1519620pXR.LIZIZ(this.LIZ);
                    }
                    iDLXBridgeMethod.setProviderFactory(this.LIZIZ);
                } else {
                    iDLXBridgeMethod.setProviderFactory(C1519620pXR.LIZIZ(this.LIZ));
                }
            } else {
                iDLXBridgeMethod.setProviderFactory(new XContextProviderFactory());
            }
            return IDLBridgeTransformer.INSTANCE.xbridge2ToXBridge3(iDLXBridgeMethod);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ba.br.xbr20", "lomet", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
