package X;

import O.O;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.sdk.xbridge.cn.runtime.model.SettingKeyEntry;
import com.bytedance.sdk.xbridge.cn.runtime.model.SettingValueEntry;
import com.bytedance.sdk.xbridge.cn.runtime.model.SettingValueType;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.02Y2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02Y2 extends AbstractC534801vz {
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return true;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final /* bridge */ /* synthetic */ void handle(IBDXBridgeContext iBDXBridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock completionBlock) {
        LIZIZ(iBDXBridgeContext, (InterfaceC534401vv) xBaseParamModel, completionBlock);
    }

    public static void LIZ(IBDXBridgeContext bridgeContext, InterfaceC534401vv params, CompletionBlock callback) {
        List<SettingValueEntry> settings;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<C02K7> keys = params.getKeys();
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (C02K7 c02k7 : keys) {
            String key = c02k7.getKey();
            c02k7.getBiz();
            C02Y3 c02y3 = SettingValueType.Companion;
            String type = c02k7.getType();
            c02y3.getClass();
            SettingValueType settingValueTypeLIZ = C02Y3.LIZ(type);
            if (key.length() > 0 && settingValueTypeLIZ != SettingValueType.UNSUPPORTED) {
                arrayList.add(new SettingKeyEntry(key, settingValueTypeLIZ));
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
        IHostContextDepend hostContextDepend = XBaseRuntime.INSTANCE.getHostContextDepend();
        if (hostContextDepend != null && (settings = hostContextDepend.getSettings(arrayList)) != null) {
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC534501vw.class));
            InterfaceC534501vw interfaceC534501vw = (InterfaceC534501vw) xBaseModelCreateXModel;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (SettingValueEntry settingValueEntry : settings) {
                linkedHashMap.put(settingValueEntry.LIZ, settingValueEntry.LIZIZ);
            }
            interfaceC534501vw.setSettings(linkedHashMap);
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "getSettings not implemented in host", null, 4, null);
    }

    public static void LIZIZ(IBDXBridgeContext iBDXBridgeContext, InterfaceC534401vv interfaceC534401vv, CompletionBlock completionBlock) {
        if (!OptSettingManager.autoAnalysisChangedConfig()) {
            LIZ(iBDXBridgeContext, interfaceC534401vv, completionBlock);
            return;
        }
        List<C02K7> keys = interfaceC534401vv.getKeys();
        if (!keys.isEmpty()) {
            C02K7 c02k7 = keys.get(0);
            try {
                if (JSONObjectProtectorUtils.getInt(new JSONObject(c02k7.getBiz()), "type") == 0) {
                    System.out.println(O.C("Django >> [3.0: XGetSettingsMethod]: ", c02k7.getKey(), " ", c02k7.getBiz()));
                    InterfaceC534501vw interfaceC534501vw = (InterfaceC534501vw) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC534501vw.class);
                    HashMap map = new HashMap();
                    interfaceC534501vw.setSettings(map);
                    Object valueByKey = ConfigCenter.getInstance().getValueByKey(c02k7.getKey(), false);
                    if (valueByKey instanceof JsonObject) {
                        valueByKey = FastJSONObject.LIZIZ((JsonObject) valueByKey);
                    } else if (valueByKey instanceof JsonArray) {
                        valueByKey = new JSONArray(valueByKey.toString());
                    }
                    Object obj = new Object();
                    Object hostSettings = OptSettingManager.getHostSettings(c02k7.getKey(), valueByKey, obj);
                    if (hostSettings != obj) {
                        map.put(c02k7.getKey(), hostSettings);
                    }
                    completionBlock.onSuccess(interfaceC534501vw, "analysis changed config");
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.inf7.xge1", "com_bytedance_sdk_xbridge_cn_info_XGetSettingsMethod_com_bytedance_android_ec_hybrid_opt_AnalysisChangedSettings_handle", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        LIZ(iBDXBridgeContext, interfaceC534401vv, completionBlock);
    }
}
