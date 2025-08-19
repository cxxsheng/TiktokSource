package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.086y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21065086y {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("data")
    public final C21064086x LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21065086y)) {
            return false;
        }
        C21065086y c21065086y = (C21065086y) obj;
        return Intrinsics.areEqual(this.LIZ, c21065086y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21065086y.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C21064086x c21064086x = this.LIZIZ;
        return iHashCode + (c21064086x != null ? c21064086x.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryUserPasswordSetStatusResponse(message=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C21064086x LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C21065086y(String str, C21064086x c21064086x) {
        this.LIZ = str;
        this.LIZIZ = c21064086x;
    }
}
