package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cqp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330560Cqp {

    @SerializedName("container_style")
    public final int LIZ;

    @SerializedName("bg_style")
    public final C330620Cqv LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C330560Cqp)) {
            return false;
        }
        C330560Cqp c330560Cqp = (C330560Cqp) obj;
        return this.LIZ == c330560Cqp.LIZ && Intrinsics.areEqual(this.LIZIZ, c330560Cqp.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C330620Cqv c330620Cqv = this.LIZIZ;
        return i + (c330620Cqv == null ? 0 : c330620Cqv.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeadContainerConfig(containerStyle=");
        sb.append(this.LIZ);
        sb.append(", bgStyle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C330560Cqp() {
        this(0, null);
    }

    public C330560Cqp(int i, C330620Cqv c330620Cqv) {
        this.LIZ = i;
        this.LIZIZ = c330620Cqv;
    }
}
