package androidx.collection;

import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* loaded from: classes39.dex */
public final class MutableScatterMap$MutableMapWrapper$entries$1$iterator$1<K, V> implements Iterator<Map.Entry<K, V>>, KMutableIterator {
    public int current = -1;
    public Iterator<? extends Map.Entry<K, V>> iterator;
    public final /* synthetic */ MutableScatterMap<K, V> this$0;

    public final int getCurrent() {
        return this.current;
    }

    public final Iterator<Map.Entry<K, V>> getIterator() {
        return this.iterator;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iterator.hasNext();
    }

    @Override // java.util.Iterator
    public Map.Entry<K, V> next() {
        return this.iterator.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        int i = this.current;
        if (i != -1) {
            this.this$0.removeValueAt(i);
            this.current = -1;
        }
    }

    public final void setCurrent(int i) {
        this.current = i;
    }

    public final void setIterator(Iterator<? extends Map.Entry<K, V>> it) {
        Intrinsics.checkNotNullParameter(it, "<set-?>");
        this.iterator = it;
    }

    public MutableScatterMap$MutableMapWrapper$entries$1$iterator$1(MutableScatterMap<K, V> mutableScatterMap) {
        this.this$0 = mutableScatterMap;
        this.iterator = SequencesKt__SequenceBuilderKt.iterator(new AnonymousClass1(mutableScatterMap, this, null));
    }

    @DebugMetadata(c = "androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1", f = "ScatterMap.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1312}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$3", "I$0", "I$1", "J$0", "I$2", "I$3"})
    /* renamed from: androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1, reason: invalid class name */
    /* loaded from: classes47.dex */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Map.Entry<K, V>>, Continuation<? super Unit>, Object> {
        public int I$0;
        public int I$1;
        public int I$2;
        public int I$3;
        public long J$0;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public int label;
        public final /* synthetic */ MutableScatterMap<K, V> this$0;
        public final /* synthetic */ MutableScatterMap$MutableMapWrapper$entries$1$iterator$1 this$1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MutableScatterMap mutableScatterMap, MutableScatterMap$MutableMapWrapper$entries$1$iterator$1 mutableScatterMap$MutableMapWrapper$entries$1$iterator$1, Continuation continuation) {
            super(2, continuation);
            this.this$0 = mutableScatterMap;
            this.this$1 = mutableScatterMap$MutableMapWrapper$entries$1$iterator$1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.this$1, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super Map.Entry<K, V>> sequenceScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x008f  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0098  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x009c  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003b -> B:7:0x002e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0069 -> B:6:0x002c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x008d -> B:21:0x009a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x008f -> B:8:0x0031). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                r18 = this;
                java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                r12 = r18
                int r1 = r12.label
                r10 = 8
                r0 = 1
                if (r1 == 0) goto L6c
                if (r1 != r0) goto L9f
                int r13 = r12.I$3
                int r0 = r12.I$2
                long r2 = r12.J$0
                int r4 = r12.I$1
                int r5 = r12.I$0
                java.lang.Object r9 = r12.L$3
                long[] r9 = (long[]) r9
                java.lang.Object r8 = r12.L$2
                androidx.collection.ScatterMap r8 = (androidx.collection.ScatterMap) r8
                java.lang.Object r7 = r12.L$1
                androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1 r7 = (androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1) r7
                java.lang.Object r6 = r12.L$0
                kotlin.sequences.SequenceScope r6 = (kotlin.sequences.SequenceScope) r6
                kotlin.ResultKt.throwOnFailure(r19)
            L2c:
                r10 = 8
            L2e:
                long r2 = r2 >> r10
                int r13 = r13 + 1
            L31:
                if (r13 >= r0) goto L98
                r14 = 255(0xff, double:1.26E-321)
                long r16 = r2 & r14
                r14 = 128(0x80, double:6.32E-322)
                int r1 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
                if (r1 >= 0) goto L2e
                int r1 = r4 << 3
                int r1 = r1 + r13
                r7.setCurrent(r1)
                androidx.collection.MutableMapEntry r14 = new androidx.collection.MutableMapEntry
                java.lang.Object[] r15 = r8.keys
                java.lang.Object[] r10 = r8.values
                int r1 = r7.getCurrent()
                r14.<init>(r15, r10, r1)
                r12.L$0 = r6
                r12.L$1 = r7
                r12.L$2 = r8
                r12.L$3 = r9
                r12.I$0 = r5
                r12.I$1 = r4
                r12.J$0 = r2
                r12.I$2 = r0
                r12.I$3 = r13
                r1 = 1
                r12.label = r1
                java.lang.Object r1 = r6.yield(r14, r12)
                if (r1 != r11) goto L2c
                return r11
            L6c:
                kotlin.ResultKt.throwOnFailure(r19)
                java.lang.Object r6 = r12.L$0
                kotlin.sequences.SequenceScope r6 = (kotlin.sequences.SequenceScope) r6
                androidx.collection.MutableScatterMap<K, V> r8 = r12.this$0
                androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1 r7 = r12.this$1
                long[] r9 = r8.metadata
                int r0 = r9.length
                int r5 = r0 + (-2)
                if (r5 < 0) goto La7
                r4 = 0
            L7f:
                r2 = r9[r4]
                long r0 = ~r2
                r13 = 7
                long r0 = r0 << r13
                long r0 = r0 & r2
                r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r0 = r0 & r14
                int r13 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
                if (r13 == 0) goto L9a
                int r0 = r4 - r5
                int r0 = ~r0
                int r0 = r0 >>> 31
                int r0 = 8 - r0
                r13 = 0
                goto L31
            L98:
                if (r0 != r10) goto La7
            L9a:
                if (r4 == r5) goto La7
                int r4 = r4 + 1
                goto L7f
            L9f:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            La7:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
