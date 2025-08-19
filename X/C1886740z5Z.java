package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.helper.imagex.ImageUrlTransformConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z5Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886740z5Z {

    @SerializedName("enable_transform")
    public Integer LIZ;

    @SerializedName("enable_fresco")
    public Integer LIZIZ;

    @SerializedName("config")
    public ImageUrlTransformConfig LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1886740z5Z)) {
            return false;
        }
        C1886740z5Z c1886740z5Z = (C1886740z5Z) obj;
        return Intrinsics.areEqual(this.LIZ, c1886740z5Z.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1886740z5Z.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1886740z5Z.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        ImageUrlTransformConfig imageUrlTransformConfig = this.LIZJ;
        return iHashCode2 + (imageUrlTransformConfig != null ? imageUrlTransformConfig.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageExperimentsConfig(enableTransform=");
        sb.append(this.LIZ);
        sb.append(", enableFresco=");
        sb.append(this.LIZIZ);
        sb.append(", config=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ImageUrlTransformConfig LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C1886740z5Z() {
        this(0, 0, new ImageUrlTransformConfig());
    }

    public C1886740z5Z(Integer num, Integer num2, ImageUrlTransformConfig imageUrlTransformConfig) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = imageUrlTransformConfig;
    }
}
