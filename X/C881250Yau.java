package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.bandage.ISearchBandageReporter;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Yau, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881250Yau {
    public static final List<ISearchBandageReporter> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new ISearchBandageReporter[]{new ISearchBandageReporter() { // from class: X.0Yat
        @Override // com.ss.android.ugc.aweme.search.bandage.ISearchBandageReporter
        public final void report(String key, Map<String, Object> map, Throwable e) throws JSONException {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(e, "e");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report, key = ");
            sb.append(key);
            sb.append(", data = ");
            sb.append(map);
            sb.append(", throwable = ");
            sb.append(e);
            C1181120gjT.LIZJ("SlardarMonitorReporter", StringBuilderCache.release(sb), null);
            JSONObject jSONObject = new JSONObject();
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("error_name", e.toString());
            jSONObject.put("stack", C1249450iVg.LIZ(30, e));
            C1185030gpm.LIZJ(key, jSONObject, null, null);
        }
    }, C881030YaY.LIZ});
}
