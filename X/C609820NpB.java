package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NpB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609820NpB {

    @SerializedName("follower_order_count")
    public final String LIZ;

    @SerializedName("sales")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C609820NpB)) {
            return false;
        }
        C609820NpB c609820NpB = (C609820NpB) obj;
        return Intrinsics.areEqual(this.LIZ, c609820NpB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c609820NpB.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowHeaderFansBuyDTO(followerOrderCount=");
        sb.append(this.LIZ);
        sb.append(", sales=");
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

    public C609820NpB() {
        this(null, null);
    }

    public C609820NpB(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
