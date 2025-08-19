package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105170eky {

    @SerializedName("Extra")
    public final String LIZ;

    @SerializedName("Popup")
    public final C970070bF4 LIZIZ;

    @SerializedName("Rewards")
    public final List<C1105140ekv> LIZJ;

    @SerializedName("Schema")
    public final String LIZLLL;

    @SerializedName("TaskInstance")
    public final C01NJ LJ;

    @SerializedName("Toast")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1105170eky)) {
            return false;
        }
        C1105170eky c1105170eky = (C1105170eky) obj;
        return Intrinsics.areEqual(this.LIZ, c1105170eky.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1105170eky.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1105170eky.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1105170eky.LIZLLL) && Intrinsics.areEqual(this.LJ, c1105170eky.LJ) && Intrinsics.areEqual(this.LJFF, c1105170eky.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C970070bF4 c970070bF4 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c970070bF4 == null ? 0 : c970070bF4.hashCode())) * 31;
        List<C1105140ekv> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C01NJ c01nj = this.LJ;
        int iHashCode5 = (iHashCode4 + (c01nj == null ? 0 : c01nj.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Instance(Extra=");
        sb.append(this.LIZ);
        sb.append(", Popup=");
        sb.append(this.LIZIZ);
        sb.append(", Rewards=");
        sb.append(this.LIZJ);
        sb.append(", Schema=");
        sb.append(this.LIZLLL);
        sb.append(", TaskInstance=");
        sb.append(this.LJ);
        sb.append(", Toast=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final C970070bF4 LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C1105140ekv> LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public C1105170eky() {
        this(null, null, null, null, null, null);
    }

    public C1105170eky(String str, C970070bF4 c970070bF4, List<C1105140ekv> list, String str2, C01NJ c01nj, String str3) {
        this.LIZ = str;
        this.LIZIZ = c970070bF4;
        this.LIZJ = list;
        this.LIZLLL = str2;
        this.LJ = c01nj;
        this.LJFF = str3;
    }
}
