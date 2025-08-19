package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class ObjectFloatMap<K> {
    public int _capacity;
    public int _size;
    public long[] metadata = ScatterMapKt.EmptyGroup;
    public Object[] keys = ContainerHelpersKt.EMPTY_OBJECTS;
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

    /* JADX WARN: Removed duplicated region for block: B:22:0x0098 A[PHI: r4
      0x0098: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x004a, B:21:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r21, java.lang.CharSequence r22, java.lang.CharSequence r23, int r24, java.lang.CharSequence r25, kotlin.jvm.functions.Function2<? super K, ? super java.lang.Float, ? extends java.lang.CharSequence> r26) {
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
            java.lang.Object[] r9 = r0.keys
            float[] r8 = r0.values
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
            r15 = r9[r0]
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
            java.lang.Float r0 = java.lang.Float.valueOf(r16)
            java.lang.Object r0 = r11.invoke(r15, r0)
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ObjectFloatMap.joinToString(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, int, java.lang.CharSequence, kotlin.jvm.functions.Function2):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0094 A[PHI: r4
      0x0094: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x0041, B:21:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r20, java.lang.CharSequence r21, java.lang.CharSequence r22, int r23, kotlin.jvm.functions.Function2<? super K, ? super java.lang.Float, ? extends java.lang.CharSequence> r24) {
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
            java.lang.Object[] r9 = r0.keys
            float[] r8 = r0.values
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
            r15 = r9[r0]
            r16 = r8[r0]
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
            java.lang.Object r0 = r11.invoke(r15, r0)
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ObjectFloatMap.joinToString(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, int, kotlin.jvm.functions.Function2):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0093 A[PHI: r4
      0x0093: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x0041, B:21:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r20, java.lang.CharSequence r21, java.lang.CharSequence r22, kotlin.jvm.functions.Function2<? super K, ? super java.lang.Float, ? extends java.lang.CharSequence> r23) {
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
            java.lang.Object[] r9 = r0.keys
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
            r15 = r9[r0]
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
            java.lang.Float r0 = java.lang.Float.valueOf(r16)
            java.lang.Object r0 = r11.invoke(r15, r0)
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ObjectFloatMap.joinToString(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, kotlin.jvm.functions.Function2):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0084 A[PHI: r4
      0x0084: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x0032, B:21:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r20, kotlin.jvm.functions.Function2<? super K, ? super java.lang.Float, ? extends java.lang.CharSequence> r21) {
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
            java.lang.Object[] r9 = r0.keys
            float[] r8 = r0.values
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
            r15 = r9[r0]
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
            java.lang.Float r0 = java.lang.Float.valueOf(r16)
            java.lang.Object r0 = r12.invoke(r15, r0)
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ObjectFloatMap.joinToString(java.lang.CharSequence, kotlin.jvm.functions.Function2):java.lang.String");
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
            java.lang.Object[] r9 = r0.keys
            float[] r8 = r0.values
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
            if (r1 == 0) goto L4f
            int r1 = r1.hashCode()
        L44:
            int r0 = java.lang.Float.floatToIntBits(r0)
            r0 = r0 ^ r1
            int r16 = r16 + r0
        L4b:
            long r2 = r2 >> r11
            int r4 = r4 + 1
            goto L2c
        L4f:
            r1 = 0
            goto L44
        L51:
            if (r10 != r11) goto L58
        L53:
            if (r5 == r6) goto L58
            int r5 = r5 + 1
            goto L12
        L58:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ObjectFloatMap.hashCode():int");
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
            java.lang.Object[] r9 = r11.keys
            float[] r8 = r11.values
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
            if (r0 != r11) goto L50
            java.lang.String r0 = "(this)"
        L50:
            r10.append(r0)
            java.lang.String r0 = "="
            r10.append(r0)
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ObjectFloatMap.toString():java.lang.String");
    }

    public final boolean contains(K k) {
        if (findKeyIndex(k) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsKey(K k) {
        if (findKeyIndex(k) >= 0) {
            return true;
        }
        return false;
    }

    public final float get(K k) {
        int iFindKeyIndex = findKeyIndex(k);
        if (iFindKeyIndex >= 0) {
            return this.values[iFindKeyIndex];
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("There is no key ");
        sb.append(k);
        sb.append(" in the map");
        throw new NoSuchElementException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean all(kotlin.jvm.functions.Function2<? super K, ? super java.lang.Float, java.lang.Boolean> r20) {
        /*
            r19 = this;
            java.lang.String r0 = "predicate"
            r10 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = r19
            java.lang.Object[] r9 = r0.keys
            float[] r8 = r0.values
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
            int r0 = r5 << 3
            int r0 = r0 + r4
            r1 = r9[r0]
            r0 = r8[r0]
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r10.invoke(r1, r0)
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ObjectFloatMap.all(kotlin.jvm.functions.Function2):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean any(kotlin.jvm.functions.Function2<? super K, ? super java.lang.Float, java.lang.Boolean> r19) {
        /*
            r18 = this;
            java.lang.String r0 = "predicate"
            r10 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = r18
            java.lang.Object[] r9 = r0.keys
            float[] r8 = r0.values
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
            int r0 = r5 << 3
            int r0 = r0 + r4
            r1 = r9[r0]
            r0 = r8[r0]
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r10.invoke(r1, r0)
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ObjectFloatMap.any(kotlin.jvm.functions.Function2):boolean");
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ObjectFloatMap.containsValue(float):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005d A[PHI: r17
      0x005d: PHI (r17v4 int) = (r17v3 int), (r17v5 int) binds: [B:6:0x0027, B:15:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int count(kotlin.jvm.functions.Function2<? super K, ? super java.lang.Float, java.lang.Boolean> r19) {
        /*
            r18 = this;
            java.lang.String r0 = "predicate"
            r10 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = r18
            java.lang.Object[] r9 = r0.keys
            float[] r8 = r0.values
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
            int r0 = r5 << 3
            int r0 = r0 + r4
            r1 = r9[r0]
            r0 = r8[r0]
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r10.invoke(r1, r0)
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ObjectFloatMap.count(kotlin.jvm.functions.Function2):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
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
            boolean r0 = r10 instanceof androidx.collection.ObjectFloatMap
            r17 = 0
            if (r0 != 0) goto L10
            return r17
        L10:
            androidx.collection.ObjectFloatMap r10 = (androidx.collection.ObjectFloatMap) r10
            int r1 = r10.getSize()
            int r0 = r2.getSize()
            if (r1 == r0) goto L1d
            return r17
        L1d:
            java.lang.Object[] r9 = r2.keys
            float[] r8 = r2.values
            long[] r7 = r2.metadata
            int r0 = r7.length
            int r6 = r0 + (-2)
            if (r6 < 0) goto L69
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
            if (r4 == 0) goto L64
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r12 = 8
            int r11 = 8 - r0
            r4 = 0
        L43:
            if (r4 >= r11) goto L62
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r2
            r13 = 128(0x80, double:6.32E-322)
            int r0 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r0 >= 0) goto L5e
            int r1 = r5 << 3
            int r1 = r1 + r4
            r0 = r9[r1]
            r1 = r8[r1]
            float r0 = r10.get(r0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 == 0) goto L5e
            return r17
        L5e:
            long r2 = r2 >> r12
            int r4 = r4 + 1
            goto L43
        L62:
            if (r11 != r12) goto L69
        L64:
            if (r5 == r6) goto L69
            int r5 = r5 + 1
            goto L29
        L69:
            return r18
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ObjectFloatMap.equals(java.lang.Object):boolean");
    }

    public final int findKeyIndex(K k) {
        int iHashCode;
        if (k != null) {
            iHashCode = k.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * (-862048943);
        int i2 = i ^ (i << 16);
        int i3 = i2 & NitaOptAB.OPEN_ALL;
        int i4 = this._capacity;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (i3 * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (Intrinsics.areEqual(this.keys[iNumberOfTrailingZeros], k)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
    }

    public final void forEach(Function2<? super K, ? super Float, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Object[] objArr = this.keys;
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
                            int i4 = (i << 3) + i3;
                            block.invoke(objArr[i4], Float.valueOf(fArr[i4]));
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

    public final void forEachKey(Function1<? super K, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Object[] objArr = this.keys;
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

    /* JADX WARN: Removed duplicated region for block: B:22:0x007f A[PHI: r4
      0x007f: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x002b, B:21:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(kotlin.jvm.functions.Function2<? super K, ? super java.lang.Float, ? extends java.lang.CharSequence> r19) {
        /*
            r18 = this;
            java.lang.String r0 = "transform"
            r12 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r10 = ""
            r11.<init>(r10)
            r0 = r18
            java.lang.Object[] r9 = r0.keys
            float[] r8 = r0.values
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
            r14 = r9[r0]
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
            java.lang.Float r0 = java.lang.Float.valueOf(r15)
            java.lang.Object r0 = r12.invoke(r14, r0)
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ObjectFloatMap.joinToString(kotlin.jvm.functions.Function2):java.lang.String");
    }

    public final float getOrDefault(K k, float f) {
        int iFindKeyIndex = findKeyIndex(k);
        if (iFindKeyIndex >= 0) {
            return this.values[iFindKeyIndex];
        }
        return f;
    }

    public final float getOrElse(K k, Function0<Float> defaultValue) {
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        int iFindKeyIndex = findKeyIndex(k);
        if (iFindKeyIndex >= 0) {
            return this.values[iFindKeyIndex];
        }
        return defaultValue.invoke().floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008c A[PHI: r4
      0x008c: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:6:0x003a, B:21:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String joinToString(java.lang.CharSequence r19, java.lang.CharSequence r20, kotlin.jvm.functions.Function2<? super K, ? super java.lang.Float, ? extends java.lang.CharSequence> r21) {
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
            java.lang.Object[] r9 = r0.keys
            float[] r8 = r0.values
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
            r14 = r9[r0]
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
            java.lang.Float r0 = java.lang.Float.valueOf(r15)
            java.lang.Object r0 = r11.invoke(r14, r0)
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ObjectFloatMap.joinToString(java.lang.CharSequence, java.lang.CharSequence, kotlin.jvm.functions.Function2):java.lang.String");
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
            java.lang.Object[] r10 = r0.keys
            float[] r9 = r0.values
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ObjectFloatMap.joinToString(java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, int, java.lang.CharSequence):java.lang.String");
    }

    public static /* synthetic */ String joinToString$default(ObjectFloatMap objectFloatMap, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, int i2, Object obj) {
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
            return objectFloatMap.joinToString(charSequence7, charSequence6, charSequence8, i3, charSequence5);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
    }
}
