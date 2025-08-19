package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319760CYp {

    @SerializedName("half_task_page_alive")
    public final Boolean LIZ;

    @SerializedName("half_task_page_recycle")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319760CYp)) {
            return false;
        }
        C319760CYp c319760CYp = (C319760CYp) obj;
        return Intrinsics.areEqual(this.LIZ, c319760CYp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319760CYp.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskPageAliveConfig(halfPageAlive=");
        sb.append(this.LIZ);
        sb.append(", halfPageRecycle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C319760CYp() {
        this(Boolean.FALSE, Boolean.FALSE);
    }

    public C319760CYp(Boolean bool, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
    }
}
