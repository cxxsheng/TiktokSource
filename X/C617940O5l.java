package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O5l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617940O5l {

    @SerializedName("horizontal")
    public final List<String> LIZ;

    @SerializedName("vertical")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C617940O5l)) {
            return false;
        }
        C617940O5l c617940O5l = (C617940O5l) obj;
        return Intrinsics.areEqual(this.LIZ, c617940O5l.LIZ) && Intrinsics.areEqual(this.LIZIZ, c617940O5l.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SuggestCover(horizontal=");
        sb.append(this.LIZ);
        sb.append(", vertical=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C617940O5l() {
        this(null, null);
    }

    public C617940O5l(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
