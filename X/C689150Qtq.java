package X;

import com.bytedance.creativex.recorder.filter.api.SwitchDirection;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.filter.FilterBean;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qtq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C689150Qtq {
    public final Pair<FilterBean, C0R72> LIZ;
    public final Pair<FilterBean, C0R72> LIZIZ;
    public final SwitchDirection LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C689150Qtq)) {
            return false;
        }
        C689150Qtq c689150Qtq = (C689150Qtq) obj;
        return Intrinsics.areEqual(this.LIZ, c689150Qtq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c689150Qtq.LIZIZ) && this.LIZJ == c689150Qtq.LIZJ;
    }

    public final int hashCode() {
        Pair<FilterBean, C0R72> pair = this.LIZ;
        int iHashCode = (pair == null ? 0 : pair.hashCode()) * 31;
        Pair<FilterBean, C0R72> pair2 = this.LIZIZ;
        return ((iHashCode + (pair2 != null ? pair2.hashCode() : 0)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterSwitchEvent(prev=");
        sb.append(this.LIZ);
        sb.append(", cur=");
        sb.append(this.LIZIZ);
        sb.append(", direction=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C689150Qtq(Pair<? extends FilterBean, C0R72> pair, Pair<? extends FilterBean, C0R72> pair2, SwitchDirection direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        this.LIZ = pair;
        this.LIZIZ = pair2;
        this.LIZJ = direction;
    }
}
