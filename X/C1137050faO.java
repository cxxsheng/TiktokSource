package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0faO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137050faO {

    @SerializedName("commend_reason")
    public final String LIZ;

    @SerializedName("commend_reason_color")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1137050faO)) {
            return false;
        }
        C1137050faO c1137050faO = (C1137050faO) obj;
        return Intrinsics.areEqual(this.LIZ, c1137050faO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1137050faO.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommendInfo(commendReason=");
        sb.append(this.LIZ);
        sb.append(", commendReasonColor=");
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

    public C1137050faO() {
        this(null, null);
    }

    public C1137050faO(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
