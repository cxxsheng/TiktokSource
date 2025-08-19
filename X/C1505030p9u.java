package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.annotation.XBridgeMethodName;
import com.bytedance.ies.xbridge.api.INameSpaceProvider;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0p9u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505030p9u extends AbstractC1504990p9q {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) throws SecurityException {
        String nameSpace;
        Field[] declaredFields;
        INameSpaceProvider iNameSpaceProvider;
        InterfaceC1505000p9r params = (InterfaceC1505000p9r) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String method = params.getMethod();
        if (method != null && method.length() != 0) {
            String method2 = params.getMethod();
            XContextProviderFactory contextProviderFactory = getContextProviderFactory();
            if (contextProviderFactory == null || (iNameSpaceProvider = (INameSpaceProvider) contextProviderFactory.provideInstance(INameSpaceProvider.class)) == null || (nameSpace = iNameSpaceProvider.getNameSpace()) == null) {
                nameSpace = "DEFAULT";
            }
            Map<String, Class<? extends XBridgeMethod>> methodList = XBridge.INSTANCE.getMethodList(type, nameSpace);
            Map<String, Class<? extends IDLXBridgeMethod>> iDLMethodList = XBridge.getIDLMethodList(type, nameSpace);
            if (iDLMethodList != null && iDLMethodList.containsKey(method2)) {
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1505020p9t.class));
                InterfaceC1505020p9t interfaceC1505020p9t = (InterfaceC1505020p9t) xBaseModelCreateXModel;
                interfaceC1505020p9t.setAvailable(Boolean.TRUE);
                Class<? extends IDLXBridgeMethod> cls = iDLMethodList.get(method2);
                if (cls != null) {
                    try {
                        declaredFields = cls.newInstance().getClass().getSuperclass().getDeclaredFields();
                        Intrinsics.checkNotNullExpressionValue(declaredFields, "clazz.declaredFields");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.xb.fra1.idl3.xca", "h", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    for (Field field : declaredFields) {
                        if (field.isAnnotationPresent(XBridgeMethodName.class)) {
                            field.setAccessible(true);
                            if (field.isAnnotationPresent(XBridgeMethodName.class)) {
                                XBridgeMethodName xBridgeMethodName = (XBridgeMethodName) field.getAnnotation(XBridgeMethodName.class);
                                interfaceC1505020p9t.setParams(ArraysKt___ArraysJvmKt.asList(xBridgeMethodName.params()));
                                interfaceC1505020p9t.setResults(ArraysKt___ArraysJvmKt.asList(xBridgeMethodName.results()));
                            }
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (methodList != null) {
                XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1505020p9t.class));
                InterfaceC1505020p9t interfaceC1505020p9t2 = (InterfaceC1505020p9t) xBaseModelCreateXModel2;
                interfaceC1505020p9t2.setAvailable(Boolean.valueOf(methodList.containsKey(method2)));
                Class<? extends XBridgeMethod> cls2 = methodList.get(method2);
                if (cls2 != null) {
                    Class<? extends com.bytedance.ies.xbridge.model.params.XBaseParamModel> clsProvideParamModel = cls2.newInstance().provideParamModel();
                    if (clsProvideParamModel != null) {
                        interfaceC1505020p9t2.setParams(clsProvideParamModel.newInstance().provideParamList());
                    }
                    Class<? extends com.bytedance.ies.xbridge.model.results.XBaseResultModel> clsProvideResultModel = cls2.newInstance().provideResultModel();
                    if (clsProvideResultModel != null) {
                        interfaceC1505020p9t2.setResults(clsProvideResultModel.newInstance().provideResultList());
                    }
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                return;
            }
            XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1505020p9t.class));
            ((InterfaceC1505020p9t) xBaseModelCreateXModel3).setAvailable(Boolean.FALSE);
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel3, null, 2, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
    }
}
