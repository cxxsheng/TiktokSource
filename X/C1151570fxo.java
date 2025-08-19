package X;

import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fxo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1151570fxo extends AbstractC1152060fyb {
    public static final Map<String, String[]> b = MapsKt__MapsKt.mapOf(TuplesKt.to("camera", new String[]{"android.permission.CAMERA"}), TuplesKt.to("calendar", new String[]{"android.permission.WRITE_CALENDAR"}), TuplesKt.to("location", new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}), TuplesKt.to("activity_recognition", new String[]{"android.permission.ACTIVITY_RECOGNITION"}));
    public final String a = "luckycatApplyPermission";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // X.AbstractC1151130fx6
    public final void LIZ(XReadableMap xReadableMap, final C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
        String[] strArr;
        String strOptString = XCollectionsKt.optString(xReadableMap, "permission", "");
        if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
            Map<String, String[]> map = b;
            if (map.containsKey(strOptString)) {
                strArr = map.get(strOptString);
            } else {
                strArr = new String[]{strOptString};
            }
            if (LuckyCatConfigManager.getInstance().hasPermissions(getCurActivity(), strArr)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", "permitted");
                c1151110fx4.LIZ(1, jSONObject, "");
                return;
            }
            LuckyCatConfigManager.getInstance().requestPermissions(getCurActivity(), strArr, new InterfaceC1550930qLw() { // from class: X.0fxq
                @Override // X.InterfaceC1550930qLw
                public final void onGranted() throws JSONException {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", "permitted");
                    c1151110fx4.LIZ(1, jSONObject2, "");
                }

                @Override // X.InterfaceC1550930qLw
                public final void onDenied(String str) throws JSONException {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", "denied");
                    c1151110fx4.LIZ(0, jSONObject2, "");
                }
            });
            return;
        }
        c1151110fx4.LIZ(0, new JSONObject(), "permission is null");
    }
}
