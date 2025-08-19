package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0fwg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1150870fwg extends AbstractC1152060fyb {
    public abstract boolean LJ(Context context, InterfaceC1151290fxM interfaceC1151290fxM, JSONObject jSONObject);

    @Override // X.AbstractC1151130fx6
    public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
        InterfaceC1151290fxM interfaceC1151290fxMLIZJ = LIZJ();
        Activity curActivity = getCurActivity();
        if (curActivity == null) {
            c1151110fx4.LIZ(0, new JSONObject(), "");
            return;
        }
        if (interfaceC1151290fxMLIZJ != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMap));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.LuckyCatJsAppDownloadXBridgeKt", "wrapData", "java/lang/Throwable", ProfileManager.VERSION);
                th.getMessage();
            }
            if (LJ(curActivity, interfaceC1151290fxMLIZJ, jSONObject)) {
                c1151110fx4.LIZ(1, new JSONObject(), "");
                return;
            } else {
                c1151110fx4.LIZ(0, new JSONObject(), "");
                return;
            }
        }
        c1151110fx4.LIZ(0, new JSONObject(), "");
    }
}
