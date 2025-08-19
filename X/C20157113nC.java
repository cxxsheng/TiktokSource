package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13nC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20157113nC {
    public int LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{collectCnt=");
        sb.append(this.LIZ);
        sb.append(",cpuUsage=");
        sb.append(this.LIZJ);
        sb.append(",cpuSpeed=");
        sb.append(this.LIZIZ);
        sb.append(",cpuUsageNormalized=");
        sb.append(this.LIZLLL);
        sb.append(",cpuSpeedNormalized=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final JSONObject LIZ() {
        C1289540jYL c1289540jYL = new C1289540jYL();
        c1289540jYL.LIZ(Integer.valueOf(this.LIZ), "collect_cnt");
        c1289540jYL.LIZ(Float.valueOf(this.LIZJ), "cpu_usage");
        c1289540jYL.LIZ(Float.valueOf(this.LIZIZ), "cpu_speed");
        c1289540jYL.LIZ(Float.valueOf(this.LIZLLL), "cpu_usage_standard");
        c1289540jYL.LIZ(Float.valueOf(this.LJ), "cpu_speed_standard");
        JSONObject jSONObjectLIZJ = c1289540jYL.LIZJ();
        Intrinsics.checkNotNullExpressionValue(jSONObjectLIZJ, "build(...)");
        return jSONObjectLIZJ;
    }
}
