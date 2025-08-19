package X;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppSchemaParseHelper;
import org.json.JSONObject;

/* renamed from: X.0IfT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C476400IfT {
    public static JSONObject LIZ(SchemaInfo schemaInfo) {
        JSONObject referer = MiniAppSchemaParseHelper.INSTANCE.getReferer(schemaInfo);
        if (referer == null) {
            referer = new JSONObject();
        }
        if (referer.has("__origin_wg_or_app")) {
            referer.remove("__origin_wg_or_app");
        }
        return referer;
    }
}
