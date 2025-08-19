package X;

import androidx.collection.ObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393980FQb<T> extends C0FR2 {
    public static final Object LJII = new Object();
    public int LIZJ;
    public int LIZLLL;
    public ObjectIntMap<C0FRD> LJ = ObjectIntMapKt.emptyObjectIntMap();
    public Object LJFF = LJII;
    public int LJI;

    @Override // X.C0FR2
    public final C0FR2 LIZIZ() {
        return new C393980FQb();
    }

    @Override // X.C0FR2
    public final void LIZ(C0FR2 c0fr2) {
        Intrinsics.checkNotNull(c0fr2, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
        C393980FQb c393980FQb = (C393980FQb) c0fr2;
        this.LJ = c393980FQb.LJ;
        this.LJFF = c393980FQb.LJFF;
        this.LJI = c393980FQb.LJI;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(X.C0FOM<?> r6, X.C0FR4 r7) {
        /*
            r5 = this;
            java.lang.Object r4 = androidx.compose.runtime.snapshots.SnapshotKt.LIZJ
            monitor-enter(r4)
            int r1 = r5.LIZJ     // Catch: java.lang.Throwable -> L3e
            int r0 = r7.LIZLLL()     // Catch: java.lang.Throwable -> L3e
            r3 = 0
            if (r1 != r0) goto L16
            int r1 = r5.LIZLLL     // Catch: java.lang.Throwable -> L3e
            int r0 = r7.LJII()     // Catch: java.lang.Throwable -> L3e
            if (r1 != r0) goto L16
            r2 = 0
            goto L17
        L16:
            r2 = 1
        L17:
            monitor-exit(r4)
            java.lang.Object r1 = r5.LJFF
            java.lang.Object r0 = X.C393980FQb.LJII
            if (r1 == r0) goto L3d
            if (r2 == 0) goto L28
            int r1 = r5.LJI
            int r0 = r5.LIZLLL(r6, r7)
            if (r1 != r0) goto L3d
        L28:
            r3 = 1
            if (r2 == 0) goto L3d
            monitor-enter(r4)
            int r0 = r7.LIZLLL()     // Catch: java.lang.Throwable -> L39
            r5.LIZJ = r0     // Catch: java.lang.Throwable -> L39
            int r0 = r7.LJII()     // Catch: java.lang.Throwable -> L39
            r5.LIZLLL = r0     // Catch: java.lang.Throwable -> L39
            goto L3c
        L39:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        L3c:
            monitor-exit(r4)
        L3d:
            return r3
        L3e:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C393980FQb.LIZJ(X.0FOM, X.0FR4):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b7 A[PHI: r1
      0x00b7: PHI (r1v9 int) = (r1v8 int), (r1v11 int) binds: [B:17:0x0040, B:38:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZLLL(X.C0FOM<?> r19, X.C0FR4 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C393980FQb.LIZLLL(X.0FOM, X.0FR4):int");
    }
}
