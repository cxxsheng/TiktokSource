package X;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.138e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C200029138e {
    public final ReentrantReadWriteLock LIZ = new ReentrantReadWriteLock();
    public final float[][] LIZIZ;
    public final float[][] LIZJ;
    public final float[][] LIZLLL;

    public C200029138e() {
        Class cls = Float.TYPE;
        this.LIZIZ = (float[][]) Array.newInstance((Class<?>) cls, 100, 3);
        this.LIZJ = (float[][]) Array.newInstance((Class<?>) cls, 100, 3);
        this.LIZLLL = (float[][]) Array.newInstance((Class<?>) cls, 100, 3);
    }

    public final void LIZ(List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9) {
        this.LIZ.writeLock().lock();
        try {
            for (int iMax = Math.max(0, 0); iMax < 100; iMax++) {
                this.LIZIZ[iMax][0] = ((Float) ((ArrayList) list).get(iMax)).floatValue();
                this.LIZIZ[iMax][1] = ((Float) ((ArrayList) list2).get(iMax)).floatValue();
                this.LIZIZ[iMax][2] = ((Float) ((ArrayList) list3).get(iMax)).floatValue();
                this.LIZJ[iMax][0] = ((Float) ((ArrayList) list4).get(iMax)).floatValue();
                this.LIZJ[iMax][1] = ((Float) ((ArrayList) list5).get(iMax)).floatValue();
                this.LIZJ[iMax][2] = ((Float) ((ArrayList) list6).get(iMax)).floatValue();
                this.LIZLLL[iMax][0] = ((Float) ((ArrayList) list7).get(iMax)).floatValue();
                this.LIZLLL[iMax][1] = ((Float) ((ArrayList) list8).get(iMax)).floatValue();
                this.LIZLLL[iMax][2] = ((Float) ((ArrayList) list9).get(iMax)).floatValue();
            }
        } finally {
            this.LIZ.writeLock().unlock();
        }
    }
}
