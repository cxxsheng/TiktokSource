package X;

import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QGn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671780QGn {
    public final HashMap<Integer, CopyOnWriteArrayList<InterfaceC671790QGo>> LIZ = new HashMap<>();

    public final int LIZIZ() {
        int size = 0;
        for (CopyOnWriteArrayList<InterfaceC671790QGo> copyOnWriteArrayList : this.LIZ.values()) {
            if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                size += copyOnWriteArrayList.size();
            }
        }
        return size;
    }

    public final int LIZ(int i) {
        CopyOnWriteArrayList<InterfaceC671790QGo> copyOnWriteArrayList = this.LIZ.get(Integer.valueOf(i));
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return 0;
        }
        return copyOnWriteArrayList.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0028 A[PHI: r2
      0x0028: PHI (r2v2 X.0QGo) = (r2v0 X.0QGo), (r2v4 X.0QGo) binds: [B:9:0x001a, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC671790QGo LIZJ(int r5) {
        /*
            r4 = this;
            java.util.HashMap<java.lang.Integer, java.util.concurrent.CopyOnWriteArrayList<X.0QGo>> r1 = r4.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            java.lang.Object r3 = r1.get(r0)
            java.util.concurrent.CopyOnWriteArrayList r3 = (java.util.concurrent.CopyOnWriteArrayList) r3
            r1 = 0
            if (r3 == 0) goto L15
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L1c
        L15:
            r0 = 1
            r2 = 0
            if (r0 == 0) goto L1a
            return r2
        L1a:
            if (r3 == 0) goto L28
        L1c:
            java.lang.Object r2 = r3.remove(r1)
            X.0QGo r2 = (X.InterfaceC671790QGo) r2
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L31
        L28:
            java.util.HashMap<java.lang.Integer, java.util.concurrent.CopyOnWriteArrayList<X.0QGo>> r1 = r4.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r1.remove(r0)
        L31:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C671780QGn.LIZJ(int):X.0QGo");
    }

    public final void LIZLLL(InterfaceC671790QGo task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (this.LIZ.get(Integer.valueOf(task.getType())) == null) {
            CopyOnWriteArrayList<InterfaceC671790QGo> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList.add(task);
            this.LIZ.put(Integer.valueOf(task.getType()), copyOnWriteArrayList);
        } else {
            CopyOnWriteArrayList<InterfaceC671790QGo> copyOnWriteArrayList2 = this.LIZ.get(Integer.valueOf(task.getType()));
            if (copyOnWriteArrayList2 == null) {
                return;
            }
            copyOnWriteArrayList2.add(task);
        }
    }
}
