package X;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UVQ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UVQ extends ECApiData {

    @SerializedName("small_window_labels")
    public final List<C1902320zUh> a;

    @SerializedName("refresh_cycle")
    public final Long b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UVQ)) {
            return false;
        }
        C0UVQ c0uvq = (C0UVQ) obj;
        return Intrinsics.areEqual(this.a, c0uvq.a) && Intrinsics.areEqual(this.b, c0uvq.b);
    }

    public final int hashCode() {
        List<C1902320zUh> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Long l = this.b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveSmallWindowResponse(smallWindowLabels=");
        sb.append(this.a);
        sb.append(", refreshCycle=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.b;
    }

    public final List<C1902320zUh> LIZIZ() {
        return this.a;
    }

    public C0UVQ() {
        this(null, null);
    }

    public C0UVQ(List<C1902320zUh> list, Long l) {
        this.a = list;
        this.b = l;
    }
}
