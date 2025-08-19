package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybridSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NHQ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NHQ extends MethodFinder {
    public final XContextProviderFactory LIZ = new XContextProviderFactory();

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final String getPrefix() {
        return "xbridge2";
    }

    static {
        new Object() { // from class: X.0NC8
        };
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final void release() {
        super.release();
        if (ECHybridSettings.LIZ()) {
            this.LIZ.removeAll();
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final IDLXBridgeMethod loadMethod(String methodName) {
        Class<?> clsFindCreatorClass;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        try {
            clsFindCreatorClass = findCreatorClass(methodName);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.car.br.ecx1", "lomet", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (clsFindCreatorClass == null) {
            return null;
        }
        Method declaredMethod = clsFindCreatorClass.getDeclaredMethod("create", new Class[0]);
        declaredMethod.setAccessible(true);
        com.bytedance.ies.xbridge.IDLXBridgeMethod iDLXBridgeMethod = (com.bytedance.ies.xbridge.IDLXBridgeMethod) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
        if (iDLXBridgeMethod != null) {
            iDLXBridgeMethod.setProviderFactory(this.LIZ);
            return new C1505680pAx(iDLXBridgeMethod);
        }
        return null;
    }
}
