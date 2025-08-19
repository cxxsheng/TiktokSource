package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l6a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349210l6a {

    @SerializedName("book_detail")
    public C10EY LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1349210l6a) && Intrinsics.areEqual(this.LIZ, ((C1349210l6a) obj).LIZ);
    }

    public final int hashCode() {
        C10EY c10ey = this.LIZ;
        if (c10ey == null) {
            return 0;
        }
        return c10ey.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxContent(bookDetail=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1349210l6a() {
        this(null);
    }

    public C1349210l6a(C10EY c10ey) {
        this.LIZ = c10ey;
    }
}
