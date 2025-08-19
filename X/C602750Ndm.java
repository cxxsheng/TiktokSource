package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ndm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602750Ndm {

    @SerializedName("level")
    public final Integer LIZ;

    @SerializedName("join_status")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C602750Ndm)) {
            return false;
        }
        C602750Ndm c602750Ndm = (C602750Ndm) obj;
        return Intrinsics.areEqual(this.LIZ, c602750Ndm.LIZ) && this.LIZIZ == c602750Ndm.LIZIZ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        return ((num == null ? 0 : num.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowUserData(level=");
        sb.append(this.LIZ);
        sb.append(", joinStatus=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C602750Ndm() {
        this(null, false);
    }

    public C602750Ndm(Integer num, boolean z) {
        this.LIZ = num;
        this.LIZIZ = z;
    }
}
