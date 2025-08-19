package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Tr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C891603Tr {

    @SerializedName("filter_key")
    public final String LIZ;

    @SerializedName("filter_options")
    public final ArrayList<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C891603Tr)) {
            return false;
        }
        C891603Tr c891603Tr = (C891603Tr) obj;
        return Intrinsics.areEqual(this.LIZ, c891603Tr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c891603Tr.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ArrayList<String> arrayList = this.LIZIZ;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterHeaderItem(filterKey=");
        sb.append(this.LIZ);
        sb.append(", filterOptions=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final ArrayList<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C891603Tr() {
        this(null, null);
    }

    public C891603Tr(String str, ArrayList<String> arrayList) {
        this.LIZ = str;
        this.LIZIZ = arrayList;
    }
}
