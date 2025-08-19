package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C368401Ol {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C368401Ol)) {
            return false;
        }
        C368401Ol c368401Ol = (C368401Ol) obj;
        return this.LIZ == c368401Ol.LIZ && Intrinsics.areEqual(this.LIZIZ, c368401Ol.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportLocalPermissionResponse(status_code=");
        sb.append(this.LIZ);
        sb.append(", status_msg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C368401Ol() {
        this(-1, null);
    }

    public C368401Ol(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
