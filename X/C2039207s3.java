package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07s3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2039207s3 {

    @SerializedName("data")
    public final C2039107s2 LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2039207s3) && Intrinsics.areEqual(this.LIZ, ((C2039207s3) obj).LIZ);
    }

    public final int hashCode() {
        C2039107s2 c2039107s2 = this.LIZ;
        if (c2039107s2 == null) {
            return 0;
        }
        return c2039107s2.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RpDetailResponse(rpDetail=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2039107s2 LIZ() {
        return this.LIZ;
    }

    public C2039207s3() {
        this(null);
    }

    public C2039207s3(C2039107s2 c2039107s2) {
        this.LIZ = c2039107s2;
    }
}
