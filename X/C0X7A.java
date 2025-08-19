package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X7A, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X7A {

    @SerializedName("delay")
    public final int LIZ;

    @SerializedName("breathColor")
    public final String LIZIZ;

    @SerializedName("instanceCount")
    public final int LIZJ;

    @SerializedName("instanceDelay")
    public final int LIZLLL;

    @SerializedName("duration")
    public final int LJ;

    @SerializedName("extraSize")
    public final C0X7B LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0X7A)) {
            return false;
        }
        C0X7A c0x7a = (C0X7A) obj;
        return this.LIZ == c0x7a.LIZ && Intrinsics.areEqual(this.LIZIZ, c0x7a.LIZIZ) && this.LIZJ == c0x7a.LIZJ && this.LIZLLL == c0x7a.LIZLLL && this.LJ == c0x7a.LJ && Intrinsics.areEqual(this.LJFF, c0x7a.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (((((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        C0X7B c0x7b = this.LJFF;
        return iHashCode + (c0x7b != null ? c0x7b.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BreathExtraData(delay=");
        sb.append(this.LIZ);
        sb.append(", breathColor=");
        sb.append(this.LIZIZ);
        sb.append(", instanceCount=");
        sb.append(this.LIZJ);
        sb.append(", instanceDelay=");
        sb.append(this.LIZLLL);
        sb.append(", duration=");
        sb.append(this.LJ);
        sb.append(", extraSize=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final C0X7B LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public C0X7A(int i, String str, int i2, int i3, int i4, C0X7B c0x7b) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = c0x7b;
    }
}
