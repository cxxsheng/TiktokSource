package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319910CZe {

    @SerializedName("ec_post_opt_sync_enable")
    public final Integer LIZ;

    @SerializedName("ec_post_opt_front_queue_enable")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319910CZe)) {
            return false;
        }
        C319910CZe c319910CZe = (C319910CZe) obj;
        return Intrinsics.areEqual(this.LIZ, c319910CZe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319910CZe.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchPostConfig(syncEnable=");
        sb.append(this.LIZ);
        sb.append(", frontQueue=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C319910CZe() {
        this(0, 0);
    }

    public C319910CZe(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
