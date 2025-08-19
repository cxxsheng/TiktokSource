package androidx.compose.runtime.snapshots;

import X.C0FO0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;

/* loaded from: classes54.dex */
public final class SnapshotIdSet implements Iterable<Integer>, KMappedMarker {
    public static final SnapshotIdSet e = new SnapshotIdSet(0, 0, null, 0);
    public final long a;
    public final long b;
    public final int c;
    public final int[] d;

    @Override // java.lang.Iterable
    public final Iterator<Integer> iterator() {
        return SequencesKt__SequenceBuilderKt.sequence(new AnonymousClass1(null)).iterator();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(this, 10));
        Iterator<Integer> it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().intValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null && !(obj instanceof CharSequence)) {
                if (obj instanceof Character) {
                    sb2.append(((Character) obj).charValue());
                } else {
                    sb2.append((CharSequence) String.valueOf(obj));
                }
            } else {
                sb2.append((CharSequence) obj);
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }

    public final SnapshotIdSet LIZ(SnapshotIdSet snapshotIdSet) {
        SnapshotIdSet snapshotIdSet2 = e;
        if (snapshotIdSet == snapshotIdSet2) {
            return this;
        }
        if (this == snapshotIdSet2) {
            return snapshotIdSet2;
        }
        int i = snapshotIdSet.c;
        int i2 = this.c;
        if (i == i2) {
            int[] iArr = snapshotIdSet.d;
            int[] iArr2 = this.d;
            if (iArr == iArr2) {
                return new SnapshotIdSet(this.a & (~snapshotIdSet.a), this.b & (~snapshotIdSet.b), iArr2, i2);
            }
        }
        Iterator<Integer> it = snapshotIdSet.iterator();
        SnapshotIdSet snapshotIdSetLIZLLL = this;
        while (it.hasNext()) {
            snapshotIdSetLIZLLL = snapshotIdSetLIZLLL.LIZLLL(it.next().intValue());
        }
        return snapshotIdSetLIZLLL;
    }

    public final boolean LJ(int i) {
        int i2 = i - this.c;
        if (i2 >= 0) {
            if (i2 < 64) {
                if (((1 << i2) & this.b) != 0) {
                    return true;
                }
                return false;
            }
            if (i2 < 128 && ((1 << (i2 - 64)) & this.a) != 0) {
                return true;
            }
            return false;
        }
        int[] iArr = this.d;
        if (iArr != null && C0FO0.LIZ(i, iArr) >= 0) {
            return true;
        }
        return false;
    }

    public final SnapshotIdSet LIZLLL(int i) {
        int iLIZ;
        int i2 = this.c;
        int i3 = i - i2;
        if (i3 >= 0) {
            if (i3 < 64) {
                long j = 1 << i3;
                long j2 = this.b;
                if ((j2 & j) != 0) {
                    return new SnapshotIdSet(this.a, j2 & (~j), this.d, i2);
                }
            } else if (i3 < 128) {
                long j3 = 1 << (i3 - 64);
                long j4 = this.a;
                if ((j4 & j3) != 0) {
                    return new SnapshotIdSet(j4 & (~j3), this.b, this.d, i2);
                }
            }
        } else {
            int[] iArr = this.d;
            if (iArr != null && (iLIZ = C0FO0.LIZ(i, iArr)) >= 0) {
                int length = iArr.length - 1;
                if (length == 0) {
                    return new SnapshotIdSet(this.a, this.b, null, this.c);
                }
                int[] iArr2 = new int[length];
                if (iLIZ > 0) {
                    ArraysKt.copyInto(iArr, iArr2, 0, 0, iLIZ);
                }
                if (iLIZ < length) {
                    ArraysKt.copyInto(iArr, iArr2, iLIZ, iLIZ + 1, length + 1);
                }
                return new SnapshotIdSet(this.a, this.b, iArr2, this.c);
            }
        }
        return this;
    }

    public final SnapshotIdSet LJI(SnapshotIdSet snapshotIdSet) {
        SnapshotIdSet snapshotIdSet2 = e;
        if (snapshotIdSet == snapshotIdSet2) {
            return this;
        }
        if (this == snapshotIdSet2) {
            return snapshotIdSet;
        }
        int i = snapshotIdSet.c;
        int i2 = this.c;
        if (i == i2) {
            int[] iArr = snapshotIdSet.d;
            int[] iArr2 = this.d;
            if (iArr == iArr2) {
                return new SnapshotIdSet(this.a | snapshotIdSet.a, this.b | snapshotIdSet.b, iArr2, i2);
            }
        }
        if (this.d == null) {
            Iterator<Integer> it = iterator();
            while (it.hasNext()) {
                snapshotIdSet = snapshotIdSet.LJIIIIZZ(it.next().intValue());
            }
            return snapshotIdSet;
        }
        Iterator<Integer> it2 = snapshotIdSet.iterator();
        SnapshotIdSet snapshotIdSetLJIIIIZZ = this;
        while (it2.hasNext()) {
            snapshotIdSetLJIIIIZZ = snapshotIdSetLJIIIIZZ.LJIIIIZZ(it2.next().intValue());
        }
        return snapshotIdSetLJIIIIZZ;
    }

    @DebugMetadata(c = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1", f = "SnapshotIdSet.kt", i = {0, 0, 1, 1, 2, 2}, l = {295, 300, 307}, m = "invokeSuspend", n = {"$this$sequence", "belowBound", "$this$sequence", "index", "$this$sequence", "index"}, s = {"L$0", "L$1", "L$0", "I$0", "L$0", "I$0"})
    /* renamed from: androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1, reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Integer>, Continuation<? super Unit>, Object> {
        public int I$0;
        public int I$1;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = SnapshotIdSet.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super Integer> sequenceScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x00ba, code lost:
        
            if (r12 >= 64) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
        
            if (r10 >= 64) goto L41;
         */
        /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0030 -> B:8:0x0023). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0048 -> B:8:0x0023). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0070 -> B:23:0x0082). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0097 -> B:33:0x00b8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ac -> B:33:0x00b8). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instructions count: 211
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotIdSet.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.runtime.snapshots.SnapshotIdSet LJIIIIZZ(int r19) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotIdSet.LJIIIIZZ(int):androidx.compose.runtime.snapshots.SnapshotIdSet");
    }

    public SnapshotIdSet(long j, long j2, int[] iArr, int i) {
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = iArr;
    }
}
