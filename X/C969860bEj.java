package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969860bEj {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("white_list")
    public final List<String> LIZIZ;

    @SerializedName("max_default_client_count")
    public final int LIZJ;

    @SerializedName("max_other_client_count")
    public final int LIZLLL;

    @SerializedName("max_client_type_count")
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969860bEj)) {
            return false;
        }
        C969860bEj c969860bEj = (C969860bEj) obj;
        return this.LIZ == c969860bEj.LIZ && Intrinsics.areEqual(this.LIZIZ, c969860bEj.LIZIZ) && this.LIZJ == c969860bEj.LIZJ && this.LIZLLL == c969860bEj.LIZLLL && this.LJ == c969860bEj.LJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        return ((((((i + (list == null ? 0 : list.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DPlayerClientRecyclerConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", whiteList=");
        sb.append(this.LIZIZ);
        sb.append(", maxDefaultClientCount=");
        sb.append(this.LIZJ);
        sb.append(", maxOtherClientCount=");
        sb.append(this.LIZLLL);
        sb.append(", maxClientTypeCount=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final List<String> LJ() {
        return this.LIZIZ;
    }

    public C969860bEj() {
        this(false, null, 6, 3, 10);
    }

    public C969860bEj(boolean z) {
        this(z, null, 6, 3, 10);
    }

    public C969860bEj(boolean z, List<String> list) {
        this(z, list, 6, 3, 10);
    }

    public C969860bEj(boolean z, List<String> list, int i) {
        this(z, list, i, 3, 10);
    }

    public C969860bEj(boolean z, List<String> list, int i, int i2) {
        this(z, list, i, i2, 10);
    }

    public C969860bEj(boolean z, List<String> list, int i, int i2, int i3) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
    }
}
