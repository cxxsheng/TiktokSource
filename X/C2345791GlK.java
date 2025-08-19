package X;

import android.content.Context;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GlK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345791GlK extends AbstractC624930OWi<JSONObject> implements InterfaceC624950OWk {
    public final /* synthetic */ C2260851DUi LIZ = new C2260851DUi("LiveGuide");

    @Override // X.InterfaceC624950OWk
    public final void logE(String str) {
        this.LIZ.logE(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    @Override // X.AbstractC624930OWi
    public final void LIZ(Context context, JSONObject jSONObject, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo) throws JSONException {
        List listEmptyList;
        Map<String, Object> mapLJIL;
        JSONObject jSONObject2 = jSONObject;
        if (context != null && jSONObject2 != null) {
            String strOptString = jSONObject2.optString("room_id");
            if (strOptString == null || strOptString.length() == 0) {
                this.LIZ.LIZ("room_id is null!");
            }
            String strOptString2 = jSONObject2.optString("schema");
            if (strOptString2 != null && strOptString2.length() != 0) {
                String strOptString3 = jSONObject2.optString("params_type");
                try {
                    JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("user_act_params");
                    listEmptyList = new ArrayList();
                    if (jSONArrayOptJSONArray != null) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            Object obj2 = jSONArrayOptJSONArray.get(i);
                            if (obj2 != null) {
                                listEmptyList.add(obj2);
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.eve.abi.liv216", "exe", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                    logE("fail to get param [user_act_params]");
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                try {
                    mapLJIL = C337620D5h.LJIL(JSONObjectProtectorUtils.getString(jSONObject2, "report_params"));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.eve.abi.liv216", "exe", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e2);
                }
                if (!(mapLJIL instanceof Map)) {
                    mapLJIL = null;
                }
                C621730OKa.LIZ(context, strOptString, null, strOptString2, strOptString3, listEmptyList, null, null, mapLJIL, 192);
                if (interfaceC2346711Gmo != null) {
                    interfaceC2346711Gmo.onSuccess();
                    return;
                }
                return;
            }
            logE("schema is null");
            if (interfaceC2346711Gmo != null) {
                interfaceC2346711Gmo.onFail(0, "schema is null");
                return;
            }
            return;
        }
        if (interfaceC2346711Gmo != null) {
            interfaceC2346711Gmo.onFail(0, "context or params is null");
        }
        logE("context or params is null");
    }
}
