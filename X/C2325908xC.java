package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08xC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2325908xC {

    @SerializedName("aggr_income_id")
    public final String LIZ;

    @SerializedName("shoot_comment_ab")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2325908xC)) {
            return false;
        }
        C2325908xC c2325908xC = (C2325908xC) obj;
        return Intrinsics.areEqual(this.LIZ, c2325908xC.LIZ) && this.LIZIZ == c2325908xC.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AggrInfo(aggrIncomeId=");
        sb.append(this.LIZ);
        sb.append(", shootCommentAd=");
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

    public C2325908xC() {
        this(null, false);
    }

    public C2325908xC(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
