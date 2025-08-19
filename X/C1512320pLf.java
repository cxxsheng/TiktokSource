package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pLf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1512320pLf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String uniqueKey, String business, String location, String schema) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObjectLIZJ;
        String str = "";
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(schema, "schema");
        C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
        if (c2343681GhvLJFF != null && c2343681GhvLJFF.LJJIJIL() == 1) {
            try {
                Uri uri = Uri.parse(schema);
                Map<String, Object> mapLIZ = C2340471Gck.LIZ(uniqueKey);
                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                Map mapLIZIZ = C5795027q.LIZIZ(uri);
                String str2 = (String) ((LinkedHashMap) mapLIZIZ).get("trace_session_id");
                if (str2 == null || str2.length() <= 0 || 1 == 0 || (jSONObjectLIZJ = C2340451Gci.LIZJ(str2)) == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                mapLIZIZ.put("host", uri.getHost());
                mapLIZIZ.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath());
                mapLIZIZ.put("trace_session_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                C1015280cPz.LIZJ("schema_report", MapsKt__MapsKt.mapOf(TuplesKt.to("business", business), TuplesKt.to("location", location), TuplesKt.to("in_schema", LiveLifeSaaSUtil.LIZJ().toJson(mapLIZ)), TuplesKt.to("out_schema", LiveLifeSaaSUtil.LIZJ().toJson(mapLIZIZ))));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.uti.SchemaReportUtil", "senl", "java/lang/Exception", ProfileManager.VERSION);
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("business", business);
                pairArr[1] = TuplesKt.to("location", location);
                String message = e.getMessage();
                if (message != null) {
                    str = message;
                }
                pairArr[2] = TuplesKt.to("error", str);
                pairArr[3] = TuplesKt.to("jump_schema", schema);
                C1015280cPz.LIZJ("schema_report", MapsKt__MapsKt.mapOf(pairArr));
            }
        }
    }
}
