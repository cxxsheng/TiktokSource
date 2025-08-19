package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FzX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412400FzX {
    public static final /* synthetic */ int LIZJ = 0;

    @SerializedName("aggr_income_id")
    public final String LIZ;

    @SerializedName("shoot_comment_ab")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412400FzX)) {
            return false;
        }
        C412400FzX c412400FzX = (C412400FzX) obj;
        return Intrinsics.areEqual(this.LIZ, c412400FzX.LIZ) && this.LIZIZ == c412400FzX.LIZIZ;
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

    public C412400FzX() {
        this(null, false);
    }

    public C412400FzX(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
