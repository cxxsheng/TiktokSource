package androidx.collection;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class LongFloatMap {
    public int _capacity;
    public int _size;
    public long[] metadata = ScatterMapKt.EmptyGroup;
    public long[] keys = LongSetKt.getEmptyLongArray();
    public float[] values = FloatSetKt.getEmptyFloatArray();

    public static /* synthetic */ void getKeys$annotations() {
    }

    public static /* synthetic */ void getMetadata$annotations() {
    }

    public static /* synthetic */ void getValues$annotations() {
    }

    public static /* synthetic */ void get_capacity$collection$annotations() {
    }

    public static /* synthetic */ void get_size$collection$annotations() {
    }

    public final String joinToString() {
        return joinToString$default(this, null, null, null, 0, null, 31, null);
    }

    public final String joinToString(CharSequence separator) {
        Intrinsics.checkNotNullParameter(separator, "separator");
        return joinToString$default(this, separator, null, null, 0, null, 30, null);
    }

    public final String joinToString(CharSequence separator, CharSequence prefix) {
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return joinToString$default(this, separator, prefix, null, 0, null, 28, null);
    }

    public final String joinToString(CharSequence separator, CharSequence prefix, CharSequence postfix) {
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        return joinToString$default(this, separator, prefix, postfix, 0, null, 24, null);
    }

    public final String joinToString(CharSequence separator, CharSequence prefix, CharSequence postfix, int i) {
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        return joinToString$default(this, separator, prefix, postfix, i, null, 16, null);
    }

    public final int getCapacity() {
        return this._capacity;
    }

    public final int getSize() {
        return this._size;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009c A[PHI: r4
      0x009c: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x004a, B:21:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r21, java.lang.CharSequence r22, java.lang.CharSequence r23, int r24, java.lang.CharSequence r25, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.Float, ? extends java.lang.CharSequence> r26) {
        /*
            r20 = this;
            java.lang.String r1 = "separator"
            r19 = r21
            r0 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.String r0 = "prefix"
            r1 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "postfix"
            r13 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "truncated"
            r12 = r25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "transform"
            r11 = r26
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r1)
            r0 = r20
            long[] r9 = r0.keys
            float[] r8 = r0.values
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto La1
            r5 = 0
            r4 = 0
        L3c:
            r2 = r7[r5]
            long r0 = ~r2
            r14 = 7
            long r0 = r0 << r14
            long r0 = r0 & r2
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r15
            int r14 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r14 == 0) goto L9c
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            int r1 = 8 - r0
            r14 = 0
        L54:
            if (r14 >= r1) goto L98
            r15 = 255(0xff, double:1.26E-321)
            long r17 = r2 & r15
            r15 = 128(0x80, double:6.32E-322)
            int r0 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r0 >= 0) goto L92
            int r0 = r5 << 3
            int r0 = r0 + r14
            r17 = r9[r0]
            r16 = r8[r0]
            r0 = r24
            if (r4 != r0) goto L78
            r10.append(r12)
        L6e:
            java.lang.String r1 = r10.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L78:
            if (r4 == 0) goto L7f
            r0 = r19
            r10.append(r0)
        L7f:
            java.lang.Long r15 = java.lang.Long.valueOf(r17)
            java.lang.Float r0 = java.lang.Float.valueOf(r16)
            java.lang.Object r0 = r11.invoke(r15, r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r10.append(r0)
            int r4 = r4 + 1
        L92:
            r0 = 8
            long r2 = r2 >> r0
            int r14 = r14 + 1
            goto L54
        L98:
            r0 = 8
            if (r1 != r0) goto La1
        L9c:
            if (r5 == r6) goto La1
            int r5 = r5 + 1
            goto L3c
        La1:
            r10.append(r13)
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.LongFloatMap.joinToString(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, int, java.lang.CharSequence, kotlin.jvm.functions.Function2):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0093 A[PHI: r4
      0x0093: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x0041, B:21:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r20, java.lang.CharSequence r21, java.lang.CharSequence r22, int r23, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.Float, ? extends java.lang.CharSequence> r24) {
        /*
            r19 = this;
            java.lang.String r0 = "separator"
            r13 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "prefix"
            r1 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "postfix"
            r12 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "transform"
            r11 = r24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r1)
            r0 = r19
            long[] r9 = r0.keys
            float[] r8 = r0.values
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L98
            r5 = 0
            r4 = 0
        L33:
            r2 = r7[r5]
            long r0 = ~r2
            r14 = 7
            long r0 = r0 << r14
            long r0 = r0 & r2
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r15
            int r14 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r14 == 0) goto L93
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            int r1 = 8 - r0
            r14 = 0
        L4b:
            if (r14 >= r1) goto L8f
            r15 = 255(0xff, double:1.26E-321)
            long r17 = r2 & r15
            r15 = 128(0x80, double:6.32E-322)
            int r0 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r0 >= 0) goto L89
            int r0 = r5 << 3
            int r0 = r0 + r14
            r16 = r9[r0]
            r0 = r8[r0]
            r15 = r23
            if (r4 != r15) goto L71
            java.lang.String r0 = "..."
            r10.append(r0)
        L67:
            java.lang.String r1 = r10.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L71:
            if (r4 == 0) goto L76
            r10.append(r13)
        L76:
            java.lang.Long r15 = java.lang.Long.valueOf(r16)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r11.invoke(r15, r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r10.append(r0)
            int r4 = r4 + 1
        L89:
            r0 = 8
            long r2 = r2 >> r0
            int r14 = r14 + 1
            goto L4b
        L8f:
            r0 = 8
            if (r1 != r0) goto L98
        L93:
            if (r5 == r6) goto L98
            int r5 = r5 + 1
            goto L33
        L98:
            r10.append(r12)
            goto L67
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.LongFloatMap.joinToString(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, int, kotlin.jvm.functions.Function2):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0097 A[PHI: r4
      0x0097: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x0041, B:21:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r20, java.lang.CharSequence r21, java.lang.CharSequence r22, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.Float, ? extends java.lang.CharSequence> r23) {
        /*
            r19 = this;
            java.lang.String r0 = "separator"
            r13 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "prefix"
            r1 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "postfix"
            r12 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "transform"
            r11 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r1)
            r0 = r19
            long[] r9 = r0.keys
            float[] r8 = r0.values
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L9c
            r5 = 0
            r4 = 0
        L33:
            r2 = r7[r5]
            long r0 = ~r2
            r14 = 7
            long r0 = r0 << r14
            long r0 = r0 & r2
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r15
            int r14 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r14 == 0) goto L97
            int r0 = r5 - r6
            int r0 = ~r0
            int r1 = r0 >>> 31
            r0 = 8
            int r14 = 8 - r1
            r1 = 0
        L4d:
            if (r1 >= r14) goto L95
            r15 = 255(0xff, double:1.26E-321)
            long r17 = r2 & r15
            r15 = 128(0x80, double:6.32E-322)
            int r0 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r0 >= 0) goto L8d
            int r0 = r5 << 3
            int r0 = r0 + r1
            r17 = r9[r0]
            r16 = r8[r0]
            r0 = -1
            if (r4 != r0) goto L72
            java.lang.String r0 = "..."
            r10.append(r0)
        L68:
            java.lang.String r1 = r10.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L72:
            if (r4 == 0) goto L77
            r10.append(r13)
        L77:
            java.lang.Long r15 = java.lang.Long.valueOf(r17)
            java.lang.Float r0 = java.lang.Float.valueOf(r16)
            java.lang.Object r0 = r11.invoke(r15, r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r10.append(r0)
            int r4 = r4 + 1
            r0 = 8
            goto L8f
        L8d:
            r0 = 8
        L8f:
            long r2 = r2 >> r0
            int r1 = r1 + 1
            r0 = 8
            goto L4d
        L95:
            if (r14 != r0) goto L9c
        L97:
            if (r5 == r6) goto L9c
            int r5 = r5 + 1
            goto L33
        L9c:
            r10.append(r12)
            goto L68
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.LongFloatMap.joinToString(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, kotlin.jvm.functions.Function2):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0088 A[PHI: r4
      0x0088: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x0032, B:21:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r20, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.Float, ? extends java.lang.CharSequence> r21) {
        /*
            r19 = this;
            java.lang.String r0 = "separator"
            r13 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "transform"
            r12 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r10 = ""
            r11.<init>(r10)
            r0 = r19
            long[] r9 = r0.keys
            float[] r8 = r0.values
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L8d
            r5 = 0
            r4 = 0
        L24:
            r2 = r7[r5]
            long r0 = ~r2
            r14 = 7
            long r0 = r0 << r14
            long r0 = r0 & r2
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r15
            int r14 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r14 == 0) goto L88
            int r0 = r5 - r6
            int r0 = ~r0
            int r1 = r0 >>> 31
            r0 = 8
            int r14 = 8 - r1
            r1 = 0
        L3e:
            if (r1 >= r14) goto L86
            r15 = 255(0xff, double:1.26E-321)
            long r17 = r2 & r15
            r15 = 128(0x80, double:6.32E-322)
            int r0 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r0 >= 0) goto L7e
            int r0 = r5 << 3
            int r0 = r0 + r1
            r17 = r9[r0]
            r16 = r8[r0]
            r0 = -1
            if (r4 != r0) goto L63
            java.lang.String r0 = "..."
            r11.append(r0)
        L59:
            java.lang.String r1 = r11.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L63:
            if (r4 == 0) goto L68
            r11.append(r13)
        L68:
            java.lang.Long r15 = java.lang.Long.valueOf(r17)
            java.lang.Float r0 = java.lang.Float.valueOf(r16)
            java.lang.Object r0 = r12.invoke(r15, r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r11.append(r0)
            int r4 = r4 + 1
            r0 = 8
            goto L80
        L7e:
            r0 = 8
        L80:
            long r2 = r2 >> r0
            int r1 = r1 + 1
            r0 = 8
            goto L3e
        L86:
            if (r14 != r0) goto L8d
        L88:
            if (r5 == r6) goto L8d
            int r5 = r5 + 1
            goto L24
        L8d:
            r11.append(r10)
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.LongFloatMap.joinToString(java.lang.CharSequence, kotlin.jvm.functions.Function2):java.lang.String");
    }

    public final boolean any() {
        if (this._size != 0) {
            return true;
        }
        return false;
    }

    public final int count() {
        return getSize();
    }

    public final boolean isEmpty() {
        if (this._size == 0) {
            return true;
        }
        return false;
    }

    public final boolean isNotEmpty() {
        if (this._size != 0) {
            return true;
        }
        return false;
    }

    public final boolean none() {
        if (this._size == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0051 A[PHI: r16
      0x0051: PHI (r16v4 int) = (r16v3 int), (r16v5 int) binds: [B:6:0x0020, B:13:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int hashCode() {
        /*
            r17 = this;
            r0 = r17
            long[] r11 = r0.keys
            float[] r10 = r0.values
            long[] r9 = r0.metadata
            int r0 = r9.length
            int r8 = r0 + (-2)
            r16 = 0
            if (r8 < 0) goto L56
            r7 = 0
            r16 = 0
        L12:
            r5 = r9[r7]
            long r0 = ~r5
            r2 = 7
            long r0 = r0 << r2
            long r0 = r0 & r5
            r3 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r3
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 == 0) goto L51
            int r0 = r7 - r8
            int r0 = ~r0
            int r0 = r0 >>> 31
            r13 = 8
            int r12 = 8 - r0
            r4 = 0
        L2c:
            if (r4 >= r12) goto L4f
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r5
            r1 = 128(0x80, double:6.32E-322)
            int r0 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r0 >= 0) goto L4b
            int r0 = r7 << 3
            int r0 = r0 + r4
            r2 = r11[r0]
            r14 = r10[r0]
            r0 = 32
            long r0 = r2 >>> r0
            long r2 = r2 ^ r0
            int r1 = (int) r2
            int r0 = java.lang.Float.floatToIntBits(r14)
            r0 = r0 ^ r1
            int r16 = r16 + r0
        L4b:
            long r5 = r5 >> r13
            int r4 = r4 + 1
            goto L2c
        L4f:
            if (r12 != r13) goto L56
        L51:
            if (r7 == r8) goto L56
            int r7 = r7 + 1
            goto L12
        L56:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.LongFloatMap.hashCode():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068 A[PHI: r5
      0x0068: PHI (r5v2 int) = (r5v1 int), (r5v3 int) binds: [B:10:0x002d, B:19:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r19 = this;
            r12 = r19
            boolean r0 = r12.isEmpty()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "{}"
            return r0
        Lb:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "{"
            r11.<init>(r0)
            long[] r10 = r12.keys
            float[] r9 = r12.values
            long[] r8 = r12.metadata
            int r0 = r8.length
            int r7 = r0 + (-2)
            if (r7 < 0) goto L6d
            r6 = 0
            r5 = 0
        L1f:
            r3 = r8[r6]
            long r0 = ~r3
            r2 = 7
            long r0 = r0 << r2
            long r0 = r0 & r3
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r13
            int r2 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r2 == 0) goto L68
            int r0 = r6 - r7
            int r0 = ~r0
            int r0 = r0 >>> 31
            r14 = 8
            int r13 = 8 - r0
            r2 = 0
        L39:
            if (r2 >= r13) goto L66
            r17 = 255(0xff, double:1.26E-321)
            long r17 = r17 & r3
            r15 = 128(0x80, double:6.32E-322)
            int r0 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r0 >= 0) goto L62
            int r15 = r6 << 3
            int r15 = r15 + r2
            r0 = r10[r15]
            r15 = r9[r15]
            r11.append(r0)
            java.lang.String r0 = "="
            r11.append(r0)
            r11.append(r15)
            int r5 = r5 + 1
            int r0 = r12._size
            if (r5 >= r0) goto L62
            java.lang.String r0 = ", "
            r11.append(r0)
        L62:
            long r3 = r3 >> r14
            int r2 = r2 + 1
            goto L39
        L66:
            if (r13 != r14) goto L6d
        L68:
            if (r6 == r7) goto L6d
            int r6 = r6 + 1
            goto L1f
        L6d:
            r0 = 125(0x7d, float:1.75E-43)
            r11.append(r0)
            java.lang.String r1 = r11.toString()
            java.lang.String r0 = "s.append('}').toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.LongFloatMap.toString():java.lang.String");
    }

    public final boolean contains(long j) {
        if (findKeyIndex(j) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsKey(long j) {
        if (findKeyIndex(j) >= 0) {
            return true;
        }
        return false;
    }

    public final float get(long j) {
        int iFindKeyIndex = findKeyIndex(j);
        if (iFindKeyIndex >= 0) {
            return this.values[iFindKeyIndex];
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot find value for key ");
        sb.append(j);
        throw new NoSuchElementException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean all(kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.Float, java.lang.Boolean> r20) {
        /*
            r19 = this;
            java.lang.String r0 = "predicate"
            r10 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = r19
            long[] r9 = r0.keys
            float[] r8 = r0.values
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            r18 = 1
            if (r6 < 0) goto L65
            r17 = 0
            r5 = 0
        L19:
            r2 = r7[r5]
            long r0 = ~r2
            r4 = 7
            long r0 = r0 << r4
            long r0 = r0 & r2
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r11
            int r4 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r4 == 0) goto L60
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r12 = 8
            int r11 = 8 - r0
            r4 = 0
        L33:
            if (r4 >= r11) goto L5e
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r2
            r13 = 128(0x80, double:6.32E-322)
            int r0 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r0 >= 0) goto L5a
            int r0 = r5 << 3
            int r0 = r0 + r4
            r13 = r9[r0]
            r0 = r8[r0]
            java.lang.Long r1 = java.lang.Long.valueOf(r13)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r10.invoke(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L5a
            return r17
        L5a:
            long r2 = r2 >> r12
            int r4 = r4 + 1
            goto L33
        L5e:
            if (r11 != r12) goto L65
        L60:
            if (r5 == r6) goto L65
            int r5 = r5 + 1
            goto L19
        L65:
            return r18
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.LongFloatMap.all(kotlin.jvm.functions.Function2):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean any(kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.Float, java.lang.Boolean> r19) {
        /*
            r18 = this;
            java.lang.String r0 = "predicate"
            r10 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = r18
            long[] r9 = r0.keys
            float[] r8 = r0.values
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            r17 = 0
            if (r6 < 0) goto L64
            r5 = 0
        L17:
            r2 = r7[r5]
            long r0 = ~r2
            r4 = 7
            long r0 = r0 << r4
            long r0 = r0 & r2
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r11
            int r4 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r4 == 0) goto L5f
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r12 = 8
            int r11 = 8 - r0
            r4 = 0
        L31:
            if (r4 >= r11) goto L5d
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r2
            r13 = 128(0x80, double:6.32E-322)
            int r0 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            r15 = 1
            if (r0 >= 0) goto L59
            int r0 = r5 << 3
            int r0 = r0 + r4
            r13 = r9[r0]
            r0 = r8[r0]
            java.lang.Long r1 = java.lang.Long.valueOf(r13)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r10.invoke(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L59
            return r15
        L59:
            long r2 = r2 >> r12
            int r4 = r4 + 1
            goto L31
        L5d:
            if (r11 != r12) goto L64
        L5f:
            if (r5 == r6) goto L64
            int r5 = r5 + 1
            goto L17
        L64:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.LongFloatMap.any(kotlin.jvm.functions.Function2):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean containsValue(float r17) {
        /*
            r16 = this;
            r0 = r16
            float[] r9 = r0.values
            long[] r8 = r0.metadata
            int r0 = r8.length
            int r7 = r0 + (-2)
            r15 = 0
            if (r7 < 0) goto L48
            r6 = 0
        Ld:
            r2 = r8[r6]
            long r0 = ~r2
            r4 = 7
            long r0 = r0 << r4
            long r0 = r0 & r2
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r10
            int r4 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r4 == 0) goto L43
            int r0 = r6 - r7
            int r0 = ~r0
            int r0 = r0 >>> 31
            r10 = 8
            int r5 = 8 - r0
            r4 = 0
        L27:
            if (r4 >= r5) goto L41
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r2
            r11 = 128(0x80, double:6.32E-322)
            int r0 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            r1 = 1
            if (r0 >= 0) goto L3d
            int r0 = r6 << 3
            int r0 = r0 + r4
            r0 = r9[r0]
            int r0 = (r17 > r0 ? 1 : (r17 == r0 ? 0 : -1))
            if (r0 != 0) goto L3d
            return r1
        L3d:
            long r2 = r2 >> r10
            int r4 = r4 + 1
            goto L27
        L41:
            if (r5 != r10) goto L48
        L43:
            if (r6 == r7) goto L48
            int r6 = r6 + 1
            goto Ld
        L48:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.LongFloatMap.containsValue(float):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0061 A[PHI: r17
      0x0061: PHI (r17v4 int) = (r17v3 int), (r17v5 int) binds: [B:6:0x0027, B:15:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int count(kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.Float, java.lang.Boolean> r19) {
        /*
            r18 = this;
            java.lang.String r0 = "predicate"
            r10 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = r18
            long[] r9 = r0.keys
            float[] r8 = r0.values
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            r17 = 0
            if (r6 < 0) goto L66
            r5 = 0
            r17 = 0
        L19:
            r2 = r7[r5]
            long r0 = ~r2
            r4 = 7
            long r0 = r0 << r4
            long r0 = r0 & r2
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r11
            int r4 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r4 == 0) goto L61
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r12 = 8
            int r11 = 8 - r0
            r4 = 0
        L33:
            if (r4 >= r11) goto L5f
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r2
            r13 = 128(0x80, double:6.32E-322)
            int r0 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r0 >= 0) goto L5b
            int r0 = r5 << 3
            int r0 = r0 + r4
            r13 = r9[r0]
            r0 = r8[r0]
            java.lang.Long r1 = java.lang.Long.valueOf(r13)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r10.invoke(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5b
            int r17 = r17 + 1
        L5b:
            long r2 = r2 >> r12
            int r4 = r4 + 1
            goto L33
        L5f:
            if (r11 != r12) goto L66
        L61:
            if (r5 == r6) goto L66
            int r5 = r5 + 1
            goto L19
        L66:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.LongFloatMap.count(kotlin.jvm.functions.Function2):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r19) {
        /*
            r18 = this;
            r11 = r19
            r17 = 1
            r2 = r18
            if (r11 != r2) goto L9
            return r17
        L9:
            boolean r0 = r11 instanceof androidx.collection.LongFloatMap
            r16 = 0
            if (r0 != 0) goto L10
            return r16
        L10:
            androidx.collection.LongFloatMap r11 = (androidx.collection.LongFloatMap) r11
            int r1 = r11.getSize()
            int r0 = r2.getSize()
            if (r1 == r0) goto L1d
            return r16
        L1d:
            long[] r10 = r2.keys
            float[] r9 = r2.values
            long[] r8 = r2.metadata
            int r0 = r8.length
            int r7 = r0 + (-2)
            if (r7 < 0) goto L6b
            r6 = 0
        L29:
            r4 = r8[r6]
            long r0 = ~r4
            r2 = 7
            long r0 = r0 << r2
            long r0 = r0 & r4
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r12
            int r2 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r2 == 0) goto L65
            int r0 = r6 - r7
            int r0 = ~r0
            int r0 = r0 >>> 31
            r3 = 8
            int r13 = 8 - r0
            r12 = 0
        L43:
            if (r12 >= r13) goto L63
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r4
            r1 = 128(0x80, double:6.32E-322)
            int r0 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r0 >= 0) goto L5f
            int r0 = r6 << 3
            int r0 = r0 + r12
            r2 = r10[r0]
            r1 = r9[r0]
            float r0 = r11.get(r2)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L6a
            r3 = 8
        L5f:
            long r4 = r4 >> r3
            int r12 = r12 + 1
            goto L43
        L63:
            if (r13 != r3) goto L6b
        L65:
            if (r6 == r7) goto L6b
            int r6 = r6 + 1
            goto L29
        L6a:
            return r16
        L6b:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.LongFloatMap.equals(java.lang.Object):boolean");
    }

    public final int findKeyIndex(long j) {
        int i = ((int) (j ^ (j >>> 32))) * (-862048943);
        int i2 = i ^ (i << 16);
        int i3 = i2 & NitaOptAB.OPEN_ALL;
        int i4 = this._capacity;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j2 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j3 = (i3 * 72340172838076673L) ^ j2;
            for (long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i5) & i4;
                if (this.keys[iNumberOfTrailingZeros] == j) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
    }

    public final void forEach(Function2<? super Long, ? super Float, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        long[] jArr = this.keys;
        float[] fArr = this.values;
        long[] jArr2 = this.metadata;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr2[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            block.invoke(Long.valueOf(jArr[i4]), Float.valueOf(fArr[i4]));
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return;
                    }
                }
                if (i != length) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void forEachIndexed(Function1<? super Integer, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        long[] jArr = this.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            block.invoke(Integer.valueOf((i << 3) + i3));
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return;
                    }
                }
                if (i != length) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void forEachKey(Function1<? super Long, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        long[] jArr = this.keys;
        long[] jArr2 = this.metadata;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr2[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            block.invoke(Long.valueOf(jArr[(i << 3) + i3]));
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return;
                    }
                }
                if (i != length) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void forEachValue(Function1<? super Float, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        float[] fArr = this.values;
        long[] jArr = this.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            block.invoke(Float.valueOf(fArr[(i << 3) + i3]));
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return;
                    }
                }
                if (i != length) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0083 A[PHI: r4
      0x0083: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x002b, B:21:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.Float, ? extends java.lang.CharSequence> r20) {
        /*
            r19 = this;
            java.lang.String r0 = "transform"
            r12 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r10 = ""
            r11.<init>(r10)
            r0 = r19
            long[] r9 = r0.keys
            float[] r8 = r0.values
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L88
            r5 = 0
            r4 = 0
        L1d:
            r2 = r7[r5]
            long r0 = ~r2
            r13 = 7
            long r0 = r0 << r13
            long r0 = r0 & r2
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r14
            int r13 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r13 == 0) goto L83
            int r0 = r5 - r6
            int r0 = ~r0
            int r1 = r0 >>> 31
            r0 = 8
            int r14 = 8 - r1
            r13 = 0
        L37:
            if (r13 >= r14) goto L81
            r0 = 255(0xff, double:1.26E-321)
            long r17 = r2 & r0
            r15 = 128(0x80, double:6.32E-322)
            int r0 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r0 >= 0) goto L79
            int r0 = r5 << 3
            int r0 = r0 + r13
            r16 = r9[r0]
            r15 = r8[r0]
            r0 = -1
            if (r4 != r0) goto L5c
            java.lang.String r0 = "..."
            r11.append(r0)
        L52:
            java.lang.String r1 = r11.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L5c:
            if (r4 == 0) goto L63
            java.lang.String r0 = ", "
            r11.append(r0)
        L63:
            java.lang.Long r1 = java.lang.Long.valueOf(r16)
            java.lang.Float r0 = java.lang.Float.valueOf(r15)
            java.lang.Object r0 = r12.invoke(r1, r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r11.append(r0)
            int r4 = r4 + 1
            r0 = 8
            goto L7b
        L79:
            r0 = 8
        L7b:
            long r2 = r2 >> r0
            int r13 = r13 + 1
            r0 = 8
            goto L37
        L81:
            if (r14 != r0) goto L88
        L83:
            if (r5 == r6) goto L88
            int r5 = r5 + 1
            goto L1d
        L88:
            r11.append(r10)
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.LongFloatMap.joinToString(kotlin.jvm.functions.Function2):java.lang.String");
    }

    public final float getOrDefault(long j, float f) {
        int iFindKeyIndex = findKeyIndex(j);
        if (iFindKeyIndex >= 0) {
            return this.values[iFindKeyIndex];
        }
        return f;
    }

    public final float getOrElse(long j, Function0<Float> defaultValue) {
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        int iFindKeyIndex = findKeyIndex(j);
        if (iFindKeyIndex < 0) {
            return defaultValue.invoke().floatValue();
        }
        return this.values[iFindKeyIndex];
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0090 A[PHI: r4
      0x0090: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x003a, B:21:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r20, java.lang.CharSequence r21, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super java.lang.Float, ? extends java.lang.CharSequence> r22) {
        /*
            r19 = this;
            java.lang.String r0 = "separator"
            r12 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "prefix"
            r1 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "transform"
            r11 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r1)
            r0 = r19
            long[] r9 = r0.keys
            float[] r8 = r0.values
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L95
            r5 = 0
            r4 = 0
        L2c:
            r2 = r7[r5]
            long r0 = ~r2
            r13 = 7
            long r0 = r0 << r13
            long r0 = r0 & r2
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r14
            int r13 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r13 == 0) goto L90
            int r0 = r5 - r6
            int r0 = ~r0
            int r1 = r0 >>> 31
            r0 = 8
            int r14 = 8 - r1
            r13 = 0
        L46:
            if (r13 >= r14) goto L8e
            r0 = 255(0xff, double:1.26E-321)
            long r17 = r2 & r0
            r15 = 128(0x80, double:6.32E-322)
            int r0 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r0 >= 0) goto L86
            int r0 = r5 << 3
            int r0 = r0 + r13
            r16 = r9[r0]
            r15 = r8[r0]
            r0 = -1
            if (r4 != r0) goto L6b
            java.lang.String r0 = "..."
            r10.append(r0)
        L61:
            java.lang.String r1 = r10.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L6b:
            if (r4 == 0) goto L70
            r10.append(r12)
        L70:
            java.lang.Long r1 = java.lang.Long.valueOf(r16)
            java.lang.Float r0 = java.lang.Float.valueOf(r15)
            java.lang.Object r0 = r11.invoke(r1, r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r10.append(r0)
            int r4 = r4 + 1
            r0 = 8
            goto L88
        L86:
            r0 = 8
        L88:
            long r2 = r2 >> r0
            int r13 = r13 + 1
            r0 = 8
            goto L46
        L8e:
            if (r14 != r0) goto L95
        L90:
            if (r5 == r6) goto L95
            int r5 = r5 + 1
            goto L2c
        L95:
            java.lang.String r0 = ""
            r10.append(r0)
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.LongFloatMap.joinToString(java.lang.CharSequence, java.lang.CharSequence, kotlin.jvm.functions.Function2):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0097 A[PHI: r6
      0x0097: PHI (r6v2 int) = (r6v1 int), (r6v3 int) binds: [B:6:0x0045, B:21:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r21, java.lang.CharSequence r22, java.lang.CharSequence r23, int r24, java.lang.CharSequence r25) {
        /*
            r20 = this;
            java.lang.String r1 = "separator"
            r19 = r21
            r0 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.String r0 = "prefix"
            r2 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r1 = "postfix"
            r18 = r23
            r0 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.String r0 = "truncated"
            r13 = r25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r2)
            r0 = r20
            long[] r11 = r0.keys
            float[] r10 = r0.values
            long[] r9 = r0.metadata
            int r0 = r9.length
            int r8 = r0 + (-2)
            if (r8 < 0) goto L9c
            r7 = 0
            r6 = 0
        L37:
            r4 = r9[r7]
            long r0 = ~r4
            r2 = 7
            long r0 = r0 << r2
            long r0 = r0 & r4
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r14
            int r2 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r2 == 0) goto L97
            int r0 = r7 - r8
            int r0 = ~r0
            int r1 = r0 >>> 31
            r0 = 8
            int r15 = 8 - r1
            r14 = 0
        L51:
            if (r14 >= r15) goto L95
            r0 = 255(0xff, double:1.26E-321)
            long r16 = r4 & r0
            r1 = 128(0x80, double:6.32E-322)
            int r0 = (r16 > r1 ? 1 : (r16 == r1 ? 0 : -1))
            if (r0 >= 0) goto L8d
            int r0 = r7 << 3
            int r0 = r0 + r14
            r2 = r11[r0]
            r1 = r10[r0]
            r0 = r24
            r0 = r0
            if (r6 != r0) goto L76
            r12.append(r13)
        L6c:
            java.lang.String r1 = r12.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L76:
            if (r6 == 0) goto L7d
            r0 = r19
            r12.append(r0)
        L7d:
            r12.append(r2)
            r0 = 61
            r12.append(r0)
            r12.append(r1)
            int r6 = r6 + 1
            r0 = 8
            goto L8f
        L8d:
            r0 = 8
        L8f:
            long r4 = r4 >> r0
            int r14 = r14 + 1
            r0 = 8
            goto L51
        L95:
            if (r15 != r0) goto L9c
        L97:
            if (r7 == r8) goto L9c
            int r7 = r7 + 1
            goto L37
        L9c:
            r0 = r18
            r12.append(r0)
            goto L6c
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.LongFloatMap.joinToString(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, int, java.lang.CharSequence):java.lang.String");
    }

    public static /* synthetic */ String joinToString$default(LongFloatMap longFloatMap, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, int i2, Object obj) {
        CharSequence charSequence5 = charSequence4;
        int i3 = i;
        CharSequence charSequence6 = charSequence2;
        CharSequence charSequence7 = charSequence;
        if (obj == null) {
            if ((i2 & 1) != 0) {
                charSequence7 = ", ";
            }
            CharSequence charSequence8 = "";
            if ((i2 & 2) != 0) {
                charSequence6 = "";
            }
            if ((i2 & 4) == 0) {
                charSequence8 = charSequence3;
            }
            if ((i2 & 8) != 0) {
                i3 = -1;
            }
            if ((i2 & 16) != 0) {
                charSequence5 = "...";
            }
            return longFloatMap.joinToString(charSequence7, charSequence6, charSequence8, i3, charSequence5);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
    }
}
