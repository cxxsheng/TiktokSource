package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778370UYm {

    @SerializedName("bottom_and_head_co")
    public C778380UYn LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C778370UYm) && Intrinsics.areEqual(this.LIZ, ((C778370UYm) obj).LIZ);
    }

    public final int hashCode() {
        C778380UYn c778380UYn = this.LIZ;
        if (c778380UYn == null) {
            return 0;
        }
        return c778380UYn.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomAndHeadCO(bottomAndHeadInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C778380UYn LIZ() {
        return this.LIZ;
    }

    public C778370UYm() {
        this(null);
    }

    public C778370UYm(C778380UYn c778380UYn) {
        this.LIZ = c778380UYn;
    }
}
