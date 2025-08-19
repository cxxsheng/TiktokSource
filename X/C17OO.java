package X;

import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.profit.vote.VoteState;
import com.bytedance.android.live.profit.vote.VoteUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17OO, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17OO {
    public final long LIZ;
    public final long LIZIZ;
    public final PropertyOwner<VoteState> LIZJ;
    public final PropertyOwner<List<C0AQE>> LIZLLL;
    public final C17OQ LJ;

    public final long LIZ() {
        return this.LJ.LIZ();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Vote(id=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", state=");
        sb.append(this.LIZJ.c);
        sb.append(", clock=");
        sb.append(this.LJ);
        sb.append(", items=");
        sb.append(VoteUtilsKt.LIZLLL(this.LIZLLL.c));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C17OO(long j, long j2, VoteState initialState, List<C0AQE> initialItems) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(initialItems, "initialItems");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = new PropertyOwner<>(initialState);
        this.LIZLLL = new PropertyOwner<>(initialItems);
        this.LJ = new C17OQ();
    }
}
