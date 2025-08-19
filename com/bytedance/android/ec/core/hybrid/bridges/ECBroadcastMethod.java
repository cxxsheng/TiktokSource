package com.bytedance.android.ec.core.hybrid.bridges;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.hybrid.events.DidApplyCouponEvent;
import com.bytedance.android.ec.core.hybrid.events.ECBroadcastEvent;
import com.bytedance.android.ec.core.hybrid.events.NotifyCouponStateEvent;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECBroadcastMethod extends ECBaseBridgeMethod {
    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return "ecBroadcast";
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    static {
        new Object() { // from class: X.0CPV
        };
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("eventName");
        Intrinsics.checkNotNull(strOptString);
        if (!(!StringsKt__StringsKt.isBlank(strOptString))) {
            strOptString = null;
        }
        if (strOptString != null) {
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                iReturn.onFailed(0, "no data found");
                return;
            }
            EventBus.getDefault().post(new ECBroadcastEvent(strOptString, jSONObjectOptJSONObject));
            int iHashCode = strOptString.hashCode();
            if (iHashCode != -1034470971) {
                if (iHashCode != -654096686) {
                    if (iHashCode == -396285131 && strOptString.equals("didApplyCoupon")) {
                        EventBus.getDefault().post(new DidApplyCouponEvent(jSONObjectOptJSONObject));
                    }
                } else if (strOptString.equals("closeHalfSku")) {
                    ECHybridExtensionsKt.LIZIZ(AFLambdaS303S0000000_7.get$arr$(148));
                }
            } else if (strOptString.equals("moveToState")) {
                EventBus eventBus = EventBus.getDefault();
                String strOptString2 = jSONObjectOptJSONObject.optString("state");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                int iOptInt = jSONObjectOptJSONObject.optInt("num");
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("isD3");
                String strOptString3 = jSONObjectOptJSONObject.optString("couponShowType");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                eventBus.post(new NotifyCouponStateEvent(strOptString2, iOptInt, zOptBoolean, strOptString3, jSONObjectOptJSONObject.optBoolean("animate"), jSONObjectOptJSONObject.optBoolean("useNative"), jSONObjectOptJSONObject.optJSONObject("logData")));
            }
            iReturn.onSuccess(null);
            return;
        }
        iReturn.onFailed(0, "no event name found");
    }
}
