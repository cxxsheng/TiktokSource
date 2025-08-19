package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CaH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237021CaH {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("upload_strategy_batch_config")
    public C2237031CaI LIZIZ;

    @SerializedName("upload_strategy_batch_config_v2")
    public C2237041CaJ LIZJ;

    @SerializedName("default_expire")
    public int LIZLLL;

    @SerializedName("filter_rules")
    public List<C2236961CaB> LJ;

    @SerializedName("upload_route_strategy")
    public int LJFF;

    @SerializedName("max_packet_size")
    public int LJI;

    @SerializedName("async_upload")
    public boolean LJII;

    @SerializedName("async_delay")
    public boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2237021CaH)) {
            return false;
        }
        C2237021CaH c2237021CaH = (C2237021CaH) obj;
        return this.LIZ == c2237021CaH.LIZ && Intrinsics.areEqual(this.LIZIZ, c2237021CaH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2237021CaH.LIZJ) && this.LIZLLL == c2237021CaH.LIZLLL && Intrinsics.areEqual(this.LJ, c2237021CaH.LJ) && this.LJFF == c2237021CaH.LJFF && this.LJI == c2237021CaH.LJI && this.LJII == c2237021CaH.LJII && this.LJIIIIZZ == c2237021CaH.LJIIIIZZ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C2237031CaI c2237031CaI = this.LIZIZ;
        int iHashCode = (i + (c2237031CaI == null ? 0 : c2237031CaI.hashCode())) * 31;
        C2237041CaJ c2237041CaJ = this.LIZJ;
        int iHashCode2 = (((iHashCode + (c2237041CaJ == null ? 0 : c2237041CaJ.hashCode())) * 31) + this.LIZLLL) * 31;
        List<C2236961CaB> list = this.LJ;
        return ((((((((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.LJFF) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TraceMonitorConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", batchConfig=");
        sb.append(this.LIZIZ);
        sb.append(", batchConfigV2=");
        sb.append(this.LIZJ);
        sb.append(", defaultExpire=");
        sb.append(this.LIZLLL);
        sb.append(", filterRules=");
        sb.append(this.LJ);
        sb.append(", uploadRouteStrategy=");
        sb.append(this.LJFF);
        sb.append(", maxPacketSize=");
        sb.append(this.LJI);
        sb.append(", asyncUpload=");
        sb.append(this.LJII);
        sb.append(", asyncDelay=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZIZ() {
        return this.LJII;
    }

    public final C2237031CaI LIZJ() {
        return this.LIZIZ;
    }

    public final C2237041CaJ LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final List<C2236961CaB> LJI() {
        return this.LJ;
    }

    public final int LJII() {
        return this.LJI;
    }

    public final int LJIIIIZZ() {
        return this.LJFF;
    }

    public C2237021CaH() {
        this(true, new C2237031CaI(0, 0), new C2237041CaJ(3, 81920), 30, CollectionsKt__CollectionsKt.emptyList(), 1, 40960, true, true);
    }

    public C2237021CaH(boolean z, C2237031CaI c2237031CaI, C2237041CaJ c2237041CaJ, int i, List<C2236961CaB> list, int i2, int i3, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = c2237031CaI;
        this.LIZJ = c2237041CaJ;
        this.LIZLLL = i;
        this.LJ = list;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
    }
}
