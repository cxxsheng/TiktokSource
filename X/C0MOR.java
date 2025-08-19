package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MOR, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MOR {

    @SerializedName("texts")
    public List<String> LIZ;

    @SerializedName("first_line_tags")
    public List<AnonymousClass1639> LIZIZ;

    @SerializedName("second_line_tags")
    public final List<AnonymousClass1639> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MOR)) {
            return false;
        }
        C0MOR c0mor = (C0MOR) obj;
        return Intrinsics.areEqual(this.LIZ, c0mor.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0mor.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0mor.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<AnonymousClass1639> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<AnonymousClass1639> list3 = this.LIZJ;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExpressionResponse(texts=");
        sb.append(this.LIZ);
        sb.append(", first=");
        sb.append(this.LIZIZ);
        sb.append(", second=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<AnonymousClass1639> LIZ() {
        return this.LIZIZ;
    }

    public final List<AnonymousClass1639> LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public C0MOR() {
        this(null, null, null);
    }

    public C0MOR(List<String> list, List<AnonymousClass1639> list2, List<AnonymousClass1639> list3) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
    }
}
