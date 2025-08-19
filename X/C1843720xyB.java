package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xyB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843720xyB {

    @SerializedName("share_id")
    public final String LIZ;

    @SerializedName("share_schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1843720xyB)) {
            return false;
        }
        C1843720xyB c1843720xyB = (C1843720xyB) obj;
        return Intrinsics.areEqual(this.LIZ, c1843720xyB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1843720xyB.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OutShareItem(id=");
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

    public C1843720xyB() {
        this(null, null);
    }

    public C1843720xyB(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
