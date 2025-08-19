package androidx.collection;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public final class IntIntPair {
    public final long packedValue;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ IntIntPair m47boximpl(long j) {
        return new IntIntPair(j);
    }

    /* renamed from: component1-impl, reason: not valid java name */
    public static final int m48component1impl(long j) {
        return (int) (j >> 32);
    }

    /* renamed from: component2-impl, reason: not valid java name */
    public static final int m49component2impl(long j) {
        return (int) (j & 4294967295L);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m51constructorimpl(long j) {
        return j;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m52equalsimpl(long j, Object obj) {
        return (obj instanceof IntIntPair) && j == ((IntIntPair) obj).m58unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m53equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* renamed from: getFirst-impl, reason: not valid java name */
    public static final int m54getFirstimpl(long j) {
        return (int) (j >> 32);
    }

    public static /* synthetic */ void getPackedValue$annotations() {
    }

    /* renamed from: getSecond-impl, reason: not valid java name */
    public static final int m55getSecondimpl(long j) {
        return (int) (j & 4294967295L);
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m56hashCodeimpl(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public boolean equals(Object obj) {
        return m52equalsimpl(this.packedValue, obj);
    }

    public int hashCode() {
        return m56hashCodeimpl(this.packedValue);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m58unboximpl() {
        return this.packedValue;
    }

    public String toString() {
        return m57toStringimpl(this.packedValue);
    }

    public /* synthetic */ IntIntPair(long j) {
        this.packedValue = j;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m57toStringimpl(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(m54getFirstimpl(j));
        sb.append(", ");
        sb.append(m55getSecondimpl(j));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m50constructorimpl(int i, int i2) {
        long j = (i2 & 4294967295L) | (i << 32);
        m51constructorimpl(j);
        return j;
    }
}
