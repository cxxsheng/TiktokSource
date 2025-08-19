package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01W1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01W1 {

    @SerializedName("manage_time_url")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01W1) && Intrinsics.areEqual(this.LIZ, ((C01W1) obj).LIZ);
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
        sb.append("AntiAddictionNoticeSettings(manageTimePageUrl=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C01W1() {
        this(null);
    }

    public C01W1(String str) {
        this.LIZ = str;
    }
}
