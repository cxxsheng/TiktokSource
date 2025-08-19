package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.ab.OnePlaytimePredictConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Dk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20016513Dk {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("quick_slide_load_threshold")
    public Integer LIZIZ;

    @SerializedName("model")
    public OnePlaytimePredictConfig LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20016513Dk)) {
            return false;
        }
        C20016513Dk c20016513Dk = (C20016513Dk) obj;
        return this.LIZ == c20016513Dk.LIZ && Intrinsics.areEqual(this.LIZIZ, c20016513Dk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20016513Dk.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Integer num = this.LIZIZ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        OnePlaytimePredictConfig onePlaytimePredictConfig = this.LIZJ;
        return iHashCode + (onePlaytimePredictConfig != null ? onePlaytimePredictConfig.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdQuickSlideCardPreloadConfig(enableQuickSlidePreload=");
        sb.append(this.LIZ);
        sb.append(", loadThreshold=");
        sb.append(this.LIZIZ);
        sb.append(", model=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final OnePlaytimePredictConfig LIZJ() {
        return this.LIZJ;
    }

    public C20016513Dk() {
        this(false, null, null);
    }

    public C20016513Dk(boolean z, Integer num, OnePlaytimePredictConfig onePlaytimePredictConfig) {
        this.LIZ = z;
        this.LIZIZ = num;
        this.LIZJ = onePlaytimePredictConfig;
    }
}
