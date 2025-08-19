package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class FloatObjectMap<V> {
    public int _capacity;
    public int _size;
    public long[] metadata = ScatterMapKt.EmptyGroup;
    public float[] keys = FloatSetKt.getEmptyFloatArray();
    public Object[] values = ContainerHelpersKt.EMPTY_OBJECTS;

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

    /* JADX WARN: Removed duplicated region for block: B:22:0x0098 A[PHI: r4
      0x0098: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x004a, B:21:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r21, java.lang.CharSequence r22, java.lang.CharSequence r23, int r24, java.lang.CharSequence r25, kotlin.jvm.functions.Function2<? super java.lang.Float, ? super V, ? extends java.lang.CharSequence> r26) {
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
            float[] r9 = r0.keys
            java.lang.Object[] r8 = r0.values
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L9d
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
            if (r14 == 0) goto L98
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            int r1 = 8 - r0
            r14 = 0
        L54:
            if (r14 >= r1) goto L94
            r15 = 255(0xff, double:1.26E-321)
            long r17 = r2 & r15
            r15 = 128(0x80, double:6.32E-322)
            int r0 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r0 >= 0) goto L8e
            int r0 = r5 << 3
            int r0 = r0 + r14
            r16 = r9[r0]
            r15 = r8[r0]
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
            java.lang.Float r0 = java.lang.Float.valueOf(r16)
            java.lang.Object r0 = r11.invoke(r0, r15)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r10.append(r0)
            int r4 = r4 + 1
        L8e:
            r0 = 8
            long r2 = r2 >> r0
            int r14 = r14 + 1
            goto L54
        L94:
            r0 = 8
            if (r1 != r0) goto L9d
        L98:
            if (r5 == r6) goto L9d
            int r5 = r5 + 1
            goto L3c
        L9d:
            r10.append(r13)
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatObjectMap.joinToString(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, int, java.lang.CharSequence, kotlin.jvm.functions.Function2):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0094 A[PHI: r4
      0x0094: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x0041, B:21:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r20, java.lang.CharSequence r21, java.lang.CharSequence r22, int r23, kotlin.jvm.functions.Function2<? super java.lang.Float, ? super V, ? extends java.lang.CharSequence> r24) {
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
            float[] r9 = r0.keys
            java.lang.Object[] r8 = r0.values
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L99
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
            if (r14 == 0) goto L94
            int r0 = r5 - r6
            int r0 = ~r0
            int r1 = r0 >>> 31
            r0 = 8
            int r14 = 8 - r1
            r1 = 0
        L4d:
            if (r1 >= r14) goto L92
            r15 = 255(0xff, double:1.26E-321)
            long r17 = r2 & r15
            r15 = 128(0x80, double:6.32E-322)
            int r0 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r0 >= 0) goto L8a
            int r0 = r5 << 3
            int r0 = r0 + r1
            r16 = r9[r0]
            r15 = r8[r0]
            r0 = r23
            if (r4 != r0) goto L73
            java.lang.String r0 = "..."
            r10.append(r0)
        L69:
            java.lang.String r1 = r10.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L73:
            if (r4 == 0) goto L78
            r10.append(r13)
        L78:
            java.lang.Float r0 = java.lang.Float.valueOf(r16)
            java.lang.Object r0 = r11.invoke(r0, r15)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r10.append(r0)
            int r4 = r4 + 1
            r0 = 8
            goto L8c
        L8a:
            r0 = 8
        L8c:
            long r2 = r2 >> r0
            int r1 = r1 + 1
            r0 = 8
            goto L4d
        L92:
            if (r14 != r0) goto L99
        L94:
            if (r5 == r6) goto L99
            int r5 = r5 + 1
            goto L33
        L99:
            r10.append(r12)
            goto L69
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatObjectMap.joinToString(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, int, kotlin.jvm.functions.Function2):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0093 A[PHI: r4
      0x0093: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x0041, B:21:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r20, java.lang.CharSequence r21, java.lang.CharSequence r22, kotlin.jvm.functions.Function2<? super java.lang.Float, ? super V, ? extends java.lang.CharSequence> r23) {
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
            float[] r9 = r0.keys
            java.lang.Object[] r8 = r0.values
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
            int r1 = r0 >>> 31
            r0 = 8
            int r14 = 8 - r1
            r1 = 0
        L4d:
            if (r1 >= r14) goto L91
            r15 = 255(0xff, double:1.26E-321)
            long r17 = r2 & r15
            r15 = 128(0x80, double:6.32E-322)
            int r0 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r0 >= 0) goto L89
            int r0 = r5 << 3
            int r0 = r0 + r1
            r16 = r9[r0]
            r15 = r8[r0]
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
            java.lang.Float r0 = java.lang.Float.valueOf(r16)
            java.lang.Object r0 = r11.invoke(r0, r15)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r10.append(r0)
            int r4 = r4 + 1
            r0 = 8
            goto L8b
        L89:
            r0 = 8
        L8b:
            long r2 = r2 >> r0
            int r1 = r1 + 1
            r0 = 8
            goto L4d
        L91:
            if (r14 != r0) goto L98
        L93:
            if (r5 == r6) goto L98
            int r5 = r5 + 1
            goto L33
        L98:
            r10.append(r12)
            goto L68
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatObjectMap.joinToString(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, kotlin.jvm.functions.Function2):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0084 A[PHI: r4
      0x0084: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x0032, B:21:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r20, kotlin.jvm.functions.Function2<? super java.lang.Float, ? super V, ? extends java.lang.CharSequence> r21) {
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
            float[] r9 = r0.keys
            java.lang.Object[] r8 = r0.values
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L89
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
            if (r14 == 0) goto L84
            int r0 = r5 - r6
            int r0 = ~r0
            int r1 = r0 >>> 31
            r0 = 8
            int r14 = 8 - r1
            r1 = 0
        L3e:
            if (r1 >= r14) goto L82
            r15 = 255(0xff, double:1.26E-321)
            long r17 = r2 & r15
            r15 = 128(0x80, double:6.32E-322)
            int r0 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r0 >= 0) goto L7a
            int r0 = r5 << 3
            int r0 = r0 + r1
            r16 = r9[r0]
            r15 = r8[r0]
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
            java.lang.Float r0 = java.lang.Float.valueOf(r16)
            java.lang.Object r0 = r12.invoke(r0, r15)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r11.append(r0)
            int r4 = r4 + 1
            r0 = 8
            goto L7c
        L7a:
            r0 = 8
        L7c:
            long r2 = r2 >> r0
            int r1 = r1 + 1
            r0 = 8
            goto L3e
        L82:
            if (r14 != r0) goto L89
        L84:
            if (r5 == r6) goto L89
            int r5 = r5 + 1
            goto L24
        L89:
            r11.append(r10)
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatObjectMap.joinToString(java.lang.CharSequence, kotlin.jvm.functions.Function2):java.lang.String");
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053 A[PHI: r16
      0x0053: PHI (r16v4 int) = (r16v3 int), (r16v5 int) binds: [B:6:0x0020, B:17:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int hashCode() {
        /*
            r17 = this;
            r0 = r17
            float[] r9 = r0.keys
            java.lang.Object[] r8 = r0.values
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            r16 = 0
            if (r6 < 0) goto L58
            r5 = 0
            r16 = 0
        L12:
            r2 = r7[r5]
            long r0 = ~r2
            r4 = 7
            long r0 = r0 << r4
            long r0 = r0 & r2
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r10
            int r4 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r4 == 0) goto L53
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r11 = 8
            int r10 = 8 - r0
            r4 = 0
        L2c:
            if (r4 >= r10) goto L51
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r2
            r12 = 128(0x80, double:6.32E-322)
            int r0 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r0 >= 0) goto L4b
            int r0 = r5 << 3
            int r0 = r0 + r4
            r1 = r9[r0]
            r0 = r8[r0]
            int r1 = java.lang.Float.floatToIntBits(r1)
            if (r0 == 0) goto L4f
            int r0 = r0.hashCode()
        L48:
            r0 = r0 ^ r1
            int r16 = r16 + r0
        L4b:
            long r2 = r2 >> r11
            int r4 = r4 + 1
            goto L2c
        L4f:
            r0 = 0
            goto L48
        L51:
            if (r10 != r11) goto L58
        L53:
            if (r5 == r6) goto L58
            int r5 = r5 + 1
            goto L12
        L58:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatObjectMap.hashCode():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006c A[PHI: r4
      0x006c: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:10:0x002d, B:22:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r18 = this;
            r11 = r18
            boolean r0 = r11.isEmpty()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "{}"
            return r0
        Lb:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "{"
            r10.<init>(r0)
            float[] r9 = r11.keys
            java.lang.Object[] r8 = r11.values
            long[] r7 = r11.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L71
            r5 = 0
            r4 = 0
        L1f:
            r2 = r7[r5]
            long r0 = ~r2
            r12 = 7
            long r0 = r0 << r12
            long r0 = r0 & r2
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r13
            int r12 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r12 == 0) goto L6c
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r13 = 8
            int r12 = 8 - r0
            r1 = 0
        L39:
            if (r1 >= r12) goto L6a
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r16 & r2
            r14 = 128(0x80, double:6.32E-322)
            int r0 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r0 >= 0) goto L66
            int r14 = r5 << 3
            int r14 = r14 + r1
            r0 = r9[r14]
            r14 = r8[r14]
            r10.append(r0)
            java.lang.String r0 = "="
            r10.append(r0)
            if (r14 != r11) goto L58
            java.lang.String r14 = "(this)"
        L58:
            r10.append(r14)
            int r4 = r4 + 1
            int r0 = r11._size
            if (r4 >= r0) goto L66
            java.lang.String r0 = ", "
            r10.append(r0)
        L66:
            long r2 = r2 >> r13
            int r1 = r1 + 1
            goto L39
        L6a:
            if (r12 != r13) goto L71
        L6c:
            if (r5 == r6) goto L71
            int r5 = r5 + 1
            goto L1f
        L71:
            r0 = 125(0x7d, float:1.75E-43)
            r10.append(r0)
            java.lang.String r1 = r10.toString()
            java.lang.String r0 = "s.append('}').toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatObjectMap.toString():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean all(kotlin.jvm.functions.Function2<? super java.lang.Float, ? super V, java.lang.Boolean> r20) {
        /*
            r19 = this;
            java.lang.String r0 = "predicate"
            r10 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = r19
            float[] r9 = r0.keys
            java.lang.Object[] r8 = r0.values
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            r18 = 1
            if (r6 < 0) goto L61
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
            if (r4 == 0) goto L5c
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r12 = 8
            int r11 = 8 - r0
            r4 = 0
        L33:
            if (r4 >= r11) goto L5a
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r2
            r13 = 128(0x80, double:6.32E-322)
            int r0 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r0 >= 0) goto L56
            int r1 = r5 << 3
            int r1 = r1 + r4
            r0 = r9[r1]
            r1 = r8[r1]
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r10.invoke(r0, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L56
            return r17
        L56:
            long r2 = r2 >> r12
            int r4 = r4 + 1
            goto L33
        L5a:
            if (r11 != r12) goto L61
        L5c:
            if (r5 == r6) goto L61
            int r5 = r5 + 1
            goto L19
        L61:
            return r18
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatObjectMap.all(kotlin.jvm.functions.Function2):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean any(kotlin.jvm.functions.Function2<? super java.lang.Float, ? super V, java.lang.Boolean> r19) {
        /*
            r18 = this;
            java.lang.String r0 = "predicate"
            r10 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = r18
            float[] r9 = r0.keys
            java.lang.Object[] r8 = r0.values
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            r17 = 0
            if (r6 < 0) goto L60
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
            if (r4 == 0) goto L5b
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r12 = 8
            int r11 = 8 - r0
            r4 = 0
        L31:
            if (r4 >= r11) goto L59
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r2
            r13 = 128(0x80, double:6.32E-322)
            int r0 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            r13 = 1
            if (r0 >= 0) goto L55
            int r1 = r5 << 3
            int r1 = r1 + r4
            r0 = r9[r1]
            r1 = r8[r1]
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r10.invoke(r0, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L55
            return r13
        L55:
            long r2 = r2 >> r12
            int r4 = r4 + 1
            goto L31
        L59:
            if (r11 != r12) goto L60
        L5b:
            if (r5 == r6) goto L60
            int r5 = r5 + 1
            goto L17
        L60:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatObjectMap.any(kotlin.jvm.functions.Function2):boolean");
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
                if (this.keys[iNumberOfTrailingZeros] == f) {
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

    public final boolean containsKey(float f) {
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
                if (this.keys[iNumberOfTrailingZeros] == f) {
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

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean containsValue(V r17) {
        /*
            r16 = this;
            r0 = r16
            java.lang.Object[] r12 = r0.values
            long[] r11 = r0.metadata
            int r0 = r11.length
            int r10 = r0 + (-2)
            r15 = 0
            if (r10 < 0) goto L4c
            r9 = 0
        Ld:
            r2 = r11[r9]
            long r0 = ~r2
            r4 = 7
            long r0 = r0 << r4
            long r0 = r0 & r2
            r5 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r5
            int r4 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r4 == 0) goto L47
            int r0 = r9 - r10
            int r0 = ~r0
            int r0 = r0 >>> 31
            r8 = 8
            int r7 = 8 - r0
            r6 = 0
        L27:
            if (r6 >= r7) goto L45
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r2
            r4 = 128(0x80, double:6.32E-322)
            int r0 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r1 = 1
            if (r0 >= 0) goto L41
            int r0 = r9 << 3
            int r0 = r0 + r6
            r0 = r12[r0]
            r4 = r17
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L41
            return r1
        L41:
            long r2 = r2 >> r8
            int r6 = r6 + 1
            goto L27
        L45:
            if (r7 != r8) goto L4c
        L47:
            if (r9 == r10) goto L4c
            int r9 = r9 + 1
            goto Ld
        L4c:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatObjectMap.containsValue(java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005d A[PHI: r17
      0x005d: PHI (r17v4 int) = (r17v3 int), (r17v5 int) binds: [B:6:0x0027, B:15:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int count(kotlin.jvm.functions.Function2<? super java.lang.Float, ? super V, java.lang.Boolean> r19) {
        /*
            r18 = this;
            java.lang.String r0 = "predicate"
            r10 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = r18
            float[] r9 = r0.keys
            java.lang.Object[] r8 = r0.values
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            r17 = 0
            if (r6 < 0) goto L62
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
            if (r4 == 0) goto L5d
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r12 = 8
            int r11 = 8 - r0
            r4 = 0
        L33:
            if (r4 >= r11) goto L5b
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r2
            r13 = 128(0x80, double:6.32E-322)
            int r0 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r0 >= 0) goto L57
            int r1 = r5 << 3
            int r1 = r1 + r4
            r0 = r9[r1]
            r1 = r8[r1]
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r10.invoke(r0, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L57
            int r17 = r17 + 1
        L57:
            long r2 = r2 >> r12
            int r4 = r4 + 1
            goto L33
        L5b:
            if (r11 != r12) goto L62
        L5d:
            if (r5 == r6) goto L62
            int r5 = r5 + 1
            goto L19
        L62:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatObjectMap.count(kotlin.jvm.functions.Function2):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0063, code lost:
    
        return false;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r20) {
        /*
            r19 = this;
            r10 = r20
            r18 = 1
            r2 = r19
            if (r10 != r2) goto L9
            return r18
        L9:
            boolean r0 = r10 instanceof androidx.collection.FloatObjectMap
            r17 = 0
            if (r0 != 0) goto L10
            return r17
        L10:
            androidx.collection.FloatObjectMap r10 = (androidx.collection.FloatObjectMap) r10
            int r1 = r10.getSize()
            int r0 = r2.getSize()
            if (r1 == r0) goto L1d
            return r17
        L1d:
            float[] r9 = r2.keys
            java.lang.Object[] r8 = r2.values
            long[] r7 = r2.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L7a
            r5 = 0
        L29:
            r2 = r7[r5]
            long r0 = ~r2
            r4 = 7
            long r0 = r0 << r4
            long r0 = r0 & r2
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r11
            int r4 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r4 == 0) goto L75
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r12 = 8
            int r11 = 8 - r0
            r4 = 0
        L43:
            if (r4 >= r11) goto L73
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r2
            r13 = 128(0x80, double:6.32E-322)
            int r0 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r0 >= 0) goto L6f
            int r0 = r5 << 3
            int r0 = r0 + r4
            r13 = r9[r0]
            r1 = r8[r0]
            if (r1 != 0) goto L64
            java.lang.Object r0 = r10.get(r13)
            if (r0 != 0) goto L63
            boolean r0 = r10.containsKey(r13)
            if (r0 != 0) goto L6f
        L63:
            return r17
        L64:
            java.lang.Object r0 = r10.get(r13)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L6f
            return r17
        L6f:
            long r2 = r2 >> r12
            int r4 = r4 + 1
            goto L43
        L73:
            if (r11 != r12) goto L7a
        L75:
            if (r5 == r6) goto L7a
            int r5 = r5 + 1
            goto L29
        L7a:
            return r18
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatObjectMap.equals(java.lang.Object):boolean");
    }

    public final int findKeyIndex$collection(float f) {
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
                if (this.keys[iNumberOfTrailingZeros] == f) {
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

    public final void forEach(Function2<? super Float, ? super V, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        float[] fArr = this.keys;
        Object[] objArr = this.values;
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
                            int i4 = (i << 3) + i3;
                            block.invoke(Float.valueOf(fArr[i4]), objArr[i4]);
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

    public final void forEachKey(Function1<? super Float, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        float[] fArr = this.keys;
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

    public final void forEachValue(Function1<? super V, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Object[] objArr = this.values;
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
                            block.invoke(objArr[(i << 3) + i3]);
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

    public final V get(float f) {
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
                if (this.keys[iNumberOfTrailingZeros] == f) {
                    if (iNumberOfTrailingZeros >= 0) {
                        return (V) this.values[iNumberOfTrailingZeros];
                    }
                    return null;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) == 0) {
                i5 += 8;
                i4 = (i4 + i5) & i3;
            } else {
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007f A[PHI: r4
      0x007f: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x002b, B:21:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(kotlin.jvm.functions.Function2<? super java.lang.Float, ? super V, ? extends java.lang.CharSequence> r19) {
        /*
            r18 = this;
            java.lang.String r0 = "transform"
            r12 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r10 = ""
            r11.<init>(r10)
            r0 = r18
            float[] r9 = r0.keys
            java.lang.Object[] r8 = r0.values
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L84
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
            if (r13 == 0) goto L7f
            int r0 = r5 - r6
            int r0 = ~r0
            int r1 = r0 >>> 31
            r0 = 8
            int r13 = 8 - r1
            r1 = 0
        L37:
            if (r1 >= r13) goto L7d
            r14 = 255(0xff, double:1.26E-321)
            long r16 = r2 & r14
            r14 = 128(0x80, double:6.32E-322)
            int r0 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r0 >= 0) goto L75
            int r0 = r5 << 3
            int r0 = r0 + r1
            r15 = r9[r0]
            r14 = r8[r0]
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
            java.lang.Float r0 = java.lang.Float.valueOf(r15)
            java.lang.Object r0 = r12.invoke(r0, r14)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r11.append(r0)
            int r4 = r4 + 1
            r0 = 8
            goto L77
        L75:
            r0 = 8
        L77:
            long r2 = r2 >> r0
            int r1 = r1 + 1
            r0 = 8
            goto L37
        L7d:
            if (r13 != r0) goto L84
        L7f:
            if (r5 == r6) goto L84
            int r5 = r5 + 1
            goto L1d
        L84:
            r11.append(r10)
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatObjectMap.joinToString(kotlin.jvm.functions.Function2):java.lang.String");
    }

    public final V getOrElse(float f, Function0<? extends V> defaultValue) {
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        V v = get(f);
        if (v == null) {
            return defaultValue.invoke();
        }
        return v;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0068, code lost:
    
        if (((r2 & ((~r2) << 6)) & (-9187201950435737472L)) != 0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final V getOrDefault(float r15, V r16) {
        /*
            r14 = this;
            int r1 = java.lang.Float.floatToIntBits(r15)
            r0 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r1 = r1 * r0
            int r0 = r1 << 16
            r1 = r1 ^ r0
            r7 = r1 & 127(0x7f, float:1.78E-43)
            int r6 = r14._capacity
            int r13 = r1 >>> 7
            r13 = r13 & r6
            r12 = 0
        L13:
            long[] r3 = r14.metadata
            int r2 = r13 >> 3
            r0 = r13 & 7
            int r1 = r0 << 3
            r8 = r3[r2]
            long r8 = r8 >>> r1
            int r0 = r2 + 1
            r2 = r3[r0]
            int r0 = 64 - r1
            long r2 = r2 << r0
            long r4 = (long) r1
            long r0 = -r4
            r4 = 63
            long r0 = r0 >> r4
            long r2 = r2 & r0
            long r2 = r2 | r8
            long r4 = (long) r7
            r0 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r4 = r4 * r0
            long r4 = r4 ^ r2
            long r8 = r4 - r0
            long r0 = ~r4
            long r0 = r0 & r8
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r10
        L3e:
            r8 = 0
            int r4 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r4 == 0) goto L61
            int r4 = java.lang.Long.numberOfTrailingZeros(r0)
            int r5 = r4 >> 3
            int r5 = r5 + r13
            r5 = r5 & r6
            float[] r4 = r14.keys
            r4 = r4[r5]
            int r4 = (r4 > r15 ? 1 : (r4 == r15 ? 0 : -1))
            if (r4 != 0) goto L5b
            if (r5 < 0) goto L6f
            java.lang.Object[] r0 = r14.values
            r0 = r0[r5]
            return r0
        L5b:
            r8 = 1
            long r4 = r0 - r8
            long r0 = r0 & r4
            goto L3e
        L61:
            long r0 = ~r2
            r4 = 6
            long r0 = r0 << r4
            long r2 = r2 & r0
            long r2 = r2 & r10
            int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r0 != 0) goto L6f
            int r12 = r12 + 8
            int r13 = r13 + r12
            r13 = r13 & r6
            goto L13
        L6f:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatObjectMap.getOrDefault(float, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008c A[PHI: r4
      0x008c: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x003a, B:21:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r19, java.lang.CharSequence r20, kotlin.jvm.functions.Function2<? super java.lang.Float, ? super V, ? extends java.lang.CharSequence> r21) {
        /*
            r18 = this;
            java.lang.String r0 = "separator"
            r12 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "prefix"
            r1 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "transform"
            r11 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r1)
            r0 = r18
            float[] r9 = r0.keys
            java.lang.Object[] r8 = r0.values
            long[] r7 = r0.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L91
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
            if (r13 == 0) goto L8c
            int r0 = r5 - r6
            int r0 = ~r0
            int r1 = r0 >>> 31
            r0 = 8
            int r13 = 8 - r1
            r1 = 0
        L46:
            if (r1 >= r13) goto L8a
            r14 = 255(0xff, double:1.26E-321)
            long r16 = r2 & r14
            r14 = 128(0x80, double:6.32E-322)
            int r0 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r0 >= 0) goto L82
            int r0 = r5 << 3
            int r0 = r0 + r1
            r15 = r9[r0]
            r14 = r8[r0]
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
            java.lang.Float r0 = java.lang.Float.valueOf(r15)
            java.lang.Object r0 = r11.invoke(r0, r14)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r10.append(r0)
            int r4 = r4 + 1
            r0 = 8
            goto L84
        L82:
            r0 = 8
        L84:
            long r2 = r2 >> r0
            int r1 = r1 + 1
            r0 = 8
            goto L46
        L8a:
            if (r13 != r0) goto L91
        L8c:
            if (r5 == r6) goto L91
            int r5 = r5 + 1
            goto L2c
        L91:
            java.lang.String r0 = ""
            r10.append(r0)
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatObjectMap.joinToString(java.lang.CharSequence, java.lang.CharSequence, kotlin.jvm.functions.Function2):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0095 A[PHI: r5
      0x0095: PHI (r5v2 int) = (r5v1 int), (r5v3 int) binds: [B:6:0x0043, B:21:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r20, java.lang.CharSequence r21, java.lang.CharSequence r22, int r23, java.lang.CharSequence r24) {
        /*
            r19 = this;
            java.lang.String r1 = "separator"
            r18 = r20
            r0 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.String r0 = "prefix"
            r1 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "postfix"
            r13 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "truncated"
            r12 = r24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r1)
            r0 = r19
            float[] r10 = r0.keys
            java.lang.Object[] r9 = r0.values
            long[] r8 = r0.metadata
            int r0 = r8.length
            int r7 = r0 + (-2)
            if (r7 < 0) goto L9a
            r6 = 0
            r5 = 0
        L35:
            r3 = r8[r6]
            long r0 = ~r3
            r2 = 7
            long r0 = r0 << r2
            long r0 = r0 & r3
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r14
            int r2 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r2 == 0) goto L95
            int r0 = r6 - r7
            int r0 = ~r0
            int r1 = r0 >>> 31
            r0 = 8
            int r15 = 8 - r1
            r14 = 0
        L4f:
            if (r14 >= r15) goto L93
            r0 = 255(0xff, double:1.26E-321)
            long r16 = r3 & r0
            r1 = 128(0x80, double:6.32E-322)
            int r0 = (r16 > r1 ? 1 : (r16 == r1 ? 0 : -1))
            if (r0 >= 0) goto L8b
            int r0 = r6 << 3
            int r0 = r0 + r14
            r2 = r10[r0]
            r1 = r9[r0]
            r0 = r23
            r0 = r0
            if (r5 != r0) goto L74
            r11.append(r12)
        L6a:
            java.lang.String r1 = r11.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L74:
            if (r5 == 0) goto L7b
            r0 = r18
            r11.append(r0)
        L7b:
            r11.append(r2)
            r0 = 61
            r11.append(r0)
            r11.append(r1)
            int r5 = r5 + 1
            r0 = 8
            goto L8d
        L8b:
            r0 = 8
        L8d:
            long r3 = r3 >> r0
            int r14 = r14 + 1
            r0 = 8
            goto L4f
        L93:
            if (r15 != r0) goto L9a
        L95:
            if (r6 == r7) goto L9a
            int r6 = r6 + 1
            goto L35
        L9a:
            r11.append(r13)
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatObjectMap.joinToString(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, int, java.lang.CharSequence):java.lang.String");
    }

    public static /* synthetic */ String joinToString$default(FloatObjectMap floatObjectMap, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, int i2, Object obj) {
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
            return floatObjectMap.joinToString(charSequence7, charSequence6, charSequence8, i3, charSequence5);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
    }
}
