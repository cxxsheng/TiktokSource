package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YT7, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YT7 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Context context, String schema, String str, ExtraParams extraParams, Map<String, String> map) {
        String schema2;
        String schema3;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (context == null) {
            return;
        }
        IMiniAppService service = MiniAppServiceProxy.inst().getService();
        if (str == null) {
            str = "";
        }
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(schema);
        if (schemaInfo != null) {
            SchemaInfo.Builder builder = new SchemaInfo.Builder(schema);
            if (!TextUtils.isEmpty(str)) {
                JSONObject bdpLog = schemaInfo.getBdpLog();
                JSONObject jSONObjectLJJIJLIJ = PoiServiceImpl.LLJJJJLIIL().LJJIJLIJ(str);
                if (jSONObjectLJJIJLIJ != null) {
                    Iterator<String> itKeys = jSONObjectLJJIJLIJ.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
                        String str2 = next;
                        String strOptString = jSONObjectLJJIJLIJ.optString(str2);
                        if (!TextUtils.isEmpty(strOptString) || bdpLog == null || !bdpLog.has(str2)) {
                            Intrinsics.checkNotNull(strOptString);
                            builder.bdpLogField(str2, strOptString);
                        }
                    }
                } else {
                    builder.bdpLogField("enter_source", "");
                    builder.bdpLogField("poi_enter_page", "");
                    builder.bdpLogField("detail_enter_page", "");
                    builder.bdpLogField("detail_enter_method", "");
                }
                builder.bdpLogField("enter_from", "poi");
            }
            if (map != null && (!map.isEmpty())) {
                for (String str3 : map.keySet()) {
                    String str4 = map.get(str3);
                    if (str4 != null) {
                        builder.bdpLogField(str3, str4);
                    }
                }
            }
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild != null) {
                schema2 = schemaInfoBuild.toSchema();
            } else {
                schema2 = null;
            }
            ALog.d("MircoAppSchemaHelper", O.C("miniAppUrl = ", schema2));
            SchemaInfo schemaInfoBuild2 = builder.build();
            if (schemaInfoBuild2 != null && (schema3 = schemaInfoBuild2.toSchema()) != null) {
                schema = schema3;
            }
        }
        service.openMiniApp(context, schema, extraParams);
    }
}
