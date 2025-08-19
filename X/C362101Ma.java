package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C362101Ma {

    @SerializedName("total_read_duration_s")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C362101Ma) && Intrinsics.areEqual(this.LIZ, ((C362101Ma) obj).LIZ);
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
        sb.append("RetainDialogExtra(totalReadDuration=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C362101Ma() {
        this("");
    }

    public C362101Ma(String str) {
        this.LIZ = str;
    }
}
