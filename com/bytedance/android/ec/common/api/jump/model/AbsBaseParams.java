package com.bytedance.android.ec.common.api.jump.model;

import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class AbsBaseParams {
    public AbsBaseParams parent;

    public interface Factory {
        <T extends AbsBaseParams> T create(KClass<T> kClass);
    }

    public Map<String, String> chainParams() {
        return null;
    }

    public final AbsBaseParams getParent() {
        return this.parent;
    }

    public final JSONObject getAddToCartEntranceInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (AbsBaseParams absBaseParams = this; absBaseParams != null; absBaseParams = absBaseParams.parent) {
            if (absBaseParams instanceof IAddToCartEntranceInfo) {
                JSONObject jSONObjectAddToCartEntranceInfo = ((IAddToCartEntranceInfo) absBaseParams).addToCartEntranceInfo();
                Iterator<String> itKeys = jSONObjectAddToCartEntranceInfo.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!jSONObject.has(next)) {
                        try {
                            jSONObject.put(next, jSONObjectAddToCartEntranceInfo.opt(next));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.e.com.api.ju.mo.abs47", "gatcar1enti", "org/json/JSONException", ProfileManager.VERSION);
                            ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
                        }
                    }
                }
            }
        }
        return jSONObject;
    }

    public final Map<String, String> getChainParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AbsBaseParams absBaseParams = this; absBaseParams != null; absBaseParams = absBaseParams.parent) {
            Map<String, String> mapChainParams = absBaseParams.chainParams();
            if (mapChainParams != null) {
                for (Map.Entry<String, String> entry : mapChainParams.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!linkedHashMap.containsKey(key)) {
                        linkedHashMap.put(key, value);
                    }
                }
            }
        }
        if (!(!linkedHashMap.isEmpty())) {
            return null;
        }
        return linkedHashMap;
    }

    public final JSONObject getEntranceInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (AbsBaseParams absBaseParams = this; absBaseParams != null; absBaseParams = absBaseParams.parent) {
            if (absBaseParams instanceof IEntranceInfo) {
                JSONObject jSONObjectEntranceInfo = ((IEntranceInfo) absBaseParams).entranceInfo();
                Iterator<String> itKeys = jSONObjectEntranceInfo.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!jSONObject.has(next)) {
                        try {
                            jSONObject.put(next, jSONObjectEntranceInfo.opt(next));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.e.com.api.ju.mo.abs47", "genti", "org/json/JSONException", ProfileManager.VERSION);
                            ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
                        }
                    }
                }
            }
        }
        return jSONObject;
    }

    public final <T extends AbsBaseParams> T getParamsModel(KClass<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        for (T t2 = (T) this; t2 != null; t2 = (T) t2.parent) {
            if (Intrinsics.areEqual(modelClass, Reflection.getOrCreateKotlinClass(t2.getClass()))) {
                return t2;
            }
        }
        return null;
    }

    public final <T extends AbsBaseParams> T buildParams(KClass<T> modelClass, Factory factory) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(factory, "factory");
        T t2 = (T) factory.create(modelClass);
        t2.parent = this;
        return t2;
    }
}
