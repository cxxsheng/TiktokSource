package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PeC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653970PeC {
    public final C653980PeD LIZ;
    public final int LIZIZ;
    public List<C653980PeD> LIZJ;

    public /* synthetic */ C653970PeC() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C653970PeC)) {
            return false;
        }
        C653970PeC c653970PeC = (C653970PeC) obj;
        return Intrinsics.areEqual(this.LIZ, c653970PeC.LIZ) && this.LIZIZ == c653970PeC.LIZIZ && Intrinsics.areEqual(this.LIZJ, c653970PeC.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        List<C653980PeD> list = this.LIZJ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MidiSegmentModel(durationModel=");
        sb.append(this.LIZ);
        sb.append(", tone=");
        sb.append(this.LIZIZ);
        sb.append(", matchedDuration=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C653970PeC(C653980PeD durationModel, int i, List<C653980PeD> list) {
        Intrinsics.checkNotNullParameter(durationModel, "durationModel");
        this.LIZ = durationModel;
        this.LIZIZ = i;
        this.LIZJ = list;
    }
}
