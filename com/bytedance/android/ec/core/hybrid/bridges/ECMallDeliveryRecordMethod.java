package com.bytedance.android.ec.core.hybrid.bridges;

import X.InterfaceC528500KhJ;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class ECMallDeliveryRecordMethod extends ECBaseBridgeMethod {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(210));

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return "mall.deliveryRecord";
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final InterfaceC528500KhJ LIZ() {
        return (InterfaceC528500KhJ) this.a.getValue();
    }

    public static void LIZIZ(ECBaseBridgeMethod.IReturn iReturn, Map map) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject2.putOpt((String) entry.getKey(), entry.getValue());
                }
            }
            jSONObject.putOpt("deliveryInfo", jSONObject2);
            iReturn.onRawSuccess(jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.bri.ecm61", "osu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
        Boolean bool;
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("actionType");
        String strOptString2 = params.optString("sessionID");
        Intrinsics.checkNotNull(strOptString);
        boolean zBooleanValue = false;
        if (strOptString.length() != 0) {
            Intrinsics.checkNotNull(strOptString2);
            if (strOptString2.length() != 0) {
                JSONObject jSONObjectOptJSONObject = params.optJSONObject("deliveryRecord");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        linkedHashMap.put(next, jSONObjectOptJSONObject.opt(next));
                    }
                }
                Map<String, Object> mapLIZLLL = null;
                switch (strOptString.hashCode()) {
                    case -235365105:
                        if (strOptString.equals("publish")) {
                            Object obj = params.get("isSuccess");
                            if (obj instanceof Boolean) {
                                bool = (Boolean) obj;
                            } else {
                                bool = null;
                            }
                            InterfaceC528500KhJ interfaceC528500KhJLIZ = LIZ();
                            if (interfaceC528500KhJLIZ != null) {
                                if (bool != null) {
                                    zBooleanValue = bool.booleanValue();
                                }
                                interfaceC528500KhJLIZ.LIZIZ(strOptString2, linkedHashMap, zBooleanValue);
                            }
                            InterfaceC528500KhJ interfaceC528500KhJLIZ2 = LIZ();
                            if (interfaceC528500KhJLIZ2 != null) {
                                mapLIZLLL = interfaceC528500KhJLIZ2.LIZLLL(strOptString2);
                            }
                            LIZIZ(iReturn, mapLIZLLL);
                            return;
                        }
                        break;
                    case 96417:
                        if (strOptString.equals("add")) {
                            InterfaceC528500KhJ interfaceC528500KhJLIZ3 = LIZ();
                            if (interfaceC528500KhJLIZ3 != null) {
                                interfaceC528500KhJLIZ3.LIZ(strOptString2, linkedHashMap);
                            }
                            InterfaceC528500KhJ interfaceC528500KhJLIZ4 = LIZ();
                            if (interfaceC528500KhJLIZ4 != null) {
                                mapLIZLLL = interfaceC528500KhJLIZ4.LIZLLL(strOptString2);
                            }
                            LIZIZ(iReturn, mapLIZLLL);
                            return;
                        }
                        break;
                    case 102230:
                        if (strOptString.equals(FetchV3Method.METHOD_GET)) {
                            InterfaceC528500KhJ interfaceC528500KhJLIZ5 = LIZ();
                            if (interfaceC528500KhJLIZ5 != null) {
                                mapLIZLLL = interfaceC528500KhJLIZ5.LIZLLL(strOptString2);
                            }
                            LIZIZ(iReturn, mapLIZLLL);
                            return;
                        }
                        break;
                    case 1919834714:
                        if (strOptString.equals("publishTTI")) {
                            InterfaceC528500KhJ interfaceC528500KhJLIZ6 = LIZ();
                            if (interfaceC528500KhJLIZ6 != null) {
                                interfaceC528500KhJLIZ6.LIZJ(strOptString2, linkedHashMap);
                            }
                            InterfaceC528500KhJ interfaceC528500KhJLIZ7 = LIZ();
                            if (interfaceC528500KhJLIZ7 != null) {
                                mapLIZLLL = interfaceC528500KhJLIZ7.LIZLLL(strOptString2);
                            }
                            LIZIZ(iReturn, mapLIZLLL);
                            return;
                        }
                        break;
                }
                iReturn.onFailed(0, "actionType is error");
                return;
            }
        }
        iReturn.onFailed(0, "actionType or sessionId is null");
    }
}
