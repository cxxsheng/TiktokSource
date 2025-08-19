package X;

import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lm7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374960lm7 {
    public final JediUnitEvent LIZ;
    public final JediUnitEvent LIZIZ;
    public final List<Memento> LIZJ;
    public final Pair<Integer, Integer> LIZLLL;
    public final JediUnitEvent LJ;
    public final Integer LJFF;
    public final Pair<Integer, Boolean> LJI;

    public C1374960lm7() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1374960lm7)) {
            return false;
        }
        C1374960lm7 c1374960lm7 = (C1374960lm7) obj;
        return Intrinsics.areEqual(this.LIZ, c1374960lm7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1374960lm7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1374960lm7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1374960lm7.LIZLLL) && Intrinsics.areEqual(this.LJ, c1374960lm7.LJ) && Intrinsics.areEqual(this.LJFF, c1374960lm7.LJFF) && Intrinsics.areEqual(this.LJI, c1374960lm7.LJI);
    }

    public final int hashCode() {
        JediUnitEvent jediUnitEvent = this.LIZ;
        int iHashCode = (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode()) * 31;
        JediUnitEvent jediUnitEvent2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31;
        List<Memento> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Pair<Integer, Integer> pair = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (pair == null ? 0 : pair.hashCode())) * 31;
        JediUnitEvent jediUnitEvent3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (jediUnitEvent3 == null ? 0 : jediUnitEvent3.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Pair<Integer, Boolean> pair2 = this.LJI;
        return iHashCode6 + (pair2 != null ? pair2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoriesThumbnailState(loadMore=");
        sb.append(this.LIZ);
        sb.append(", callInit=");
        sb.append(this.LIZIZ);
        sb.append(", appendList=");
        sb.append(this.LIZJ);
        sb.append(", onMementoDataRemoved=");
        sb.append(this.LIZLLL);
        sb.append(", dataRemovedFromDeleteCheck=");
        sb.append(this.LJ);
        sb.append(", showLoadingEvent=");
        sb.append(this.LJFF);
        sb.append(", moduleVisibilityEvent=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1374960lm7(int i) {
        this(null, null, null, null, null, null, null);
    }

    public C1374960lm7(JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, List<Memento> list, Pair<Integer, Integer> pair, JediUnitEvent jediUnitEvent3, Integer num, Pair<Integer, Boolean> pair2) {
        this.LIZ = jediUnitEvent;
        this.LIZIZ = jediUnitEvent2;
        this.LIZJ = list;
        this.LIZLLL = pair;
        this.LJ = jediUnitEvent3;
        this.LJFF = num;
        this.LJI = pair2;
    }

    public static C1374960lm7 LIZ(C1374960lm7 c1374960lm7, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, List list, Pair pair, JediUnitEvent jediUnitEvent3, Integer num, Pair pair2, int i) {
        Pair pair3 = pair2;
        Integer num2 = num;
        JediUnitEvent jediUnitEvent4 = jediUnitEvent3;
        Pair pair4 = pair;
        List list2 = list;
        JediUnitEvent jediUnitEvent5 = jediUnitEvent2;
        JediUnitEvent jediUnitEvent6 = jediUnitEvent;
        if ((i & 1) != 0) {
            jediUnitEvent6 = c1374960lm7.LIZ;
        }
        if ((i & 2) != 0) {
            jediUnitEvent5 = c1374960lm7.LIZIZ;
        }
        if ((i & 4) != 0) {
            list2 = c1374960lm7.LIZJ;
        }
        if ((i & 8) != 0) {
            pair4 = c1374960lm7.LIZLLL;
        }
        if ((i & 16) != 0) {
            jediUnitEvent4 = c1374960lm7.LJ;
        }
        if ((i & 32) != 0) {
            num2 = c1374960lm7.LJFF;
        }
        if ((i & 64) != 0) {
            pair3 = c1374960lm7.LJI;
        }
        c1374960lm7.getClass();
        return new C1374960lm7(jediUnitEvent6, jediUnitEvent5, list2, pair4, jediUnitEvent4, num2, pair3);
    }
}
