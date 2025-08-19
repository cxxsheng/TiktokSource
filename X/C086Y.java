package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.086Y, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C086Y {

    @SerializedName("desc")
    public final String LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C086Y)) {
            return false;
        }
        C086Y c086y = (C086Y) obj;
        return Intrinsics.areEqual(this.LIZ, c086y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c086y.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECShopInnerFlowProductCommentButtonDTO(desc=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C086Y() {
        this("", "");
    }

    public C086Y(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
