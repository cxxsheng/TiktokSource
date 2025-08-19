package X;

import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ivz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486640Ivz {
    public static void LIZIZ(BdpAppContext bdpAppContext, String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("err_msg", str2);
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("extra_info", str3);
            LIZJ(bdpAppContext, null, null, "mp_special_error", 9400, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.mon.app34", "rer", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LIZJ(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, String str, int i, JSONObject jSONObject) {
        if (schemaInfo == null && bdpAppContext != null) {
            schemaInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        }
        if (metaInfo == null && bdpAppContext != null) {
            metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
        }
        BdpAppMonitor.statusRate(schemaInfo, metaInfo, str, i, C482950Iq2.LIZIZ(bdpAppContext, schemaInfo, metaInfo, jSONObject));
    }

    public static void LIZ(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        MetaInfo metaInfo;
        SchemaInfo schemeInfo = schemaInfo;
        if (schemeInfo == null && bdpAppContext != null) {
            schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        }
        if (bdpAppContext != null) {
            metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
        } else {
            metaInfo = null;
        }
        BdpAppMonitor.event(schemeInfo, metaInfo, str, jSONObject, jSONObject2, C482950Iq2.LIZIZ(bdpAppContext, schemeInfo, metaInfo, jSONObject3));
    }
}
