package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import org.json.JSONObject;

/* renamed from: X.0Iri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483990Iri {
    public static volatile JSONObject LIZ;
    public static volatile boolean LIZIZ;

    public static JSONObject LIZ() {
        if (LIZ == null) {
            return null;
        }
        synchronized ("SearchEventHelper") {
            if (LIZ == null) {
                return null;
            }
            return LIZ;
        }
    }

    public static void LIZIZ(C484670Iso c484670Iso, long j) {
        JSONObject jSONObjectLIZ = LIZ();
        if (jSONObjectLIZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadDetailEvent: need not: ");
            sb.append(false);
            sb.append(", ");
            sb.append(false);
            sb.append(", ");
            sb.append(j);
            sb.append(", ");
            sb.append(0);
            sb.append(", ");
            sb.append("SDK ERROR");
            AppBrandLogger.d("SearchEventHelper", StringBuilderCache.release(sb));
            return;
        }
        C473260IaP c473260IaP = new C473260IaP("load_detail", c484670Iso, null, null);
        c473260IaP.LIZ.addKVJsonObject(jSONObjectLIZ);
        c473260IaP.LIZ.kv("group_from", 2);
        c473260IaP.LIZ.kv("load_time", Long.valueOf(j));
        c473260IaP.LIZ.kv("load_success", 0);
        c473260IaP.LIZ.kv("fail_reason", "SDK ERROR");
        c473260IaP.LIZ.kv("load_type", 0);
        AppBrandLogger.d("SearchEventHelper", "loadDetailEvent: reported");
        c473260IaP.LIZ();
    }

    public static void LIZJ(C484670Iso c484670Iso, boolean z) {
        long jNowDiff;
        JSONObject jSONObjectLIZ = LIZ();
        if (jSONObjectLIZ != null && LIZIZ) {
            if (!z) {
                LIZIZ = false;
                synchronized ("SearchEventHelper") {
                    LIZ = null;
                }
                jNowDiff = TimeMeter.nowDiff(0L);
            } else {
                jNowDiff = 0;
            }
            C473260IaP c473260IaP = new C473260IaP("stay_page", c484670Iso, null, null);
            c473260IaP.LIZ.addKVJsonObject(jSONObjectLIZ);
            c473260IaP.LIZ.kv("group_from", 2);
            c473260IaP.LIZ.kv("load_time", 0L);
            c473260IaP.LIZ.kv("read_time", Long.valueOf(jNowDiff));
            c473260IaP.LIZ.kv("stay_time", Long.valueOf(0 + jNowDiff));
            if (z) {
                c473260IaP.LIZIZ(Boolean.TRUE, "__inner_handled");
            } else {
                AppBrandLogger.d("SearchEventHelper", "stayPageEvent: reported");
            }
            c473260IaP.LIZ();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stayPageEvent: need not: isInner=");
        sb.append(z);
        AppBrandLogger.d("SearchEventHelper", StringBuilderCache.release(sb));
    }
}
