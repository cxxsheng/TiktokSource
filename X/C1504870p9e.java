package X;

import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.INameSpaceProvider;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0p9e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1504870p9e extends AbstractC1504890p9g {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
        String nameSpace;
        INameSpaceProvider iNameSpaceProvider;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC1504880p9f interfaceC1504880p9f = (InterfaceC1504880p9f) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1504880p9f.class));
        XContextProviderFactory contextProviderFactory = getContextProviderFactory();
        if (contextProviderFactory == null || (iNameSpaceProvider = (INameSpaceProvider) contextProviderFactory.provideInstance(INameSpaceProvider.class)) == null || (nameSpace = iNameSpaceProvider.getNameSpace()) == null) {
            nameSpace = "DEFAULT";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Class<? extends XBridgeMethod>> methodList = XBridge.INSTANCE.getMethodList(type, nameSpace);
        if (methodList != null) {
            for (Map.Entry<String, Class<? extends XBridgeMethod>> entry : methodList.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue().newInstance().getAccess().getValue();
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1504900p9h.class));
                ((InterfaceC1504900p9h) xBaseModelCreateXModel).setAuthType(value);
                linkedHashMap.put(key, xBaseModelCreateXModel);
            }
        }
        Map<String, Class<? extends IDLXBridgeMethod>> iDLMethodList = XBridge.getIDLMethodList(type, nameSpace);
        if (iDLMethodList != null) {
            for (Map.Entry<String, Class<? extends IDLXBridgeMethod>> entry2 : iDLMethodList.entrySet()) {
                String key2 = entry2.getKey();
                String value2 = entry2.getValue().newInstance().getAccess().getValue();
                XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1504900p9h.class));
                ((InterfaceC1504900p9h) xBaseModelCreateXModel2).setAuthType(value2);
                linkedHashMap.put(key2, xBaseModelCreateXModel2);
            }
        }
        interfaceC1504880p9f.setMethodList(linkedHashMap);
        CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1504880p9f, null, 2, null);
    }
}
