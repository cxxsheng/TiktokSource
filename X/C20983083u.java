package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20983083u {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20983083u)) {
            return false;
        }
        C20983083u c20983083u = (C20983083u) obj;
        return this.LIZ == c20983083u.LIZ && Intrinsics.areEqual(this.LIZIZ, c20983083u.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadChildrenStatusResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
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

    public C20983083u() {
        this(-1, null);
    }

    public C20983083u(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
