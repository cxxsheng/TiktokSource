package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Ac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C585902Ac {

    @SerializedName("default_ratio")
    public final Map<Integer, Integer> LIZ;

    @SerializedName("pre_render_score_map")
    public final Map<Integer, Integer> LIZIZ;

    @SerializedName("content_score_info_array")
    public final C587702Au[] LIZJ;

    @SerializedName("pre_render_score_map")
    public final Map<Integer, Integer> LIZLLL;

    @SerializedName("content_score_map")
    public final Map<Integer, Integer> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C585902Ac)) {
            return false;
        }
        C585902Ac c585902Ac = (C585902Ac) obj;
        return Intrinsics.areEqual(this.LIZ, c585902Ac.LIZ) && Intrinsics.areEqual(this.LIZIZ, c585902Ac.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c585902Ac.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c585902Ac.LIZLLL) && Intrinsics.areEqual(this.LJ, c585902Ac.LJ);
    }

    public final int hashCode() {
        return (((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + Arrays.hashCode(this.LIZJ)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedEvaluateConfigData(ratio=");
        sb.append(this.LIZ);
        sb.append(", preRenderScoreMap=");
        sb.append(this.LIZIZ);
        sb.append(", contentScoreInfos=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", preDownloadScoreMap=");
        sb.append(this.LIZLLL);
        sb.append(", contentScoreMap=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C587702Au[] LIZ() {
        return this.LIZJ;
    }

    public final Map<Integer, Integer> LIZIZ() {
        return this.LJ;
    }

    public final Map<Integer, Integer> LIZJ() {
        return this.LIZLLL;
    }

    public final Map<Integer, Integer> LIZLLL() {
        return this.LIZIZ;
    }

    public final Map<Integer, Integer> LJ() {
        return this.LIZ;
    }

    public C585902Ac() {
        this(MapsKt__MapsKt.mapOf(TuplesKt.to(1, 30), TuplesKt.to(2, 30), TuplesKt.to(3, 40)), MapsKt__MapsKt.mapOf(TuplesKt.to(100, 0), TuplesKt.to(101, 50), TuplesKt.to(102, 100)), new C587702Au[]{new C587702Au("finish", "r_4", 100)}, MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
    }

    public C585902Ac(Map<Integer, Integer> ratio, Map<Integer, Integer> preRenderScoreMap, C587702Au[] contentScoreInfos, Map<Integer, Integer> preDownloadScoreMap, Map<Integer, Integer> contentScoreMap) {
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        Intrinsics.checkNotNullParameter(preRenderScoreMap, "preRenderScoreMap");
        Intrinsics.checkNotNullParameter(contentScoreInfos, "contentScoreInfos");
        Intrinsics.checkNotNullParameter(preDownloadScoreMap, "preDownloadScoreMap");
        Intrinsics.checkNotNullParameter(contentScoreMap, "contentScoreMap");
        this.LIZ = ratio;
        this.LIZIZ = preRenderScoreMap;
        this.LIZJ = contentScoreInfos;
        this.LIZLLL = preDownloadScoreMap;
        this.LJ = contentScoreMap;
    }
}
