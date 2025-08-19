package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeMethodName;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.service.BridgeLoader;
import java.lang.reflect.Field;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0pA4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505130pA4 extends AbstractC1505110pA2 {
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) throws SecurityException {
        IDLXBridgeMethod iDLXBridgeMethodFindMethod;
        Class<? super Object> superclass;
        Field[] declaredFields;
        InterfaceC1505120pA3 params = (InterfaceC1505120pA3) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String method = params.getMethod();
        if (method != null && method.length() != 0) {
            String method2 = params.getMethod();
            BridgeLoader bridgeLoader = (BridgeLoader) bridgeContext.getService(BridgeLoader.class);
            if (bridgeLoader != null) {
                iDLXBridgeMethodFindMethod = bridgeLoader.findMethod(bridgeContext.getBridgeCall().getNamespace(), method2);
            } else {
                iDLXBridgeMethodFindMethod = null;
            }
            if (iDLXBridgeMethodFindMethod != null) {
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1505140pA5.class));
                InterfaceC1505140pA5 interfaceC1505140pA5 = (InterfaceC1505140pA5) xBaseModelCreateXModel;
                interfaceC1505140pA5.setAvailable(Boolean.TRUE);
                try {
                    superclass = iDLXBridgeMethodFindMethod.getClass().newInstance().getClass().getSuperclass();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.fra1.xca", "h", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (superclass != null && (declaredFields = superclass.getDeclaredFields()) != null) {
                    for (Field field : declaredFields) {
                        if (field.isAnnotationPresent(XBridgeMethodName.class)) {
                            field.setAccessible(true);
                            if (field.isAnnotationPresent(XBridgeMethodName.class)) {
                                XBridgeMethodName xBridgeMethodName = (XBridgeMethodName) field.getAnnotation(XBridgeMethodName.class);
                                interfaceC1505140pA5.setParams(ArraysKt___ArraysJvmKt.asList(xBridgeMethodName.params()));
                                interfaceC1505140pA5.setResults(ArraysKt___ArraysJvmKt.asList(xBridgeMethodName.results()));
                            }
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1505140pA5.class));
            ((InterfaceC1505140pA5) xBaseModelCreateXModel2).setAvailable(Boolean.FALSE);
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
    }
}
