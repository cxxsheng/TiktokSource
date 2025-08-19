package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Mr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C363801Mr {

    @SerializedName("report_login_status")
    public final Boolean LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C363801Mr) && Intrinsics.areEqual(this.LIZ, ((C363801Mr) obj).LIZ);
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
        sb.append("UnLoginConfig(needReport=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public C363801Mr() {
        this(Boolean.FALSE);
    }

    public C363801Mr(Boolean bool) {
        this.LIZ = bool;
    }
}
