package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02E2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02E2 {

    @SerializedName("scene_prefix")
    public final String LIZ;

    @SerializedName("score_map")
    public final Map<Integer, Integer> LIZIZ;

    @SerializedName("timeliness_rate")
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C02E2) {
            return CheckNpe.checkEqual(((C02E2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedCacheTimelinessConfigBean:%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZJ;
    }

    public C02E2() {
        this("cache_timeliness", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(3, 1)), 0.5f);
    }

    public C02E2(String scenePrefix, Map<Integer, Integer> scoreMap, float f) {
        Intrinsics.checkNotNullParameter(scenePrefix, "scenePrefix");
        Intrinsics.checkNotNullParameter(scoreMap, "scoreMap");
        this.LIZ = scenePrefix;
        this.LIZIZ = scoreMap;
        this.LIZJ = f;
    }
}
