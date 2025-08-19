package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DQC, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DQC {
    public final List<C0DQ9> LIZIZ;
    public final boolean LIZ = true;
    public final boolean LIZJ = true;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DQC)) {
            return false;
        }
        C0DQC c0dqc = (C0DQC) obj;
        return this.LIZ == c0dqc.LIZ && Intrinsics.areEqual(this.LIZIZ, c0dqc.LIZIZ) && this.LIZJ == c0dqc.LIZJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<C0DQ9> list = this.LIZIZ;
        return ((i + (list == null ? 0 : list.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InFeedCardListStyleRequestState(success=");
        sb.append(this.LIZ);
        sb.append(", feedCardList=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0DQC(List list) {
        this.LIZIZ = list;
    }
}
