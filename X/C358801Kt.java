package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Kt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C358801Kt {

    @SerializedName("msg")
    public String LIZ;

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowNoticeGreetingStruct(msg=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C358801Kt() {
        this(null);
    }

    public C358801Kt(String str) {
        this.LIZ = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C358801Kt)) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZ, ((C358801Kt) obj).LIZ);
    }
}
