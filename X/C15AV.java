package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15AV, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C15AV implements C0LRA {
    public final List<C159X> LIZ;
    public final int LIZIZ;

    public C15AV() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15AV)) {
            return false;
        }
        C15AV c15av = (C15AV) obj;
        return Intrinsics.areEqual(this.LIZ, c15av.LIZ) && this.LIZIZ == c15av.LIZIZ;
    }

    public final int hashCode() {
        List<C159X> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeTagFilterState(subTab=");
        sb.append(this.LIZ);
        sb.append(", firstAnchorPos=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C15AV(int i) {
        this(null, 0);
    }

    public C15AV(List<C159X> list, int i) {
        this.LIZ = list;
        this.LIZIZ = i;
    }
}
