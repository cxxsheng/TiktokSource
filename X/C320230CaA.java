package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CaA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320230CaA {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("writeHistories")
    public final List<C19908512oC> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320230CaA)) {
            return false;
        }
        C320230CaA c320230CaA = (C320230CaA) obj;
        return Intrinsics.areEqual(this.LIZ, c320230CaA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c320230CaA.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C19908512oC> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConflictItemDetail(key=");
        sb.append(this.LIZ);
        sb.append(", writeHistories=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C320230CaA() {
        this(null, null);
    }

    public C320230CaA(String str, List<C19908512oC> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
