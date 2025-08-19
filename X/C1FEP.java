package X;

import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FEP, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FEP {

    @SerializedName("lottie_id")
    public final String LIZ;

    @SerializedName("tab_id")
    public final String LIZIZ;

    @SerializedName("tab_position")
    public final List<String> LIZJ;

    @SerializedName("res")
    public final C2307601FEd LIZLLL;

    @SerializedName("play_config")
    public final C2307631FEg LJ;

    @SerializedName(BuiltinFetcher.BUILTIN_DIR)
    public final Boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1FEP)) {
            return false;
        }
        C1FEP c1fep = (C1FEP) obj;
        return Intrinsics.areEqual(this.LIZ, c1fep.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1fep.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1fep.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1fep.LIZLLL) && Intrinsics.areEqual(this.LJ, c1fep.LJ) && Intrinsics.areEqual(this.LJFF, c1fep.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        C2307601FEd c2307601FEd = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c2307601FEd == null ? 0 : c2307601FEd.hashCode())) * 31;
        C2307631FEg c2307631FEg = this.LJ;
        int iHashCode5 = (iHashCode4 + (c2307631FEg == null ? 0 : c2307631FEg.hashCode())) * 31;
        Boolean bool = this.LJFF;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabLottieParam(lottieId=");
        sb.append(this.LIZ);
        sb.append(", tabId=");
        sb.append(this.LIZIZ);
        sb.append(", tabPosition=");
        sb.append(this.LIZJ);
        sb.append(", res=");
        sb.append(this.LIZLLL);
        sb.append(", playConfig=");
        sb.append(this.LJ);
        sb.append(", offline=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LJFF;
    }

    public final C2307631FEg LIZJ() {
        return this.LJ;
    }

    public final C2307601FEd LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final List<String> LJFF() {
        return this.LIZJ;
    }

    public C1FEP() {
        this(null, null, null, null, null, null);
    }

    public C1FEP(String str, String str2, List<String> list, C2307601FEd c2307601FEd, C2307631FEg c2307631FEg, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = c2307601FEd;
        this.LJ = c2307631FEg;
        this.LJFF = bool;
    }
}
