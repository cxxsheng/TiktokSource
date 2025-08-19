package com.bytedance.android.btm.impl.event;

import X.C1414320mnb;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.depend.ISettingDepend;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.util.LazySet;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class EventParamConfigSetting {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final LazySet LIZIZ;
    public static final EventParamConfigSetting LIZJ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(EventParamConfigSetting.class), "model", "getModel()Lcom/bytedance/android/btm/impl/event/EventParamModel;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZJ = new EventParamConfigSetting();
        LIZIZ = new LazySet(AFLambdaS348S0000000_50.get$arr$(BuildConfig.VERSION_CODE));
    }

    public static C1414320mnb LIZ() {
        String setting;
        JSONObject jSONObject;
        C1414320mnb c1414320mnb = new C1414320mnb(0);
        ISettingDepend clientDataTrackerConfig = BtmHostDependManager.INSTANCE.getClientDataTrackerConfig();
        if (clientDataTrackerConfig != null && (setting = clientDataTrackerConfig.getSetting()) != null) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(setting).optJSONObject("offline_event_params_config");
                if (jSONObjectOptJSONObject != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("offline_event_list");
                    int iOptInt = jSONObjectOptJSONObject.optInt("switch", 0);
                    if (jSONObjectOptJSONObject2 != null) {
                        jSONObject = jSONObjectOptJSONObject2;
                    } else {
                        jSONObject = new JSONObject();
                    }
                    EventParamConfigSetting eventParamConfigSetting = LIZJ;
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("offline_feature_allowlist");
                    eventParamConfigSetting.getClass();
                    return new C1414320mnb(iOptInt, jSONObject, LIZIZ(jSONObjectOptJSONObject3), ((LinkedHashMap) LIZIZ(jSONObjectOptJSONObject2)).keySet());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bt.im.ev.EventParamConfigSetting", "parseInternal", "java/lang/Exception", ProfileManager.VERSION);
                IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1005, setting, null, null, false, 28, null);
                return c1414320mnb;
            }
        }
        return c1414320mnb;
    }

    public static Map LIZIZ(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONObject == null) {
            return linkedHashMap;
        }
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "obj.keys()");
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            String value = jSONObject.optString(key);
            Intrinsics.checkExpressionValueIsNotNull(value, "value");
            if (value.length() > 0) {
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                linkedHashMap.put(key, value);
            }
        }
        return linkedHashMap;
    }
}
