package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963080b3n {

    @SerializedName("capsule_bg_color")
    public String LIZ;

    @SerializedName("capsule_boder_color")
    public String LIZIZ;

    @SerializedName("capsule_boder_width")
    public int LIZJ;

    @SerializedName("capsule_gradient")
    public C963070b3m LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963080b3n)) {
            return false;
        }
        C963080b3n c963080b3n = (C963080b3n) obj;
        return Intrinsics.areEqual(this.LIZ, c963080b3n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963080b3n.LIZIZ) && this.LIZJ == c963080b3n.LIZJ && Intrinsics.areEqual(this.LIZLLL, c963080b3n.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
        C963070b3m c963070b3m = this.LIZLLL;
        return iHashCode2 + (c963070b3m != null ? c963070b3m.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CapsuleConf(capsuleBgColor=");
        sb.append(this.LIZ);
        sb.append(", capsuleBoderColor=");
        sb.append(this.LIZIZ);
        sb.append(", capsuleBoderWidth=");
        sb.append(this.LIZJ);
        sb.append(", capsuleGradient=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final C963070b3m LIZLLL() {
        return this.LIZLLL;
    }

    public C963080b3n() {
        this(null, null, 1, null);
    }

    public C963080b3n(String str, String str2, int i, C963070b3m c963070b3m) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = c963070b3m;
    }
}
