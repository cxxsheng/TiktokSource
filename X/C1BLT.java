package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BLT, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BLT {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("interval")
    public final float LIZIZ;

    @SerializedName("time_strategy")
    public final int LIZJ;

    @SerializedName("stay_time")
    public final int LIZLLL;

    @SerializedName("recovery_when_click")
    public final int LJ;

    @SerializedName("weak_icon")
    public final C0CYH LJFF;

    @SerializedName("default_is_weak")
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BLT)) {
            return false;
        }
        C1BLT c1blt = (C1BLT) obj;
        return this.LIZ == c1blt.LIZ && Float.compare(this.LIZIZ, c1blt.LIZIZ) == 0 && this.LIZJ == c1blt.LIZJ && this.LIZLLL == c1blt.LIZLLL && this.LJ == c1blt.LJ && Intrinsics.areEqual(this.LJFF, c1blt.LJFF) && this.LJI == c1blt.LJI;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((((this.LIZ * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        C0CYH c0cyh = this.LJFF;
        return ((iFloatToIntBits + (c0cyh == null ? 0 : c0cyh.hashCode())) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", interval=");
        sb.append(this.LIZIZ);
        sb.append(", timeStrategy=");
        sb.append(this.LIZJ);
        sb.append(", stayTime=");
        sb.append(this.LIZLLL);
        sb.append(", recoveryWhenClick=");
        sb.append(this.LJ);
        sb.append(", weakIcon=");
        sb.append(this.LJFF);
        sb.append(", defaultIsWeak=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJI;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public final C0CYH LJI() {
        return this.LJFF;
    }

    public C1BLT() {
        this(0, 7.0f, 0, 10, 0, null, 0);
    }

    public C1BLT(int i, float f, int i2, int i3, int i4, C0CYH c0cyh, int i5) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = c0cyh;
        this.LJI = i5;
    }
}
