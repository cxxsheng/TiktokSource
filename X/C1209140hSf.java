package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hSf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209140hSf {

    @SerializedName("copilot_card_id")
    public String LIZ;

    @SerializedName("detail_url")
    public String LIZIZ;

    @SerializedName("ref")
    public List<C1209370hT2> LIZJ;

    @SerializedName("source")
    public Integer LIZLLL;

    @SerializedName("custom_title")
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1209140hSf)) {
            return false;
        }
        C1209140hSf c1209140hSf = (C1209140hSf) obj;
        return Intrinsics.areEqual(this.LIZ, c1209140hSf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1209140hSf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1209140hSf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1209140hSf.LIZLLL) && Intrinsics.areEqual(this.LJ, c1209140hSf.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C1209370hT2> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CopilotInfo(copilotCardId=");
        sb.append(this.LIZ);
        sb.append(", detailUrl=");
        sb.append(this.LIZIZ);
        sb.append(", ref=");
        sb.append(this.LIZJ);
        sb.append(", source=");
        sb.append(this.LIZLLL);
        sb.append(", customTitle=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C1209370hT2> LIZJ() {
        return this.LIZJ;
    }

    public C1209140hSf() {
        this(null, null, null, null, null);
    }

    public C1209140hSf(String str, String str2, List<C1209370hT2> list, Integer num, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = num;
        this.LJ = str3;
    }
}
