package X;

import com.bytedance.android.anniex.solutions.card.util.DataTypeAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319520CXr {

    @SerializedName("$t")
    public final String LIZ;

    @SerializedName("n")
    public final String LIZIZ;

    @SerializedName("p")
    @JsonAdapter(DataTypeAdapter.class)
    public final List<Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319520CXr)) {
            return false;
        }
        C319520CXr c319520CXr = (C319520CXr) obj;
        return Intrinsics.areEqual(this.LIZ, c319520CXr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319520CXr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319520CXr.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Object> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Option(type=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final List<Object> LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C319520CXr() {
        this(null, null, null);
    }

    public static C319520CXr LIZ(C319520CXr c319520CXr, List list) {
        return new C319520CXr(c319520CXr.LIZ, c319520CXr.LIZIZ, list);
    }

    public C319520CXr(String str, String str2, List<? extends Object> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
    }
}
