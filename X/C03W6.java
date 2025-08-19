package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03W6, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03W6 {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("value")
    public final Float LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03W6)) {
            return false;
        }
        C03W6 c03w6 = (C03W6) obj;
        return Intrinsics.areEqual(this.LIZ, c03w6.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c03w6.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.LIZIZ;
        return iHashCode + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RateEntry(key=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Float LIZIZ() {
        return this.LIZIZ;
    }

    public C03W6(String str, Float f) {
        this.LIZ = str;
        this.LIZIZ = f;
    }
}
