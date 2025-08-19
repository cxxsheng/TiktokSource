package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FzV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412380FzV {

    @SerializedName("aggr_income_id")
    public final String LIZ;

    @SerializedName("shoot_comment_ab")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412380FzV)) {
            return false;
        }
        C412380FzV c412380FzV = (C412380FzV) obj;
        return Intrinsics.areEqual(this.LIZ, c412380FzV.LIZ) && this.LIZIZ == c412380FzV.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AggrInfo(aggrIncomeId=");
        sb.append(this.LIZ);
        sb.append(", shootCommentAb=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C412380FzV() {
        this(null, false);
    }

    public C412380FzV(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
