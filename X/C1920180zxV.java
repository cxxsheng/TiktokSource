package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920180zxV {

    @SerializedName("data")
    public final C1920170zxU LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1920180zxV) && Intrinsics.areEqual(this.LIZ, ((C1920180zxV) obj).LIZ);
    }

    public final int hashCode() {
        C1920170zxU c1920170zxU = this.LIZ;
        if (c1920170zxU == null) {
            return 0;
        }
        return c1920170zxU.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Response(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1920170zxU LIZ() {
        return this.LIZ;
    }

    public C1920180zxV() {
        this(null);
    }

    public C1920180zxV(C1920170zxU c1920170zxU) {
        this.LIZ = c1920170zxU;
    }
}
