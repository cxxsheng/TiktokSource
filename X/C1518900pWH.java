package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeCall;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pWH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1518900pWH {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(PlatformType platformType) {
        int i = C1152910fzy.LIZ[platformType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return "worker";
                }
                throw new NoWhenBranchMatchedException();
            }
            return "webview";
        }
        return "lynx";
    }

    public static String LIZJ(String str) {
        try {
            Uri uri = Uri.parse(str);
            if (!uri.isHierarchical()) {
                return str;
            }
            String string = uri.buildUpon().clearQuery().build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "newUri.toString()");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.mon.xbr18", "remq", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    public static void LIZIZ(JSONObject jSONObject, BaseBridgeCall baseBridgeCall) throws JSONException {
        String strLIZJ;
        String str;
        boolean z;
        String str2;
        String str3 = baseBridgeCall.LJIILLIIL;
        if (str3 != null) {
            strLIZJ = LIZJ(str3);
        } else {
            strLIZJ = null;
        }
        String strLIZJ2 = LIZJ(baseBridgeCall.LIZLLL());
        jSONObject.put("bridge_name", baseBridgeCall.getMethodName());
        if (strLIZJ == null) {
            str = strLIZJ2;
        } else {
            str = strLIZJ;
        }
        jSONObject.put("auth_url", str);
        jSONObject.put("fe_id", baseBridgeCall.LJIILIIL);
        jSONObject.put("auth_code", baseBridgeCall.LJIL);
        jSONObject.put("method_auth_type", baseBridgeCall.LJJ);
        String namespace = baseBridgeCall.getNamespace();
        Object obj = "";
        if (namespace != null) {
            if (Intrinsics.areEqual(namespace, "")) {
                namespace = "host";
            }
        } else {
            namespace = "unset";
        }
        jSONObject.put("namespace", namespace);
        jSONObject.put("package_version", baseBridgeCall.LJIJI);
        jSONObject.put("container_type", LIZ(baseBridgeCall.LIZJ()));
        jSONObject.put("auth_mode", baseBridgeCall.LJJII);
        if (baseBridgeCall instanceof WebBridgeCall) {
            WebBridgeCall webBridgeCall = (WebBridgeCall) baseBridgeCall;
            jSONObject.put("frame_url", webBridgeCall.LJJIZ);
            jSONObject.put("token_auth_mode", webBridgeCall.LJJJJ);
            if (webBridgeCall.LJJJIL.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            jSONObject.put("token_exist", z);
            jSONObject.put("protocol_version", webBridgeCall.LJJJI);
            jSONObject.put("auth_url_type", baseBridgeCall.LJJIII);
            Boolean bool = webBridgeCall.LJJJJI;
            if (bool != null) {
                if (bool.booleanValue()) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
            } else {
                str2 = "unknown";
            }
            jSONObject.put("release_status", str2);
            if (!Intrinsics.areEqual(strLIZJ, strLIZJ2)) {
                jSONObject.put("call_url", strLIZJ2);
                jSONObject.put("call_auth_url_mismatch", true);
            }
        }
        JSONObject jSONObject2 = baseBridgeCall.LJJIIJ;
        if (jSONObject2 != null) {
            obj = jSONObject2;
        }
        jSONObject.put("request_trackings", obj);
        String strLIZLLL = baseBridgeCall.LJIILLIIL;
        if (strLIZLLL == null) {
            strLIZLLL = baseBridgeCall.LIZLLL();
        }
        jSONObject.put("origin_auth_url", strLIZLLL);
        jSONObject.put("auth_config_source", baseBridgeCall.LJJI);
        jSONObject.put("fe_id_mapper", baseBridgeCall.LJIILJJIL);
    }
}
