package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07m8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2002507m8 {

    @SerializedName("data")
    public final List<C1845030y0I> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2002507m8) && Intrinsics.areEqual(this.LIZ, ((C2002507m8) obj).LIZ);
    }

    public final int hashCode() {
        List<C1845030y0I> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMRecentShareReportBody(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2002507m8() {
        this(null);
    }

    public C2002507m8(List<C1845030y0I> list) {
        this.LIZ = list;
    }
}
