package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0q0G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537490q0G {
    public final JSONObject LIZ;
    public final JSONObject LIZIZ;
    public final JSONObject LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LatchPerfMetric(metrics=");
        sb.append(this.LIZ);
        sb.append(", category=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1537490q0G(JSONObject metrics, JSONObject category, JSONObject extra) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = metrics;
        this.LIZIZ = category;
        this.LIZJ = extra;
    }
}
