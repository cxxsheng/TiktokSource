package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220521Bol {

    @SerializedName("multiselect")
    public final int LIZ;

    @SerializedName("depth")
    public final int LIZIZ;

    @SerializedName("options")
    public final List<AnonymousClass0832> LIZJ;

    @SerializedName("selected")
    public final List<Integer> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2220521Bol)) {
            return false;
        }
        C2220521Bol c2220521Bol = (C2220521Bol) obj;
        return this.LIZ == c2220521Bol.LIZ && this.LIZIZ == c2220521Bol.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2220521Bol.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2220521Bol.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        List<AnonymousClass0832> list = this.LIZJ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.LIZLLL;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OptionListParams(multiSelect=");
        sb.append(this.LIZ);
        sb.append(", depth=");
        sb.append(this.LIZIZ);
        sb.append(", options=");
        sb.append(this.LIZJ);
        sb.append(", selected=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final List<AnonymousClass0832> LIZIZ() {
        return this.LIZJ;
    }

    public final List<Integer> LIZJ() {
        return this.LIZLLL;
    }

    public C2220521Bol(int i, int i2, List<AnonymousClass0832> list, List<Integer> list2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = list;
        this.LIZLLL = list2;
    }
}
