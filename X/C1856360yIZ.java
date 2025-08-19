package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yIZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856360yIZ {

    @SerializedName("owner_name")
    public final String LIZ;

    @SerializedName("room_title")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1856360yIZ)) {
            return false;
        }
        C1856360yIZ c1856360yIZ = (C1856360yIZ) obj;
        return Intrinsics.areEqual(this.LIZ, c1856360yIZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1856360yIZ.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraInfo(ownerName=");
        sb.append(this.LIZ);
        sb.append(", roomTitle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1856360yIZ() {
        this(null, null);
    }

    public C1856360yIZ(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
