package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01i6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C448701i6 {

    @SerializedName("log_id")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C448701i6) && Intrinsics.areEqual(this.LIZ, ((C448701i6) obj).LIZ);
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
        sb.append("FeedRewardVideoRemoveRequestData(logId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C448701i6() {
        this(null);
    }

    public C448701i6(String str) {
        this.LIZ = str;
    }
}
