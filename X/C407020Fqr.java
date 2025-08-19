package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407020Fqr {

    @SerializedName("strategy")
    public int LIZ;

    @SerializedName("priority")
    public int LIZIZ;

    @SerializedName("target_index")
    public int LIZJ;

    @SerializedName("relate_channels")
    public String[] LIZLLL;

    @SerializedName("use_last")
    public boolean LJ;

    @SerializedName("stable_swap")
    public boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407020Fqr)) {
            return false;
        }
        C407020Fqr c407020Fqr = (C407020Fqr) obj;
        return this.LIZ == c407020Fqr.LIZ && this.LIZIZ == c407020Fqr.LIZIZ && this.LIZJ == c407020Fqr.LIZJ && Intrinsics.areEqual(this.LIZLLL, c407020Fqr.LIZLLL) && this.LJ == c407020Fqr.LJ && this.LJFF == c407020Fqr.LJFF;
    }

    public final int hashCode() {
        return (((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + Arrays.hashCode(this.LIZLLL)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SortOperation(strategy=");
        sb.append(this.LIZ);
        sb.append(", priority=");
        sb.append(this.LIZIZ);
        sb.append(", targetIndex=");
        sb.append(this.LIZJ);
        sb.append(", relateChannels=");
        sb.append(Arrays.toString(this.LIZLLL));
        sb.append(", useLast=");
        sb.append(this.LJ);
        sb.append(", stableSwap=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String[] LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C407020Fqr() {
        this(-1, -1, -1, new String[0], false, false);
    }

    public C407020Fqr(int i, int i2, int i3, String[] relateChannels, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(relateChannels, "relateChannels");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = relateChannels;
        this.LJ = z;
        this.LJFF = z2;
    }
}
