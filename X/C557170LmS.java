package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LmS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557170LmS {
    public final boolean LIZ;
    public final List<? extends Object> LIZIZ;

    public C557170LmS() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C557170LmS)) {
            return false;
        }
        C557170LmS c557170LmS = (C557170LmS) obj;
        return this.LIZ == c557170LmS.LIZ && Intrinsics.areEqual(this.LIZIZ, c557170LmS.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<? extends Object> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adapterNotify:");
        sb.append(this.LIZ);
        sb.append(", data:");
        List<? extends Object> list = this.LIZIZ;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C557170LmS(int i) {
        this(true, null);
    }

    public C557170LmS(boolean z, List<? extends Object> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
