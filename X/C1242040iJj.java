package X;

import X.AnonymousClass0268;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242040iJj<T extends AnonymousClass0268<T>> {
    public C1242050iJk<T> LIZ;
    public final ReentrantReadWriteLock LIZIZ = new ReentrantReadWriteLock();

    public final List<T> LIZIZ() {
        C1242050iJk<T> c1242050iJk = this.LIZ;
        if (c1242050iJk == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1242050iJk.LIZ(jCurrentTimeMillis)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        while (c1242050iJk.LIZ != null) {
            arrayList.add(c1242050iJk.LIZIZ);
            C1242050iJk<T> c1242050iJk2 = c1242050iJk.LIZ;
            if (c1242050iJk2 == null) {
                Intrinsics.throwNpe();
            }
            if (c1242050iJk2.LIZ(jCurrentTimeMillis)) {
                break;
            }
            c1242050iJk = c1242050iJk2;
        }
        if (c1242050iJk.LIZ(jCurrentTimeMillis)) {
            return arrayList;
        }
        arrayList.add(c1242050iJk.LIZIZ);
        return arrayList;
    }

    public final void LIZ(T t2) {
        C1242050iJk<T> c1242050iJk = new C1242050iJk<>(null, t2);
        C1242050iJk<T> c1242050iJk2 = this.LIZ;
        if (c1242050iJk2 == null) {
            this.LIZ = c1242050iJk;
            return;
        }
        long j = t2.LIZJ;
        T t3 = c1242050iJk2.LIZIZ;
        long j2 = t3.LIZJ;
        if (j < j2) {
            c1242050iJk.LIZ = c1242050iJk2;
            this.LIZ = c1242050iJk;
            return;
        }
        if (j == j2) {
            if (Intrinsics.areEqual(t2.LJ, t3.LJ)) {
                c1242050iJk2.LIZIZ.LIZIZ(t2);
                return;
            } else {
                c1242050iJk.LIZ = c1242050iJk2;
                this.LIZ = c1242050iJk;
                return;
            }
        }
        while (true) {
            C1242050iJk<T> c1242050iJk3 = c1242050iJk2.LIZ;
            if (c1242050iJk3 == null) {
                break;
            }
            T t4 = c1242050iJk.LIZIZ;
            long j3 = t4.LIZJ;
            T t5 = c1242050iJk3.LIZIZ;
            long j4 = t5.LIZJ;
            if (j3 < j4) {
                c1242050iJk2.LIZ = c1242050iJk;
                c1242050iJk.LIZ = c1242050iJk3;
                break;
            } else if (j3 == j4) {
                if (Intrinsics.areEqual(t4.LJ, t5.LJ)) {
                    c1242050iJk3.LIZIZ.LIZIZ(c1242050iJk.LIZIZ);
                } else {
                    c1242050iJk2.LIZ = c1242050iJk;
                    c1242050iJk.LIZ = c1242050iJk3;
                }
            } else {
                c1242050iJk2 = c1242050iJk3;
            }
        }
        if (c1242050iJk2.LIZ != null || c1242050iJk2.LIZIZ.LIZ(c1242050iJk.LIZIZ)) {
            return;
        }
        c1242050iJk2.LIZ = c1242050iJk;
    }
}
