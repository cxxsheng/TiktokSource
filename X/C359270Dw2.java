package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dw2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359270Dw2 {

    @SerializedName("nodeId")
    public final String LIZ;

    @SerializedName("fields")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C359270Dw2)) {
            return false;
        }
        C359270Dw2 c359270Dw2 = (C359270Dw2) obj;
        return Intrinsics.areEqual(this.LIZ, c359270Dw2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c359270Dw2.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionValue(nodeId=");
        sb.append(this.LIZ);
        sb.append(", fields=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C359270Dw2() {
        this(null, null);
    }

    public C359270Dw2(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
