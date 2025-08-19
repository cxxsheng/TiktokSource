package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.111O, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C111O {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("category_count")
    public final C111N LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C111O)) {
            return false;
        }
        C111O c111o = (C111O) obj;
        return this.LIZ == c111o.LIZ && Intrinsics.areEqual(this.LIZIZ, c111o.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C111N c111n = this.LIZIZ;
        return i + (c111n == null ? 0 : c111n.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowingListCategoryResp(statusCode=");
        sb.append(this.LIZ);
        sb.append(", categoryCount=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C111N LIZ() {
        return this.LIZIZ;
    }

    public C111O() {
        this(0, null);
    }

    public C111O(int i, C111N c111n) {
        this.LIZ = i;
        this.LIZIZ = c111n;
    }
}
