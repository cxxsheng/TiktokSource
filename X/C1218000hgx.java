package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hgx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218000hgx {

    @SerializedName("search_params")
    public final C1218010hgy LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1218000hgx) && Intrinsics.areEqual(this.LIZ, ((C1218000hgx) obj).LIZ);
    }

    public final int hashCode() {
        C1218010hgy c1218010hgy = this.LIZ;
        if (c1218010hgy == null) {
            return 0;
        }
        return c1218010hgy.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchParamsRuslt(searchParams=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1218000hgx() {
        this(null);
    }

    public C1218000hgx(C1218010hgy c1218010hgy) {
        this.LIZ = c1218010hgy;
    }
}
