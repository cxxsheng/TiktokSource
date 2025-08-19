package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ADD, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ADD {

    @SerializedName("texts")
    public final List<String> LIZ;

    @SerializedName("color")
    public final String LIZIZ;

    @SerializedName("size")
    public final int LIZJ;

    @SerializedName("bold")
    public final boolean LIZLLL;

    @SerializedName("anim_gap")
    public final long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ADD)) {
            return false;
        }
        C0ADD c0add = (C0ADD) obj;
        return Intrinsics.areEqual(this.LIZ, c0add.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0add.LIZIZ) && this.LIZJ == c0add.LIZJ && this.LIZLLL == c0add.LIZLLL && this.LJ == c0add.LJ;
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.LIZJ) * 31;
        int i = this.LIZLLL ? 1231 : 1237;
        long j = this.LJ;
        return ((iHashCode2 + i) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECElementLoopText(loopText=");
        sb.append(this.LIZ);
        sb.append(", textColor=");
        sb.append(this.LIZIZ);
        sb.append(", textSize=");
        sb.append(this.LIZJ);
        sb.append(", bold=");
        sb.append(this.LIZLLL);
        sb.append(", animGap=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public C0ADD() {
        this(null, null, 12, false, 200L);
    }

    public C0ADD(List<String> list, String str, int i, boolean z, long j) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJ = j;
    }
}
