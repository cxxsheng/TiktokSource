package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920170zxU {

    @SerializedName("draw_data")
    public final C1920160zxT LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1920170zxU) && Intrinsics.areEqual(this.LIZ, ((C1920170zxU) obj).LIZ);
    }

    public final int hashCode() {
        C1920160zxT c1920160zxT = this.LIZ;
        if (c1920160zxT == null) {
            return 0;
        }
        return c1920160zxT.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(drawData=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1920160zxT LIZ() {
        return this.LIZ;
    }

    public C1920170zxU() {
        this(null);
    }

    public C1920170zxU(C1920160zxT c1920160zxT) {
        this.LIZ = c1920160zxT;
    }
}
