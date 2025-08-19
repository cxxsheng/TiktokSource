package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C608602Iv {

    @SerializedName("data")
    public C608502Iu LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C608602Iv) && Intrinsics.areEqual(this.LIZ, ((C608602Iv) obj).LIZ);
    }

    public final int hashCode() {
        C608502Iu c608502Iu = this.LIZ;
        if (c608502Iu == null) {
            return 0;
        }
        return c608502Iu.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetProductRightResponse(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C608502Iu LIZ() {
        return this.LIZ;
    }

    public C608602Iv() {
        this(null);
    }

    public C608602Iv(C608502Iu c608502Iu) {
        this.LIZ = c608502Iu;
    }
}
