package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16yF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C20990016yF implements InterfaceC20945216r1 {
    public final InterfaceC20900816jr LIZ;

    public C20990016yF(C20952716sE c20952716sE) {
        this.LIZ = c20952716sE;
    }

    public static void LJI(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            jSONObject.put("device_radio", Float.valueOf(((Number) C671060QDt.LIZLLL.getValue(null, C671060QDt.LIZ[2])).floatValue()));
        }
    }

    @Override // X.InterfaceC20945216r1
    public final boolean LIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return ((ArrayList) C0Q75.LJFF.getValue(null, C0Q75.LIZ[4])).contains(tag);
    }

    public final void LJII(JSONObject jSONObject) throws JSONException {
        String strLLIFFJFJJ;
        InterfaceC20862716di interfaceC20862716diLJJZZIII;
        C20991216yR c20991216yRLJLJLJ;
        InterfaceC20992016yZ interfaceC20992016yZ = (InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class);
        if (jSONObject != null) {
            jSONObject.put("update_version_code", interfaceC20992016yZ.getUpdateVersionCode());
            jSONObject.put("version_code", interfaceC20992016yZ.getVersionCode());
            jSONObject.put(Constants.APP_ID, interfaceC20992016yZ.getAppId());
            InterfaceC20900816jr interfaceC20900816jr = this.LIZ;
            if (interfaceC20900816jr == null || (interfaceC20862716diLJJZZIII = interfaceC20900816jr.LJJZZIII()) == null || (c20991216yRLJLJLJ = interfaceC20862716diLJJZZIII.LJLJLJ()) == null || (strLLIFFJFJJ = c20991216yRLJLJLJ.LLIFFJFJJ()) == null) {
                strLLIFFJFJJ = "";
            }
            jSONObject.put("rtc_channel_id", strLLIFFJFJJ);
        }
    }

    @Override // X.InterfaceC20945216r1
    public final void LJFF(LiveTracingMonitorKt.EventModule module, String event, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(module, "module");
        if (!C0Q75.LIZ()) {
            return;
        }
        LJII(jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        LJI(jSONObject2);
        C21057917Ly.LIZ(this.LIZ, C20990116yG.LIZ(event, module, new HashMap(), 0, null, null, 0L, 120), new JSONObject(), jSONObject2, jSONObject);
    }

    @Override // X.InterfaceC20945216r1
    public final void LIZLLL(String event, LiveTracingMonitorKt.EventModule module, Map<String, Object> index, JSONObject jSONObject, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(index, "index");
        if (!C0Q75.LIZ()) {
            return;
        }
        LJII(jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        LJI(jSONObject2);
        C21057917Ly.LIZ(this.LIZ, C20990116yG.LIZ(event, module, index, 0, null, null, j, 56), new JSONObject(), jSONObject2, jSONObject);
    }

    @Override // X.InterfaceC20945216r1
    public final void LIZIZ(String event, LiveTracingMonitorKt.EventModule module, String str, Map<String, Object> index, JSONObject jSONObject, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(index, "index");
        if (!C0Q75.LIZ()) {
            return;
        }
        LJII(jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        LJI(jSONObject2);
        C21057917Ly.LIZ(this.LIZ, C20990116yG.LIZ(event, module, index, 0, null, str, j, 24), new JSONObject(), jSONObject2, jSONObject);
    }

    @Override // X.InterfaceC20945216r1
    public final void LJ(String event, LiveTracingMonitorKt.EventModule module, int i, String str, Map<String, Object> index, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(index, "index");
        if (!C0Q75.LIZ()) {
            return;
        }
        LJII(jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        LJI(jSONObject2);
        C21057917Ly.LIZ(this.LIZ, C20990116yG.LIZ(event, module, index, i, str, null, 0L, 96), new JSONObject(), jSONObject2, jSONObject);
    }

    @Override // X.InterfaceC20945216r1
    public final void LIZJ(String event, LiveTracingMonitorKt.EventModule module, int i, String str, Map<String, Object> index, JSONObject extra, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(index, "index");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!C0Q75.LIZ()) {
            return;
        }
        LJII(extra);
        LJI(jSONObject2);
        C21057917Ly.LIZ(this.LIZ, C20990116yG.LIZ(event, module, index, i, str, null, 0L, 96), jSONObject, jSONObject2, extra);
    }
}
