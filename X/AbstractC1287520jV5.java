package X;

import X.AbstractC1287560jV9;
import com.bytedance.apm.core.ActivityLifeObserver;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0jV5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1287520jV5<T extends AbstractC1287560jV9> implements C0H5V {
    public final String LIZ;
    public long LIZIZ;
    public final ConcurrentHashMap<Integer, T> LIZLLL = new ConcurrentHashMap<>();
    public boolean LIZJ = ActivityLifeObserver.getInstance().isForeground();

    public abstract void LJFF(T t2, long j, long j2);

    @Override // X.C0H5V
    public final void LIZLLL() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LIZLLL.size() != 0) {
            long j = this.LIZIZ;
            if (jCurrentTimeMillis - j >= 600000) {
                LJI(j, jCurrentTimeMillis);
            }
        }
        this.LIZIZ = jCurrentTimeMillis;
    }

    public AbstractC1287520jV5(String str) {
        this.LIZ = str;
    }

    public void LJI(long j, long j2) {
        Iterator<Map.Entry<Integer, T>> it = this.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            T value = it.next().getValue();
            long j3 = value.LIZIZ;
            if (0 < j3 && j3 < value.LIZ) {
                it.remove();
            } else if (0 < j3 && j3 < j) {
                it.remove();
            } else if (j2 >= value.LIZ) {
                LJFF(value, j, j2);
            }
        }
    }
}
