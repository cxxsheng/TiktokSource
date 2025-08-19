package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Tx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C892203Tx {

    @SerializedName("id")
    public String LIZ;

    @SerializedName("desc")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C892203Tx)) {
            return false;
        }
        C892203Tx c892203Tx = (C892203Tx) obj;
        return Intrinsics.areEqual(this.LIZ, c892203Tx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c892203Tx.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMRecallAwemeData(id=");
        sb.append(this.LIZ);
        sb.append(", desc=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C892203Tx() {
        this(null, null);
    }

    public C892203Tx(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
