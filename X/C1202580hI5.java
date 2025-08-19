package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hI5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202580hI5 {

    @SerializedName("first_get_history_scene")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1202580hI5) && Intrinsics.areEqual(this.LIZ, ((C1202580hI5) obj).LIZ);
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
        sb.append("HistoryExtra(firstGetHistoryScene=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1202580hI5() {
        this(null);
    }

    public C1202580hI5(String str) {
        this.LIZ = str;
    }
}
