package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319350CXa {

    @SerializedName("address")
    public final String LIZ;

    @SerializedName("store_list")
    public final List<C1029620cn7> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319350CXa)) {
            return false;
        }
        C319350CXa c319350CXa = (C319350CXa) obj;
        return Intrinsics.areEqual(this.LIZ, c319350CXa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319350CXa.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C1029620cn7> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InstantAnchorStoreStruct(address=");
        sb.append(this.LIZ);
        sb.append(", storeList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<C1029620cn7> LIZIZ() {
        return this.LIZIZ;
    }

    public C319350CXa() {
        this(null, null);
    }

    public C319350CXa(String str, List<C1029620cn7> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
