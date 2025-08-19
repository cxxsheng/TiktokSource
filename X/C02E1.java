package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02E1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02E1 {

    @SerializedName("scene_prefix")
    public final String LIZ;

    @SerializedName("score_map")
    public final Map<Integer, Integer> LIZIZ;

    @SerializedName("default_expire_time_in_hour")
    public final long LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C02E1) {
            return CheckNpe.checkEqual(((C02E1) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedCacheEvaluatorConfigBean:%s,%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Map<Integer, Integer> LIZLLL() {
        return this.LIZIZ;
    }

    public C02E1() {
        this("cache_evaluator", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(3, 1)), 480L);
    }

    public C02E1(String scenePrefix, Map<Integer, Integer> scoreMap, long j) {
        Intrinsics.checkNotNullParameter(scenePrefix, "scenePrefix");
        Intrinsics.checkNotNullParameter(scoreMap, "scoreMap");
        this.LIZ = scenePrefix;
        this.LIZIZ = scoreMap;
        this.LIZJ = j;
    }
}
