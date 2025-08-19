package X;

import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.base.runtime.model.SettingValueType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0cTA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017250cTA extends AbstractC1014660cOz {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        XBaseRuntime instance;
        IHostContextDepend iHostContextDepend;
        List<C648402Yd> settings;
        InterfaceC1014650cOy params = (InterfaceC1014650cOy) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        List<InterfaceC1013070cMQ> keys = params.getKeys();
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC1013070cMQ interfaceC1013070cMQ : keys) {
            String key = interfaceC1013070cMQ.getKey();
            interfaceC1013070cMQ.getBiz();
            C648202Yb c648202Yb = SettingValueType.Companion;
            String type2 = interfaceC1013070cMQ.getType();
            c648202Yb.getClass();
            SettingValueType settingValueTypeLIZ = C648202Yb.LIZ(type2);
            if (key.length() > 0 && settingValueTypeLIZ != SettingValueType.UNSUPPORTED) {
                arrayList.add(new C648302Yc(key, settingValueTypeLIZ));
                linkedHashSet.add(key);
            }
        }
        if (arrayList.isEmpty()) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "empty key or unsupported key type in params", null, 4, null);
            return;
        }
        if (linkedHashSet.size() < arrayList.size()) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "duplicate keys in params", null, 4, null);
            return;
        }
        XBaseRuntime xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class);
        if (((xBaseRuntime != null && (iHostContextDepend = xBaseRuntime.LJ) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostContextDepend = instance.LJ) != null)) && (settings = iHostContextDepend.getSettings(arrayList)) != null) {
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1014630cOw.class));
            InterfaceC1014630cOw interfaceC1014630cOw = (InterfaceC1014630cOw) xBaseModelCreateXModel;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (C648402Yd c648402Yd : settings) {
                linkedHashMap.put(c648402Yd.LIZ, c648402Yd.LIZIZ);
            }
            interfaceC1014630cOw.setSettings(linkedHashMap);
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "getSettings not implemented in host", null, 4, null);
    }
}
