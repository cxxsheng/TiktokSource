package X;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12sa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19935712sa extends C19939112t8 {
    public static final C19935712sa LJIIL = new C19935712sa();

    public C19935712sa() {
        super(30000, "f_play2", "seq_");
    }

    @Override // X.C19939112t8
    public final void LJI(String aid) {
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (!this.LJI) {
            return;
        }
        C19935612sZ c19935612sZ = this.LJIIIIZZ;
        c19935612sZ.LIZLLL.writeLock().lock();
        try {
            Map<String, Integer> map = c19935612sZ.LIZJ;
            Integer num = (Integer) ((ConcurrentHashMap) map).get(aid);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            ((ConcurrentHashMap) map).put(aid, Integer.valueOf(iIntValue + 1));
            c19935612sZ.LIZ.add(aid);
            ArrayList<Integer> arrayList = c19935612sZ.LIZIZ;
            Integer num2 = (Integer) ((ConcurrentHashMap) c19935612sZ.LIZJ).get(aid);
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = 1;
            }
            arrayList.add(Integer.valueOf(iIntValue2 - 1));
        } finally {
            c19935612sZ.LIZLLL.writeLock().unlock();
        }
    }
}
