package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel;
import java.util.PriorityQueue;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vcE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753230vcE extends C1708580uSD {
    public final boolean b;
    public final int c;
    public final boolean d;
    public final Pair<Integer, PriorityChatStickTopBarModel> e;
    public final int f;
    public final PriorityQueue<PriorityChatStickTopBarModel> g;

    public C1753230vcE() {
        this(63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1753230vcE)) {
            return false;
        }
        C1753230vcE c1753230vcE = (C1753230vcE) obj;
        return this.b == c1753230vcE.b && this.c == c1753230vcE.c && this.d == c1753230vcE.d && Intrinsics.areEqual(this.e, c1753230vcE.e) && this.f == c1753230vcE.f && Intrinsics.areEqual(this.g, c1753230vcE.g);
    }

    public final int hashCode() {
        int i = (((((this.b ? 1231 : 1237) * 31) + this.c) * 31) + (this.d ? 1231 : 1237)) * 31;
        Pair<Integer, PriorityChatStickTopBarModel> pair = this.e;
        return ((((i + (pair == null ? 0 : pair.hashCode())) * 31) + this.f) * 31) + this.g.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatStickTopBarState(show=");
        sb.append(this.b);
        sb.append(", drawerState=");
        sb.append(this.c);
        sb.append(", changeDrawerStateWithAnimate=");
        sb.append(this.d);
        sb.append(", changeOne=");
        sb.append(this.e);
        sb.append(", toAddCount=");
        sb.append(this.f);
        sb.append(", floatingBarList=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1708580uSD
    public final boolean LIZ() {
        return this.b;
    }

    public /* synthetic */ C1753230vcE(int i) {
        boolean z;
        PriorityQueue priorityQueue;
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 32) != 0) {
            priorityQueue = new PriorityQueue();
        } else {
            priorityQueue = null;
        }
        this(false, 0, z, null, 0, priorityQueue);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1753230vcE(boolean z, int i, boolean z2, Pair<Integer, ? extends PriorityChatStickTopBarModel> pair, int i2, PriorityQueue<PriorityChatStickTopBarModel> floatingBarList) {
        super(z);
        Intrinsics.checkNotNullParameter(floatingBarList, "floatingBarList");
        this.b = z;
        this.c = i;
        this.d = z2;
        this.e = pair;
        this.f = i2;
        this.g = floatingBarList;
    }

    public static C1753230vcE LIZIZ(C1753230vcE c1753230vcE, boolean z, int i, boolean z2, Pair pair, int i2, PriorityQueue priorityQueue, int i3) {
        PriorityQueue floatingBarList = priorityQueue;
        int i4 = i2;
        Pair pair2 = pair;
        boolean z3 = z2;
        int i5 = i;
        boolean z4 = z;
        if ((i3 & 1) != 0) {
            z4 = c1753230vcE.b;
        }
        if ((i3 & 2) != 0) {
            i5 = c1753230vcE.c;
        }
        if ((i3 & 4) != 0) {
            z3 = c1753230vcE.d;
        }
        if ((i3 & 8) != 0) {
            pair2 = c1753230vcE.e;
        }
        if ((i3 & 16) != 0) {
            i4 = c1753230vcE.f;
        }
        if ((i3 & 32) != 0) {
            floatingBarList = c1753230vcE.g;
        }
        c1753230vcE.getClass();
        Intrinsics.checkNotNullParameter(floatingBarList, "floatingBarList");
        return new C1753230vcE(z4, i5, z3, pair2, i4, floatingBarList);
    }
}
