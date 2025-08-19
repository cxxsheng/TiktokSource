package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GMj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335221GMj {

    @SerializedName("width")
    public final Integer LIZ;

    @SerializedName("height")
    public final Integer LIZIZ;

    @SerializedName("animation_translate_distance")
    public final Integer LIZJ;

    @SerializedName("animation_translate_duration")
    public final Integer LIZLLL;

    @SerializedName("animation_alpha_duration")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2335221GMj)) {
            return false;
        }
        C2335221GMj c2335221GMj = (C2335221GMj) obj;
        return Intrinsics.areEqual(this.LIZ, c2335221GMj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2335221GMj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2335221GMj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2335221GMj.LIZLLL) && Intrinsics.areEqual(this.LJ, c2335221GMj.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJ;
        return iHashCode4 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerContainerSettings(maxWidth=");
        sb.append(this.LIZ);
        sb.append(", maxHeight=");
        sb.append(this.LIZIZ);
        sb.append(", animationTranslateDistance=");
        sb.append(this.LIZJ);
        sb.append(", animationTranslateDuration=");
        sb.append(this.LIZLLL);
        sb.append(", animationAlphaDuration=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public final Integer LJ() {
        return this.LIZ;
    }

    public C2335221GMj() {
        this(null, null, null, null, null);
    }

    public C2335221GMj(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
    }
}
