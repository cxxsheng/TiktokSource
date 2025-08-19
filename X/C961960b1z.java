package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961960b1z {

    @SerializedName("data")
    public final C961950b1y LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C961960b1z) && Intrinsics.areEqual(this.LIZ, ((C961960b1z) obj).LIZ);
    }

    public final int hashCode() {
        C961950b1y c961950b1y = this.LIZ;
        if (c961950b1y == null) {
            return 0;
        }
        return c961950b1y.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DailyRedOpeningCaptionResponse(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C961950b1y LIZ() {
        return this.LIZ;
    }

    public C961960b1z() {
        this(null);
    }

    public C961960b1z(C961950b1y c961950b1y) {
        this.LIZ = c961950b1y;
    }
}
