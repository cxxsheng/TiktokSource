package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ub6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779450Ub6 {

    @SerializedName("last_show_ts")
    public String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C779450Ub6) && Intrinsics.areEqual(this.LIZ, ((C779450Ub6) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowTaskRequest(lastShowTimeStamp=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C779450Ub6() {
        this(null);
    }

    public final void LIZ(String str) {
        this.LIZ = str;
    }

    public C779450Ub6(String str) {
        this.LIZ = str;
    }
}
