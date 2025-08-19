package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tuh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766120Tuh {

    @SerializedName("text_size")
    public final Float LIZ;

    @SerializedName("text_color")
    public final Long LIZIZ;

    @SerializedName("outline_enable")
    public final Boolean LIZJ;

    @SerializedName("outline_size")
    public final Float LIZLLL;

    @SerializedName("outline_color")
    public final Long LJ;

    @SerializedName("transformX")
    public final Float LJFF;

    @SerializedName("transformY")
    public final Float LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C766120Tuh)) {
            return false;
        }
        C766120Tuh c766120Tuh = (C766120Tuh) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c766120Tuh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c766120Tuh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c766120Tuh.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c766120Tuh.LIZLLL) && Intrinsics.areEqual(this.LJ, c766120Tuh.LJ) && Intrinsics.areEqual((Object) this.LJFF, (Object) c766120Tuh.LJFF) && Intrinsics.areEqual((Object) this.LJI, (Object) c766120Tuh.LJI);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Float f2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Long l2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Float f3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.LJI;
        return iHashCode6 + (f4 != null ? f4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MergeEmojiConfig(textSize=");
        sb.append(this.LIZ);
        sb.append(", textColor=");
        sb.append(this.LIZIZ);
        sb.append(", outlineEnable=");
        sb.append(this.LIZJ);
        sb.append(", outlineSize=");
        sb.append(this.LIZLLL);
        sb.append(", outlineColor=");
        sb.append(this.LJ);
        sb.append(", transformX=");
        sb.append(this.LJFF);
        sb.append(", transformY=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C766120Tuh() {
        this(Float.valueOf(25.5f), Long.valueOf(EnvExperiment.NORMAL_THREAD_COUNT_MASK), Boolean.TRUE, Float.valueOf(0.1f), 4294967295L, Float.valueOf(0.0f), Float.valueOf(-0.76f));
    }

    public C766120Tuh(Float f, Long l, Boolean bool, Float f2, Long l2, Float f3, Float f4) {
        this.LIZ = f;
        this.LIZIZ = l;
        this.LIZJ = bool;
        this.LIZLLL = f2;
        this.LJ = l2;
        this.LJFF = f3;
        this.LJI = f4;
    }
}
