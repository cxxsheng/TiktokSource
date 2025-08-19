package androidx.compose.animation;

import X.C0F4Z;
import X.C0FH2;
import androidx.compose.ui.node.NodeCoordinator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes54.dex */
public final class AnimatedContentMeasurePolicy implements C0FH2 {
    public final AnimatedContentTransitionScopeImpl<?> LIZ;

    public AnimatedContentMeasurePolicy(AnimatedContentTransitionScopeImpl<?> animatedContentTransitionScopeImpl) {
        this.LIZ = animatedContentTransitionScopeImpl;
    }

    @Override // X.C0FH2
    public final int LIZ(NodeCoordinator nodeCoordinator, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(((C0F4Z) list.get(0)).LJIIIIZZ(i));
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                Integer numValueOf2 = Integer.valueOf(((C0F4Z) list.get(i2)).LJIIIIZZ(i));
                if (numValueOf2.compareTo(numValueOf) > 0) {
                    numValueOf = numValueOf2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        if (numValueOf == null) {
            return 0;
        }
        return numValueOf.intValue();
    }

    @Override // X.C0FH2
    public final int LIZIZ(NodeCoordinator nodeCoordinator, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(((C0F4Z) list.get(0)).LJIILL(i));
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                Integer numValueOf2 = Integer.valueOf(((C0F4Z) list.get(i2)).LJIILL(i));
                if (numValueOf2.compareTo(numValueOf) > 0) {
                    numValueOf = numValueOf2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        if (numValueOf == null) {
            return 0;
        }
        return numValueOf.intValue();
    }

    @Override // X.C0FH2
    public final int LIZJ(NodeCoordinator nodeCoordinator, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(((C0F4Z) list.get(0)).LJ(i));
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                Integer numValueOf2 = Integer.valueOf(((C0F4Z) list.get(i2)).LJ(i));
                if (numValueOf2.compareTo(numValueOf) > 0) {
                    numValueOf = numValueOf2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        if (numValueOf == null) {
            return 0;
        }
        return numValueOf.intValue();
    }

    @Override // X.C0FH2
    public final int LIZLLL(NodeCoordinator nodeCoordinator, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(((C0F4Z) list.get(0)).LJIILJJIL(i));
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                Integer numValueOf2 = Integer.valueOf(((C0F4Z) list.get(i2)).LJIILJJIL(i));
                if (numValueOf2.compareTo(numValueOf) > 0) {
                    numValueOf = numValueOf2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        if (numValueOf == null) {
            return 0;
        }
        return numValueOf.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007c  */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Iterator, kotlin.collections.IntIterator] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Iterator, kotlin.collections.IntIterator] */
    @Override // X.C0FH2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC387300F0j LJ(X.InterfaceC387420F0v r16, java.util.List<? extends X.C0F3U> r17, long r18) {
        /*
            r15 = this;
            r8 = r17
            int r6 = r8.size()
            X.0FCX[] r10 = new X.C0FCX[r6]
            int r9 = r8.size()
            r13 = 0
            r7 = 0
        Le:
            r5 = 1
            r0 = r18
            if (r7 >= r9) goto L32
            java.lang.Object r4 = r8.get(r7)
            X.0F3U r4 = (X.C0F3U) r4
            java.lang.Object r3 = r4.LJJJ()
            boolean r2 = r3 instanceof X.C388940F6r
            if (r2 == 0) goto L2f
            X.0F6r r3 = (X.C388940F6r) r3
            if (r3 == 0) goto L2f
            boolean r2 = r3.LIZIZ
            if (r2 != r5) goto L2f
            X.0FCX r0 = r4.LJJI(r0)
            r10[r7] = r0
        L2f:
            int r7 = r7 + 1
            goto Le
        L32:
            int r7 = r8.size()
            r4 = 0
        L37:
            if (r4 >= r7) goto L4c
            java.lang.Object r3 = r8.get(r4)
            X.0F3U r3 = (X.C0F3U) r3
            r2 = r10[r4]
            if (r2 != 0) goto L49
            X.0FCX r2 = r3.LJJI(r0)
            r10[r4] = r2
        L49:
            int r4 = r4 + 1
            goto L37
        L4c:
            if (r6 == 0) goto L7c
            r4 = r10[r13]
            int r1 = kotlin.collections.ArraysKt.getLastIndex(r10)
            if (r1 == 0) goto L7e
            if (r4 == 0) goto L7a
            int r3 = r4.a
        L5a:
            kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
            r0.<init>(r5, r1)
            kotlin.collections.IntIterator r2 = r0.iterator()
        L63:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L7e
            int r0 = r2.nextInt()
            r1 = r10[r0]
            if (r1 == 0) goto L78
            int r0 = r1.a
        L73:
            if (r3 >= r0) goto L63
            r4 = r1
            r3 = r0
            goto L63
        L78:
            r0 = 0
            goto L73
        L7a:
            r3 = 0
            goto L5a
        L7c:
            r12 = 0
            goto L82
        L7e:
            if (r4 == 0) goto L7c
            int r12 = r4.a
        L82:
            if (r6 == 0) goto Lb6
            r4 = r10[r13]
            int r1 = kotlin.collections.ArraysKt.getLastIndex(r10)
            if (r1 == 0) goto Lb2
            if (r4 == 0) goto Lb0
            int r3 = r4.b
        L90:
            kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
            r0.<init>(r5, r1)
            kotlin.collections.IntIterator r2 = r0.iterator()
        L99:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lb2
            int r0 = r2.nextInt()
            r1 = r10[r0]
            if (r1 == 0) goto Lae
            int r0 = r1.b
        La9:
            if (r3 >= r0) goto L99
            r4 = r1
            r3 = r0
            goto L99
        Lae:
            r0 = 0
            goto La9
        Lb0:
            r3 = 0
            goto L90
        Lb2:
            if (r4 == 0) goto Lb6
            int r13 = r4.b
        Lb6:
            r11 = r15
            androidx.compose.animation.AnimatedContentTransitionScopeImpl<?> r2 = r11.LIZ
            long r0 = X.C386400Eyh.LIZ(r12, r13)
            androidx.compose.runtime.ParcelableSnapshotMutableState r3 = r2.LIZJ
            X.0F47 r2 = new X.0F47
            r2.<init>(r0)
            r3.setValue(r2)
            kotlin.jvm.internal.ALambdaS6S0202000_8 r9 = new kotlin.jvm.internal.ALambdaS6S0202000_8
            r14 = 0
            r9.<init>(r10, r11, r12, r13, r14)
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            r1 = r16
            X.0F0j r0 = r1.LJJIL(r12, r13, r0, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.AnimatedContentMeasurePolicy.LJ(X.0F0v, java.util.List, long):X.0F0j");
    }
}
