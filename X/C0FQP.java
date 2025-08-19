package X;

import androidx.compose.runtime.snapshots.SnapshotKt;
import java.util.Collection;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0FQP, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FQP {
    public static C0FR4 LIZ() {
        return SnapshotKt.LIZLLL(SnapshotKt.LIZIZ.LIZ(), null, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL() {
        /*
            java.lang.Object r2 = androidx.compose.runtime.snapshots.SnapshotKt.LIZJ
            monitor-enter(r2)
            java.util.concurrent.atomic.AtomicReference<androidx.compose.runtime.snapshots.GlobalSnapshot> r0 = androidx.compose.runtime.snapshots.SnapshotKt.LJIIIZ     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L1f
            androidx.compose.runtime.snapshots.GlobalSnapshot r0 = (androidx.compose.runtime.snapshots.GlobalSnapshot) r0     // Catch: java.lang.Throwable -> L1f
            androidx.compose.runtime.collection.IdentityArraySet<X.0FRD> r0 = r0.LJIIIIZZ     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L17
            boolean r1 = r0.LIZLLL()     // Catch: java.lang.Throwable -> L1f
            r0 = 1
            if (r1 != r0) goto L17
            goto L18
        L17:
            r0 = 0
        L18:
            monitor-exit(r2)
            if (r0 == 0) goto L1e
            androidx.compose.runtime.snapshots.SnapshotKt.LIZIZ()
        L1e:
            return
        L1f:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FQP.LIZLLL():void");
    }

    public static C0FOC LIZJ(Function2 function2) {
        SnapshotKt.LIZ(SnapshotKt.LIZ);
        synchronized (SnapshotKt.LIZJ) {
            SnapshotKt.LJII = CollectionsKt___CollectionsKt.plus((Collection<? extends Function2>) SnapshotKt.LJII, function2);
        }
        return new C0FOC(function2);
    }

    public static C0FR5 LJ(Function1 function1, Function1 function12) {
        C0FR5 c0fr5;
        C0FR5 c0fr5LJJIII;
        C0FR4 c0fr4LJFF = SnapshotKt.LJFF();
        if ((c0fr4LJFF instanceof C0FR5) && (c0fr5 = (C0FR5) c0fr4LJFF) != null && (c0fr5LJJIII = c0fr5.LJJIII(function1, function12)) != null) {
            return c0fr5LJJIII;
        }
        "Cannot create a mutable snapshot of an read-only snapshot".toString();
        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
    }

    public static Object LIZIZ(Function0 function0, Function1 function1) {
        C0FR4 c0fr7;
        C0FR5 c0fr5;
        if (function1 == null) {
            return function0.invoke();
        }
        C0FR4 c0fr4LIZ = SnapshotKt.LIZIZ.LIZ();
        if (c0fr4LIZ != null && !(c0fr4LIZ instanceof C0FR5)) {
            c0fr7 = c0fr4LIZ.LJIJI(function1);
        } else {
            if (c0fr4LIZ instanceof C0FR5) {
                c0fr5 = (C0FR5) c0fr4LIZ;
            } else {
                c0fr5 = null;
            }
            c0fr7 = new C0FR7(c0fr5, function1, null, true, false);
        }
        try {
            C0FR4 c0fr4LJIIIZ = c0fr7.LJIIIZ();
            try {
                return function0.invoke();
            } finally {
                C0FR4.LJIILL(c0fr4LJIIIZ);
            }
        } finally {
            c0fr7.LIZJ();
        }
    }
}
