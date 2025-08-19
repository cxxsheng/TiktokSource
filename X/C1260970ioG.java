package X;

import android.util.LongSparseArray;
import java.util.LinkedList;

/* renamed from: X.0ioG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1260970ioG {
    public final LinkedList<C1260980ioH> LIZ = new LinkedList<>();
    public final LongSparseArray<C1260980ioH> LIZIZ = new LongSparseArray<>();

    public final void LIZ(int i, String str, long j, String str2, long j2) {
        synchronized (this.LIZ) {
            if (this.LIZ.size() < 384) {
                C1260980ioH c1260980ioH = new C1260980ioH(i, str, j, str2, j2);
                this.LIZ.offer(c1260980ioH);
                this.LIZIZ.put(j, c1260980ioH);
            } else {
                C1260980ioH c1260980ioHRemove = this.LIZ.remove();
                this.LIZIZ.delete(c1260980ioHRemove.LIZ);
                LinkedList<C1260980ioH> linkedList = this.LIZ;
                c1260980ioHRemove.LIZ = j;
                c1260980ioHRemove.LIZIZ = str;
                c1260980ioHRemove.LIZJ = str2;
                c1260980ioHRemove.LIZLLL = i;
                c1260980ioHRemove.LJ = j2;
                linkedList.offer(c1260980ioHRemove);
                this.LIZIZ.put(j, c1260980ioHRemove);
            }
        }
    }
}
