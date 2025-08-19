package X;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.19mS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21681319mS {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final List<String> LJ;
    public final String LJFF;
    public final C02GQ LJI;

    public C21681319mS(String defaultReportHost, String defaultReportPath, JSONObject json) {
        C02GQ c02gq;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(defaultReportHost, "defaultReportHost");
        Intrinsics.checkNotNullParameter(defaultReportPath, "defaultReportPath");
        this.LIZ = json.optInt("global_priority", 0);
        this.LIZIZ = RangesKt___RangesKt.coerceAtLeast(json.optInt("interval", 0), 0);
        String strOptString = json.optString("report_host", defaultReportHost);
        Intrinsics.checkNotNullExpressionValue(strOptString, "json.optString(\"report_host\", defaultReportHost)");
        this.LIZJ = strOptString;
        String strOptString2 = json.optString("report_path", defaultReportPath);
        Intrinsics.checkNotNullExpressionValue(strOptString2, "json.optString(\"report_path\", defaultReportPath)");
        this.LIZLLL = strOptString2;
        this.LJ = new ArrayList();
        String strOptString3 = json.optString("event_priority", "P2");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "json.optString(\"event_priority\", \"P2\")");
        this.LJFF = strOptString3;
        JSONObject jSONObjectOptJSONObject = json.optJSONObject("filter");
        if (jSONObjectOptJSONObject != null) {
            c02gq = new C02GQ(jSONObjectOptJSONObject);
        } else {
            c02gq = null;
        }
        this.LJI = c02gq;
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("support_event_types");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String type = jSONArrayOptJSONArray.optString(i);
                if (type != null && type.length() != 0) {
                    List<String> list = this.LJ;
                    Intrinsics.checkNotNullExpressionValue(type, "type");
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = type.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    ((ArrayList) list).add(lowerCase);
                }
            }
        }
    }
}
