package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bdm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C296990Bdm {

    @SerializedName("confirm")
    public String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C296990Bdm) && Intrinsics.areEqual(this.LIZ, ((C296990Bdm) obj).LIZ);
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
        sb.append("SnackbarConfig(confirm=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C296990Bdm() {
        this("确认");
    }

    public C296990Bdm(String str) {
        this.LIZ = str;
    }
}
