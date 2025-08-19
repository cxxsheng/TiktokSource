package X;

import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.07qw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2032307qw {
    @JvmStatic
    public static final void LIZ(String state, Map<String, ? extends Object> map) throws JSONException {
        Intrinsics.checkNotNullParameter(state, "state");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("state", state);
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            jSONObject.put((String) entry2.getKey(), entry2.getValue());
        }
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Json("ad_show_seconds_track", jSONObject);
        }
    }
}
