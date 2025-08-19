package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.feed.LoadMoreTrigger;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AlQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C276250AlQ {
    public final C276260AlR LIZ;
    public final ConcurrentLinkedQueue<Pair<Integer, Long>> LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public int LJ;
    public long LJFF;

    public final boolean LIZJ() {
        if (this.LIZ.LIZ() && this.LIZ.LIZJ()) {
            return true;
        }
        return false;
    }

    public C276250AlQ() {
        C276260AlR value = new SSettingKey<C276260AlR>() { // from class: X.0AlS
            {
                new C276260AlR();
                new C276260AlR();
            }
        }.getValue();
        this.LIZ = value;
        this.LIZIZ = new ConcurrentLinkedQueue<>();
        this.LIZJ = value.LIZIZ();
        this.LIZLLL = value.LJ();
        this.LJFF = System.currentTimeMillis();
    }

    public final void LIZIZ(int i) {
        if (i != this.LJ) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LJFF;
            int i2 = this.LJ;
            if (this.LIZIZ.size() >= this.LIZJ) {
                this.LIZIZ.poll();
            }
            this.LIZIZ.add(new Pair<>(Integer.valueOf(i2), Long.valueOf(jCurrentTimeMillis)));
            this.LJ = i;
            this.LJFF = System.currentTimeMillis();
        }
    }

    public final boolean LIZ(int i, int i2, String trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (trigger.equals(LoadMoreTrigger.PAGE_END_STRATEGY_TRIGGER.getSource())) {
            if (i <= i2 + this.LIZ.LIZLLL()) {
                return true;
            }
            return false;
        }
        Iterator<Pair<Integer, Long>> it = this.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        long jLongValue = 0;
        int i3 = 0;
        while (it.hasNext()) {
            Pair<Integer, Long> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            jLongValue += next.getSecond().longValue();
            i3++;
        }
        if (i3 > 0) {
            if (jLongValue / i3 < this.LIZLLL) {
                if (i <= i2 + this.LIZ.LIZLLL()) {
                    return true;
                }
                return false;
            }
            if (i <= i2) {
                return true;
            }
            return false;
        }
        if (i <= i2) {
            return true;
        }
        return false;
    }
}
