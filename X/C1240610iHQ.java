package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iHQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1240610iHQ {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("data_source")
    public final String LIZIZ;

    @SerializedName("threshold")
    public int LIZJ;

    @SerializedName("preload_video_size")
    public long LIZLLL;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LJ;

    @SerializedName("scene_cache_evaluator")
    public final String LJFF;

    @SerializedName("weights")
    public Integer[] LJI;

    @SerializedName("cache_count")
    public final int LJII;

    @SerializedName("preload_count")
    public final int LJIIIIZZ;

    @SerializedName("max_cache_count")
    public final int LJIIIZ;

    @SerializedName("validate_feed_type")
    public final Integer[] LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1240610iHQ)) {
            return false;
        }
        C1240610iHQ c1240610iHQ = (C1240610iHQ) obj;
        return this.LIZ == c1240610iHQ.LIZ && Intrinsics.areEqual(this.LIZIZ, c1240610iHQ.LIZIZ) && this.LIZJ == c1240610iHQ.LIZJ && this.LIZLLL == c1240610iHQ.LIZLLL && Intrinsics.areEqual(this.LJ, c1240610iHQ.LJ) && Intrinsics.areEqual(this.LJFF, c1240610iHQ.LJFF) && Intrinsics.areEqual(this.LJI, c1240610iHQ.LJI) && this.LJII == c1240610iHQ.LJII && this.LJIIIIZZ == c1240610iHQ.LJIIIIZZ && this.LJIIIZ == c1240610iHQ.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1240610iHQ.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        long j = this.LIZLLL;
        return ((((((((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + Arrays.hashCode(this.LJI)) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + Arrays.hashCode(this.LJIIJ);
    }

    public final String toString() {
        return "RestoreChooseFirstFeedConfigData(enable=" + this.LIZ + ", dataSource=" + this.LIZIZ + ", threshold=" + this.LIZJ + ", preloadVideo=" + this.LIZLLL + ", scene=" + this.LJ + ", sceneCacheEvaluator=" + this.LJFF + ", weights=" + Arrays.toString(this.LJI) + ", cacheCount=" + this.LJII + ", preloadCount=" + this.LJIIIIZZ + ", maxCacheCount=" + this.LJIIIZ + ", validateFeedType=" + Arrays.toString(this.LJIIJ) + ')';
    }

    public final int LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LJIIIZ;
    }

    public final int LJ() {
        return this.LJIIIIZZ;
    }

    public final long LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LJ;
    }

    public final String LJII() {
        return this.LJFF;
    }

    public final int LJIIIIZZ() {
        return this.LIZJ;
    }

    public final Integer[] LJIIIZ() {
        return this.LJIIJ;
    }

    public final Integer[] LJIIJ() {
        return this.LJI;
    }

    public C1240610iHQ() {
        this(0, "homepage_hot", 50, -1L, "choose_first_feed", "unconsumed", new Integer[0], -1, -1, 50, new Integer[]{0, 4, 2, 68});
    }

    public C1240610iHQ(int i, String dataSource, int i2, long j, String scene, String sceneCacheEvaluator, Integer[] weights, int i3, int i4, int i5, Integer[] validateFeedType) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(sceneCacheEvaluator, "sceneCacheEvaluator");
        Intrinsics.checkNotNullParameter(weights, "weights");
        Intrinsics.checkNotNullParameter(validateFeedType, "validateFeedType");
        this.LIZ = i;
        this.LIZIZ = dataSource;
        this.LIZJ = i2;
        this.LIZLLL = j;
        this.LJ = scene;
        this.LJFF = sceneCacheEvaluator;
        this.LJI = weights;
        this.LJII = i3;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = i5;
        this.LJIIJ = validateFeedType;
    }
}
