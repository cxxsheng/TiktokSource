package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2061407vd {

    @SerializedName("refresh_gray")
    public final Boolean LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2061407vd) && Intrinsics.areEqual(this.LIZ, ((C2061407vd) obj).LIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallGrayConfig(refreshGray=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public C2061407vd() {
        this(null);
    }

    public C2061407vd(Boolean bool) {
        this.LIZ = bool;
    }
}
