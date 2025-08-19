package X;

import com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0rbi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1599150rbi {
    public long LIZIZ;
    public long LIZLLL;
    public final ArrayList<Long> LIZ = new ArrayList<>();
    public final ArrayList<Long> LIZJ = new ArrayList<>();
    public int LJ = 6;
    public int LJFF = 3;

    public final int LIZ() {
        return RangesKt___RangesKt.random(new IntRange(this.LJFF, this.LJ), Random.Default);
    }

    public final int LIZIZ() {
        long jRandom = RangesKt___RangesKt.random(new LongRange(0L, this.LIZLLL), Random.Default);
        Iterator<Long> it = this.LIZJ.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (jRandom <= it.next().longValue()) {
                return i;
            }
            i = i2;
        }
        return 0;
    }

    public final void LIZJ(List<ChatItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZIZ = 0L;
        this.LIZ.clear();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            long j = this.LIZIZ + list.get(i).h;
            this.LIZIZ = j;
            this.LIZ.add(Long.valueOf(j));
        }
    }

    public final void LIZLLL(int i, int i2, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZLLL = 0L;
        this.LIZJ.clear();
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            long jLongValue = this.LIZLLL + ((Number) arrayList.get(i3)).longValue();
            this.LIZLLL = jLongValue;
            this.LIZJ.add(Long.valueOf(jLongValue));
        }
        this.LJ = Math.max(i2, i);
        this.LJFF = Math.min(i2, i);
    }
}
