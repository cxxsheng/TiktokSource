package androidx.collection;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class FloatSet {
    public int _capacity;
    public int _size;
    public long[] metadata = ScatterMapKt.EmptyGroup;
    public float[] elements = FloatSetKt.getEmptyFloatArray();

    public static /* synthetic */ void getElements$annotations() {
    }

    public static /* synthetic */ void getMetadata$annotations() {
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

    public final int count() {
        return this._size;
    }

    public final int getCapacity() {
        return this._capacity;
    }

    public final int getSize() {
        return this._size;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007f A[PHI: r4
      0x007f: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x003f, B:21:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r19, java.lang.CharSequence r20, java.lang.CharSequence r21, int r22, java.lang.CharSequence r23) {
        /*
            r18 = this;
            java.lang.String r0 = "separator"
            r12 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "prefix"
            r1 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "postfix"
            r11 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "truncated"
            r10 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r1)
            r0 = r18
            float[] r8 = r0.elements
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L84
            r5 = 0
            r4 = 0
        L31:
            r2 = r7[r5]
            long r0 = ~r2
            r13 = 7
            long r0 = r0 << r13
            long r0 = r0 & r2
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r14
            int r13 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r13 == 0) goto L7f
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            int r1 = 8 - r0
            r13 = 0
        L49:
            if (r13 >= r1) goto L7b
            r14 = 255(0xff, double:1.26E-321)
            long r16 = r2 & r14
            r14 = 128(0x80, double:6.32E-322)
            int r0 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r0 >= 0) goto L75
            int r0 = r5 << 3
            int r0 = r0 + r13
            r0 = r8[r0]
            r14 = r22
            if (r4 != r14) goto L6b
            r9.append(r10)
        L61:
            java.lang.String r1 = r9.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L6b:
            if (r4 == 0) goto L70
            r9.append(r12)
        L70:
            r9.append(r0)
            int r4 = r4 + 1
        L75:
            r0 = 8
            long r2 = r2 >> r0
            int r13 = r13 + 1
            goto L49
        L7b:
            r0 = 8
            if (r1 != r0) goto L84
        L7f:
            if (r5 == r6) goto L84
            int r5 = r5 + 1
            goto L31
        L84:
            r9.append(r11)
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatSet.joinToString(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, int, java.lang.CharSequence):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0090 A[PHI: r4
      0x0090: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x0046, B:21:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r20, java.lang.CharSequence r21, java.lang.CharSequence r22, int r23, java.lang.CharSequence r24, kotlin.jvm.functions.Function1<? super java.lang.Float, ? extends java.lang.CharSequence> r25) {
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
            java.lang.String r0 = "truncated"
            r11 = r24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "transform"
            r10 = r25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r1)
            r0 = r19
            float[] r8 = r0.elements
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L95
            r5 = 0
            r4 = 0
        L38:
            r2 = r7[r5]
            long r0 = ~r2
            r14 = 7
            long r0 = r0 << r14
            long r0 = r0 & r2
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r15
            int r14 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r14 == 0) goto L90
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            int r1 = 8 - r0
            r14 = 0
        L50:
            if (r14 >= r1) goto L8c
            r15 = 255(0xff, double:1.26E-321)
            long r17 = r2 & r15
            r15 = 128(0x80, double:6.32E-322)
            int r0 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r0 >= 0) goto L86
            int r0 = r5 << 3
            int r0 = r0 + r14
            r0 = r8[r0]
            r15 = r23
            if (r4 != r15) goto L72
            r9.append(r11)
        L68:
            java.lang.String r1 = r9.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L72:
            if (r4 == 0) goto L77
            r9.append(r13)
        L77:
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r10.invoke(r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r9.append(r0)
            int r4 = r4 + 1
        L86:
            r0 = 8
            long r2 = r2 >> r0
            int r14 = r14 + 1
            goto L50
        L8c:
            r0 = 8
            if (r1 != r0) goto L95
        L90:
            if (r5 == r6) goto L95
            int r5 = r5 + 1
            goto L38
        L95:
            r9.append(r12)
            goto L68
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatSet.joinToString(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, int, java.lang.CharSequence, kotlin.jvm.functions.Function1):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008b A[PHI: r4
      0x008b: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x003f, B:20:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r20, java.lang.CharSequence r21, java.lang.CharSequence r22, int r23, kotlin.jvm.functions.Function1<? super java.lang.Float, ? extends java.lang.CharSequence> r24) {
        /*
            r19 = this;
            java.lang.String r0 = "separator"
            r12 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "prefix"
            r1 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "postfix"
            r11 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "transform"
            r10 = r24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r1)
            r0 = r19
            float[] r8 = r0.elements
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L90
            r5 = 0
            r4 = 0
        L31:
            r2 = r7[r5]
            long r0 = ~r2
            r13 = 7
            long r0 = r0 << r13
            long r0 = r0 & r2
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r14
            int r13 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r13 == 0) goto L8b
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r14 = 8
            int r13 = 8 - r0
            r1 = 0
        L4b:
            if (r1 >= r13) goto L89
            r15 = 255(0xff, double:1.26E-321)
            long r17 = r2 & r15
            r15 = 128(0x80, double:6.32E-322)
            int r0 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r0 >= 0) goto L85
            int r0 = r5 << 3
            int r0 = r0 + r1
            r0 = r8[r0]
            r14 = r23
            if (r4 != r14) goto L6f
            java.lang.String r0 = "..."
            r9.append(r0)
        L65:
            java.lang.String r1 = r9.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L6f:
            if (r4 == 0) goto L74
            r9.append(r12)
        L74:
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r10.invoke(r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r9.append(r0)
            int r4 = r4 + 1
            r14 = 8
        L85:
            long r2 = r2 >> r14
            int r1 = r1 + 1
            goto L4b
        L89:
            if (r13 != r14) goto L90
        L8b:
            if (r5 == r6) goto L90
            int r5 = r5 + 1
            goto L31
        L90:
            r9.append(r11)
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatSet.joinToString(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, int, kotlin.jvm.functions.Function1):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0074 A[PHI: r4
      0x0074: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x0029, B:20:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(kotlin.jvm.functions.Function1<? super java.lang.Float, ? extends java.lang.CharSequence> r19) {
        /*
            r18 = this;
            java.lang.String r0 = "transform"
            r11 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r9 = ""
            r10.<init>(r9)
            r0 = r18
            float[] r8 = r0.elements
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L79
            r5 = 0
            r4 = 0
        L1b:
            r2 = r7[r5]
            long r0 = ~r2
            r12 = 7
            long r0 = r0 << r12
            long r0 = r0 & r2
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r13
            int r12 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r12 == 0) goto L74
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r13 = 8
            int r12 = 8 - r0
            r1 = 0
        L35:
            if (r1 >= r12) goto L72
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r16 & r2
            r14 = 128(0x80, double:6.32E-322)
            int r0 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r0 >= 0) goto L6e
            int r0 = r5 << 3
            int r0 = r0 + r1
            r14 = r8[r0]
            r0 = -1
            if (r4 != r0) goto L58
            java.lang.String r0 = "..."
            r10.append(r0)
        L4e:
            java.lang.String r1 = r10.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L58:
            if (r4 == 0) goto L5f
            java.lang.String r0 = ", "
            r10.append(r0)
        L5f:
            java.lang.Float r0 = java.lang.Float.valueOf(r14)
            java.lang.Object r0 = r11.invoke(r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r10.append(r0)
            int r4 = r4 + 1
        L6e:
            long r2 = r2 >> r13
            int r1 = r1 + 1
            goto L35
        L72:
            if (r12 != r13) goto L79
        L74:
            if (r5 == r6) goto L79
            int r5 = r5 + 1
            goto L1b
        L79:
            r10.append(r9)
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatSet.joinToString(kotlin.jvm.functions.Function1):java.lang.String");
    }

    public final boolean any() {
        if (this._size != 0) {
            return true;
        }
        return false;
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

    public String toString() {
        return joinToString$default(this, null, "[", "]", 0, null, 25, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float first() {
        /*
            r14 = this;
            float[] r11 = r14.elements
            long[] r12 = r14.metadata
            int r0 = r12.length
            int r10 = r0 + (-2)
            if (r10 < 0) goto L40
            r9 = 0
        La:
            r6 = r12[r9]
            long r0 = ~r6
            r2 = 7
            long r0 = r0 << r2
            long r0 = r0 & r6
            r3 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r3
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 == 0) goto L3b
            int r0 = r9 - r10
            int r0 = ~r0
            int r0 = r0 >>> 31
            r13 = 8
            int r8 = 8 - r0
            r5 = 0
        L24:
            if (r5 >= r8) goto L39
            r3 = 255(0xff, double:1.26E-321)
            long r3 = r3 & r6
            r1 = 128(0x80, double:6.32E-322)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L35
            int r0 = r9 << 3
            int r0 = r0 + r5
            r0 = r11[r0]
            return r0
        L35:
            long r6 = r6 >> r13
            int r5 = r5 + 1
            goto L24
        L39:
            if (r8 != r13) goto L40
        L3b:
            if (r9 == r10) goto L40
            int r9 = r9 + 1
            goto La
        L40:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "The FloatSet is empty"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatSet.first():float");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041 A[PHI: r14
      0x0041: PHI (r14v4 int) = (r14v3 int), (r14v5 int) binds: [B:6:0x001a, B:13:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int hashCode() {
        /*
            r15 = this;
            float[] r9 = r15.elements
            long[] r8 = r15.metadata
            int r0 = r8.length
            int r7 = r0 + (-2)
            r14 = 0
            if (r7 < 0) goto L46
            r6 = 0
            r14 = 0
        Lc:
            r1 = r8[r6]
            long r3 = ~r1
            r0 = 7
            long r3 = r3 << r0
            long r3 = r3 & r1
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r3 = r3 & r10
            int r0 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r0 == 0) goto L41
            int r0 = r6 - r7
            int r0 = ~r0
            int r0 = r0 >>> 31
            r11 = 8
            int r10 = 8 - r0
            r5 = 0
        L26:
            if (r5 >= r10) goto L3f
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r1
            r3 = 128(0x80, double:6.32E-322)
            int r0 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r0 >= 0) goto L3b
            int r0 = r6 << 3
            int r0 = r0 + r5
            r0 = r9[r0]
            int r0 = java.lang.Float.floatToIntBits(r0)
            int r14 = r14 + r0
        L3b:
            long r1 = r1 >> r11
            int r5 = r5 + 1
            goto L26
        L3f:
            if (r10 != r11) goto L46
        L41:
            if (r6 == r7) goto L46
            int r6 = r6 + 1
            goto Lc
        L46:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatSet.hashCode():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean all(kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Boolean> r18) {
        /*
            r17 = this;
            java.lang.String r0 = "predicate"
            r9 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = r17
            float[] r8 = r0.elements
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            r16 = 1
            if (r6 < 0) goto L5c
            r15 = 0
            r5 = 0
        L16:
            r1 = r7[r5]
            long r3 = ~r1
            r0 = 7
            long r3 = r3 << r0
            long r3 = r3 & r1
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r3 = r3 & r10
            int r0 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r0 == 0) goto L57
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r10 = 8
            int r4 = 8 - r0
            r3 = 0
        L30:
            if (r3 >= r4) goto L55
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r1
            r11 = 128(0x80, double:6.32E-322)
            int r0 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r0 >= 0) goto L51
            int r0 = r5 << 3
            int r0 = r0 + r3
            r0 = r8[r0]
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r9.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L51
            return r15
        L51:
            long r1 = r1 >> r10
            int r3 = r3 + 1
            goto L30
        L55:
            if (r4 != r10) goto L5c
        L57:
            if (r5 == r6) goto L5c
            int r5 = r5 + 1
            goto L16
        L5c:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatSet.all(kotlin.jvm.functions.Function1):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean any(kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Boolean> r18) {
        /*
            r17 = this;
            java.lang.String r0 = "predicate"
            r9 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = r17
            float[] r8 = r0.elements
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            r16 = 0
            if (r6 < 0) goto L5c
            r5 = 0
        L15:
            r1 = r7[r5]
            long r3 = ~r1
            r0 = 7
            long r3 = r3 << r0
            long r3 = r3 & r1
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r3 = r3 & r10
            int r0 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r0 == 0) goto L57
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r11 = 8
            int r10 = 8 - r0
            r4 = 0
        L2f:
            if (r4 >= r10) goto L55
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r1
            r12 = 128(0x80, double:6.32E-322)
            int r0 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            r3 = 1
            if (r0 >= 0) goto L51
            int r0 = r5 << 3
            int r0 = r0 + r4
            r0 = r8[r0]
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r9.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L51
            return r3
        L51:
            long r1 = r1 >> r11
            int r4 = r4 + 1
            goto L2f
        L55:
            if (r10 != r11) goto L5c
        L57:
            if (r5 == r6) goto L5c
            int r5 = r5 + 1
            goto L15
        L5c:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatSet.any(kotlin.jvm.functions.Function1):boolean");
    }

    public final boolean contains(float f) {
        int iFloatToIntBits = Float.floatToIntBits(f) * (-862048943);
        int i = iFloatToIntBits ^ (iFloatToIntBits << 16);
        int i2 = i & NitaOptAB.OPEN_ALL;
        int i3 = this._capacity;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j2 = (i2 * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i4) & i3;
                if (this.elements[iNumberOfTrailingZeros] == f) {
                    if (iNumberOfTrailingZeros < 0) {
                        return false;
                    }
                    return true;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                return false;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0057 A[PHI: r15
      0x0057: PHI (r15v4 int) = (r15v3 int), (r15v5 int) binds: [B:6:0x0023, B:15:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int count(kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Boolean> r17) {
        /*
            r16 = this;
            java.lang.String r0 = "predicate"
            r9 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = r16
            float[] r8 = r0.elements
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            r15 = 0
            if (r6 < 0) goto L5c
            r5 = 0
            r15 = 0
        L15:
            r1 = r7[r5]
            long r3 = ~r1
            r0 = 7
            long r3 = r3 << r0
            long r3 = r3 & r1
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r3 = r3 & r10
            int r0 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r0 == 0) goto L57
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r10 = 8
            int r4 = 8 - r0
            r3 = 0
        L2f:
            if (r3 >= r4) goto L55
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r1
            r11 = 128(0x80, double:6.32E-322)
            int r0 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r0 >= 0) goto L51
            int r0 = r5 << 3
            int r0 = r0 + r3
            r0 = r8[r0]
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r9.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L51
            int r15 = r15 + 1
        L51:
            long r1 = r1 >> r10
            int r3 = r3 + 1
            goto L2f
        L55:
            if (r4 != r10) goto L5c
        L57:
            if (r5 == r6) goto L5c
            int r5 = r5 + 1
            goto L15
        L5c:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatSet.count(kotlin.jvm.functions.Function1):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r18) {
        /*
            r17 = this;
            r10 = r18
            r16 = 1
            r2 = r17
            if (r10 != r2) goto L9
            return r16
        L9:
            boolean r0 = r10 instanceof androidx.collection.FloatSet
            r15 = 0
            if (r0 != 0) goto Lf
            return r15
        Lf:
            androidx.collection.FloatSet r10 = (androidx.collection.FloatSet) r10
            int r1 = r10._size
            int r0 = r2._size
            if (r1 == r0) goto L18
            return r15
        L18:
            float[] r9 = r2.elements
            long[] r8 = r2.metadata
            int r0 = r8.length
            int r7 = r0 + (-2)
            if (r7 < 0) goto L5e
            r6 = 0
        L22:
            r3 = r8[r6]
            long r0 = ~r3
            r2 = 7
            long r0 = r0 << r2
            long r0 = r0 & r3
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r11
            int r2 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r2 == 0) goto L59
            int r0 = r6 - r7
            int r0 = ~r0
            int r0 = r0 >>> 31
            r12 = 8
            int r11 = 8 - r0
            r5 = 0
        L3c:
            if (r5 >= r11) goto L57
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r3
            r1 = 128(0x80, double:6.32E-322)
            int r0 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r0 >= 0) goto L53
            int r0 = r6 << 3
            int r0 = r0 + r5
            r0 = r9[r0]
            boolean r0 = r10.contains(r0)
            if (r0 != 0) goto L53
            return r15
        L53:
            long r3 = r3 >> r12
            int r5 = r5 + 1
            goto L3c
        L57:
            if (r11 != r12) goto L5e
        L59:
            if (r6 == r7) goto L5e
            int r6 = r6 + 1
            goto L22
        L5e:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatSet.equals(java.lang.Object):boolean");
    }

    public final int findElementIndex$collection(float f) {
        int iFloatToIntBits = Float.floatToIntBits(f) * (-862048943);
        int i = iFloatToIntBits ^ (iFloatToIntBits << 16);
        int i2 = i & NitaOptAB.OPEN_ALL;
        int i3 = this._capacity;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j2 = (i2 * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i4) & i3;
                if (this.elements[iNumberOfTrailingZeros] == f) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    public final void forEach(Function1<? super Float, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        float[] fArr = this.elements;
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

    public final void forEachIndex(Function1<? super Integer, Unit> block) {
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

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float first(kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Boolean> r17) {
        /*
            r16 = this;
            java.lang.String r0 = "predicate"
            r9 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = r16
            float[] r8 = r0.elements
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L59
            r5 = 0
        L13:
            r2 = r7[r5]
            long r0 = ~r2
            r4 = 7
            long r0 = r0 << r4
            long r0 = r0 & r2
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r10
            int r4 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r4 == 0) goto L54
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r11 = 8
            int r10 = 8 - r0
            r4 = 0
        L2d:
            if (r4 >= r10) goto L52
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r2
            r12 = 128(0x80, double:6.32E-322)
            int r0 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r0 >= 0) goto L4e
            int r0 = r5 << 3
            int r0 = r0 + r4
            r1 = r8[r0]
            java.lang.Float r0 = java.lang.Float.valueOf(r1)
            java.lang.Object r0 = r9.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4e
            return r1
        L4e:
            long r2 = r2 >> r11
            int r4 = r4 + 1
            goto L2d
        L52:
            if (r10 != r11) goto L59
        L54:
            if (r5 == r6) goto L59
            int r5 = r5 + 1
            goto L13
        L59:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = "Could not find a match"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatSet.first(kotlin.jvm.functions.Function1):float");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0079 A[PHI: r4
      0x0079: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x0030, B:20:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r20, kotlin.jvm.functions.Function1<? super java.lang.Float, ? extends java.lang.CharSequence> r21) {
        /*
            r19 = this;
            java.lang.String r0 = "separator"
            r12 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "transform"
            r11 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r9 = ""
            r10.<init>(r9)
            r0 = r19
            float[] r8 = r0.elements
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L7e
            r5 = 0
            r4 = 0
        L22:
            r2 = r7[r5]
            long r0 = ~r2
            r13 = 7
            long r0 = r0 << r13
            long r0 = r0 & r2
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r14
            int r13 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r13 == 0) goto L79
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r14 = 8
            int r13 = 8 - r0
            r1 = 0
        L3c:
            if (r1 >= r13) goto L77
            r15 = 255(0xff, double:1.26E-321)
            long r17 = r2 & r15
            r15 = 128(0x80, double:6.32E-322)
            int r0 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r0 >= 0) goto L73
            int r0 = r5 << 3
            int r0 = r0 + r1
            r15 = r8[r0]
            r0 = -1
            if (r4 != r0) goto L5f
            java.lang.String r0 = "..."
            r10.append(r0)
        L55:
            java.lang.String r1 = r10.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L5f:
            if (r4 == 0) goto L64
            r10.append(r12)
        L64:
            java.lang.Float r0 = java.lang.Float.valueOf(r15)
            java.lang.Object r0 = r11.invoke(r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r10.append(r0)
            int r4 = r4 + 1
        L73:
            long r2 = r2 >> r14
            int r1 = r1 + 1
            goto L3c
        L77:
            if (r13 != r14) goto L7e
        L79:
            if (r5 == r6) goto L7e
            int r5 = r5 + 1
            goto L22
        L7e:
            r10.append(r9)
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatSet.joinToString(java.lang.CharSequence, kotlin.jvm.functions.Function1):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0081 A[PHI: r4
      0x0081: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x0038, B:20:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r19, java.lang.CharSequence r20, kotlin.jvm.functions.Function1<? super java.lang.Float, ? extends java.lang.CharSequence> r21) {
        /*
            r18 = this;
            java.lang.String r0 = "separator"
            r11 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "prefix"
            r1 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "transform"
            r10 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r1)
            r0 = r18
            float[] r8 = r0.elements
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L86
            r5 = 0
            r4 = 0
        L2a:
            r2 = r7[r5]
            long r0 = ~r2
            r12 = 7
            long r0 = r0 << r12
            long r0 = r0 & r2
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r13
            int r12 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r12 == 0) goto L81
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r13 = 8
            int r12 = 8 - r0
            r1 = 0
        L44:
            if (r1 >= r12) goto L7f
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r16 & r2
            r14 = 128(0x80, double:6.32E-322)
            int r0 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r0 >= 0) goto L7b
            int r0 = r5 << 3
            int r0 = r0 + r1
            r14 = r8[r0]
            r0 = -1
            if (r4 != r0) goto L67
            java.lang.String r0 = "..."
            r9.append(r0)
        L5d:
            java.lang.String r1 = r9.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L67:
            if (r4 == 0) goto L6c
            r9.append(r11)
        L6c:
            java.lang.Float r0 = java.lang.Float.valueOf(r14)
            java.lang.Object r0 = r10.invoke(r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r9.append(r0)
            int r4 = r4 + 1
        L7b:
            long r2 = r2 >> r13
            int r1 = r1 + 1
            goto L44
        L7f:
            if (r12 != r13) goto L86
        L81:
            if (r5 == r6) goto L86
            int r5 = r5 + 1
            goto L2a
        L86:
            java.lang.String r0 = ""
            r9.append(r0)
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatSet.joinToString(java.lang.CharSequence, java.lang.CharSequence, kotlin.jvm.functions.Function1):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0088 A[PHI: r4
      0x0088: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x003f, B:20:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r20, java.lang.CharSequence r21, java.lang.CharSequence r22, kotlin.jvm.functions.Function1<? super java.lang.Float, ? extends java.lang.CharSequence> r23) {
        /*
            r19 = this;
            java.lang.String r0 = "separator"
            r12 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "prefix"
            r1 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "postfix"
            r11 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "transform"
            r10 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r1)
            r0 = r19
            float[] r8 = r0.elements
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L8d
            r5 = 0
            r4 = 0
        L31:
            r2 = r7[r5]
            long r0 = ~r2
            r13 = 7
            long r0 = r0 << r13
            long r0 = r0 & r2
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r14
            int r13 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r13 == 0) goto L88
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r14 = 8
            int r13 = 8 - r0
            r1 = 0
        L4b:
            if (r1 >= r13) goto L86
            r15 = 255(0xff, double:1.26E-321)
            long r17 = r2 & r15
            r15 = 128(0x80, double:6.32E-322)
            int r0 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r0 >= 0) goto L82
            int r0 = r5 << 3
            int r0 = r0 + r1
            r15 = r8[r0]
            r0 = -1
            if (r4 != r0) goto L6e
            java.lang.String r0 = "..."
            r9.append(r0)
        L64:
            java.lang.String r1 = r9.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L6e:
            if (r4 == 0) goto L73
            r9.append(r12)
        L73:
            java.lang.Float r0 = java.lang.Float.valueOf(r15)
            java.lang.Object r0 = r10.invoke(r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r9.append(r0)
            int r4 = r4 + 1
        L82:
            long r2 = r2 >> r14
            int r1 = r1 + 1
            goto L4b
        L86:
            if (r13 != r14) goto L8d
        L88:
            if (r5 == r6) goto L8d
            int r5 = r5 + 1
            goto L31
        L8d:
            r9.append(r11)
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatSet.joinToString(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, kotlin.jvm.functions.Function1):java.lang.String");
    }

    public static /* synthetic */ String joinToString$default(FloatSet floatSet, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, int i2, Object obj) {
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
            return floatSet.joinToString(charSequence7, charSequence6, charSequence8, i3, charSequence5);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
    }
}
