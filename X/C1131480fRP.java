package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fRP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131480fRP {

    @SerializedName("default_cycle_duration")
    public final int LIZ;

    @SerializedName("pendant_version")
    public final int LIZIZ;

    @SerializedName("priority")
    public final int LIZJ;

    @SerializedName("can_show")
    public final boolean LIZLLL;

    @SerializedName("pendant_skin_config")
    public final C1131470fRO LJ;

    @SerializedName("pendant_skin_back_list")
    public final List<C1131470fRO> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1131480fRP)) {
            return false;
        }
        C1131480fRP c1131480fRP = (C1131480fRP) obj;
        return this.LIZ == c1131480fRP.LIZ && this.LIZIZ == c1131480fRP.LIZIZ && this.LIZJ == c1131480fRP.LIZJ && this.LIZLLL == c1131480fRP.LIZLLL && Intrinsics.areEqual(this.LJ, c1131480fRP.LJ) && Intrinsics.areEqual(this.LJFF, c1131480fRP.LJFF);
    }

    public final int hashCode() {
        int i = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        C1131470fRO c1131470fRO = this.LJ;
        int iHashCode = (i + (c1131470fRO == null ? 0 : c1131470fRO.hashCode())) * 31;
        List<C1131470fRO> list = this.LJFF;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingPendantConfig(defaultCycleDuration=");
        sb.append(this.LIZ);
        sb.append(", pendantVersion=");
        sb.append(this.LIZIZ);
        sb.append(", priority=");
        sb.append(this.LIZJ);
        sb.append(", canShow=");
        sb.append(this.LIZLLL);
        sb.append(", pendantSkinConfig=");
        sb.append(this.LJ);
        sb.append(", pendantSkinBackList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final List<C1131470fRO> LIZIZ() {
        return this.LJFF;
    }

    public final C1131470fRO LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public C1131480fRP() {
        this(60, 0, 0, false, null, null);
    }

    public C1131480fRP(int i, int i2, int i3, boolean z, C1131470fRO c1131470fRO, List<C1131470fRO> list) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = z;
        this.LJ = c1131470fRO;
        this.LJFF = list;
    }
}
