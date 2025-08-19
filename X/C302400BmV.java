package X;

import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0BmV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302400BmV extends BaseStatefulMethod<JSONObject, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext context) {
        JSONObject jSONObject2;
        JSONObject msg = jSONObject;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(context, "context");
        String strOptString = msg.optString("type");
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != -1157320344) {
                if (iHashCode != -672946791) {
                    if (iHashCode == 772280203 && strOptString.equals("take_off_pix_prop")) {
                        RxBus.LIZJ().LIZ(new Object() { // from class: X.0BmY
                        });
                        finishWithSuccess();
                        return;
                    }
                } else if (strOptString.equals("start_random_link")) {
                    if (msg.has("args") && (jSONObject2 = JSONObjectProtectorUtils.getJSONObject(msg, "args")) != null) {
                        RxBus.LIZJ().LIZ(new C302410BmW(jSONObject2.optBoolean("is_pix_activity", false)));
                        finishWithSuccess();
                        return;
                    } else {
                        finishWithFailure();
                        return;
                    }
                }
            } else if (strOptString.equals("open_pix_activity_h5")) {
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PIX_ACTIVITY_H5_OPENED;
                Boolean bool = Boolean.TRUE;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, bool);
                finishWithSuccess();
                return;
            }
        }
        finishWithFailure();
    }
}
