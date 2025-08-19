package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.logging.Logger;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.1HVt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2363141HVt {
    public static final Logger LIZLLL = Logger.getLogger("MpfInfo");
    public C2363201HVz LIZ;
    public C2363161HVv LIZIZ;
    public C20308114Ro LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            MPFData(\n            ");
        sb.append(this.LIZ);
        sb.append(", \n            ");
        sb.append(this.LIZIZ);
        sb.append(", \n            ");
        sb.append(this.LIZJ);
        sb.append("\n            )");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }

    public final byte[] LIZ() throws IOException {
        ByteOrder byteOrder;
        boolean z;
        ByteOrder byteOrder2;
        ByteOrder byteOrder3;
        byte[] bArrPlus;
        ByteOrder byteOrder4;
        ByteOrder byteOrder5;
        ByteOrder byteOrder6;
        ByteOrder byteOrder7;
        ByteOrder byteOrder8;
        if (this.LIZ != null && this.LIZIZ != null && this.LIZJ != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(C1HW1.LIZ);
            C2363201HVz c2363201HVz = this.LIZ;
            Intrinsics.checkNotNull(c2363201HVz);
            c2363201HVz.getClass();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.order(c2363201HVz.LIZ);
            ByteOrder byteOrder9 = c2363201HVz.LIZ;
            ByteOrder byteOrder10 = ByteOrder.BIG_ENDIAN;
            if (Intrinsics.areEqual(byteOrder9, byteOrder10)) {
                byteBufferAllocate.put(C1HW1.LIZJ);
            } else {
                byteBufferAllocate.put(C1HW1.LIZIZ);
            }
            byteBufferAllocate.putInt(c2363201HVz.LIZIZ);
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "byteBuffer.array()");
            byteArrayOutputStream.write(bArrArray);
            C2363161HVv c2363161HVv = this.LIZIZ;
            Intrinsics.checkNotNull(c2363161HVv);
            c2363161HVv.getClass();
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            short s = c2363161HVv.LIZ;
            C2363201HVz c2363201HVz2 = c2363161HVv.LJII.LIZ;
            ByteOrder byteOrder11 = null;
            if (c2363201HVz2 == null || (byteOrder = c2363201HVz2.LIZ) == null) {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            }
            Intrinsics.checkNotNullExpressionValue(byteOrder, "mpfHeader?.mpEndian ?: ByteOrder.LITTLE_ENDIAN");
            ByteBuffer byteBufferOrder = ByteBuffer.allocate(2).order(byteOrder);
            byteBufferOrder.putShort(s);
            byte[] bArrArray2 = byteBufferOrder.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray2, "allocate(Short.SIZE_BYTE…r).putShort(this).array()");
            byteArrayOutputStream2.write(bArrArray2);
            String str = c2363161HVv.LIZIZ;
            if (str != null && str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C2363201HVz c2363201HVz3 = c2363161HVv.LJII.LIZ;
                if (c2363201HVz3 == null) {
                    byteOrder8 = null;
                } else {
                    byteOrder8 = c2363201HVz3.LIZ;
                }
                boolean zAreEqual = Intrinsics.areEqual(byteOrder8, byteOrder10);
                byte[] bArrLIZIZ = C1HW1.LIZLLL;
                if (!zAreEqual) {
                    bArrLIZIZ = C1HW2.LIZIZ(bArrLIZIZ);
                }
                byteArrayOutputStream2.write(bArrLIZIZ);
                byteArrayOutputStream2.write(new byte[]{0, 7, 0, 0, 0, 4});
                String str2 = c2363161HVv.LIZIZ;
                if (str2 != null) {
                    byte[] bytes = str2.getBytes(Charsets.US_ASCII);
                    Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                    byteArrayOutputStream2.write(bytes);
                }
            }
            if (c2363161HVv.LIZJ >= 0) {
                C2363201HVz c2363201HVz4 = c2363161HVv.LJII.LIZ;
                if (c2363201HVz4 == null) {
                    byteOrder6 = null;
                } else {
                    byteOrder6 = c2363201HVz4.LIZ;
                }
                boolean zAreEqual2 = Intrinsics.areEqual(byteOrder6, byteOrder10);
                byte[] bArrLIZIZ2 = C1HW1.LJ;
                if (!zAreEqual2) {
                    bArrLIZIZ2 = C1HW2.LIZIZ(bArrLIZIZ2);
                }
                byteArrayOutputStream2.write(bArrLIZIZ2);
                byteArrayOutputStream2.write(new byte[]{0, 4, 0, 0, 0, 1});
                int i = c2363161HVv.LIZJ;
                C2363201HVz c2363201HVz5 = c2363161HVv.LJII.LIZ;
                if (c2363201HVz5 == null || (byteOrder7 = c2363201HVz5.LIZ) == null) {
                    byteOrder7 = ByteOrder.LITTLE_ENDIAN;
                }
                Intrinsics.checkNotNullExpressionValue(byteOrder7, "mpfHeader?.mpEndian ?: ByteOrder.LITTLE_ENDIAN");
                byteArrayOutputStream2.write(C446100HUn.LIZ(i, byteOrder7));
            }
            if (c2363161HVv.LIZLLL > 0) {
                C2363201HVz c2363201HVz6 = c2363161HVv.LJII.LIZ;
                if (c2363201HVz6 != null) {
                    byteOrder11 = c2363201HVz6.LIZ;
                }
                boolean zAreEqual3 = Intrinsics.areEqual(byteOrder11, byteOrder10);
                byte[] bArrLIZIZ3 = C1HW1.LJFF;
                if (!zAreEqual3) {
                    bArrLIZIZ3 = C1HW2.LIZIZ(bArrLIZIZ3);
                }
                byteArrayOutputStream2.write(bArrLIZIZ3);
                byteArrayOutputStream2.write(new byte[]{0, 7});
                int i2 = c2363161HVv.LIZJ * 16;
                C2363201HVz c2363201HVz7 = c2363161HVv.LJII.LIZ;
                if (c2363201HVz7 == null || (byteOrder4 = c2363201HVz7.LIZ) == null) {
                    byteOrder4 = ByteOrder.LITTLE_ENDIAN;
                }
                Intrinsics.checkNotNullExpressionValue(byteOrder4, "mpfHeader?.mpEndian ?: ByteOrder.LITTLE_ENDIAN");
                byteArrayOutputStream2.write(C446100HUn.LIZ(i2, byteOrder4));
                int i3 = c2363161HVv.LIZLLL;
                C2363201HVz c2363201HVz8 = c2363161HVv.LJII.LIZ;
                if (c2363201HVz8 == null || (byteOrder5 = c2363201HVz8.LIZ) == null) {
                    byteOrder5 = ByteOrder.LITTLE_ENDIAN;
                }
                Intrinsics.checkNotNullExpressionValue(byteOrder5, "mpfHeader?.mpEndian ?: ByteOrder.LITTLE_ENDIAN");
                byteArrayOutputStream2.write(C446100HUn.LIZ(i3, byteOrder5));
            }
            byte[] bArr = c2363161HVv.LJ;
            if (bArr != null) {
                byteArrayOutputStream2.write(bArr);
            }
            byte[] bArr2 = c2363161HVv.LJFF;
            if (bArr2 != null) {
                byteArrayOutputStream2.write(bArr2);
            }
            int i4 = c2363161HVv.LJI;
            C2363201HVz c2363201HVz9 = c2363161HVv.LJII.LIZ;
            if (c2363201HVz9 == null || (byteOrder2 = c2363201HVz9.LIZ) == null) {
                byteOrder2 = ByteOrder.LITTLE_ENDIAN;
            }
            Intrinsics.checkNotNullExpressionValue(byteOrder2, "mpfHeader?.mpEndian ?: ByteOrder.LITTLE_ENDIAN");
            byteArrayOutputStream2.write(C446100HUn.LIZ(i4, byteOrder2));
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "outputStream.toByteArray()");
            byteArrayOutputStream.write(byteArray);
            C20308114Ro c20308114Ro = this.LIZJ;
            Intrinsics.checkNotNull(c20308114Ro);
            c20308114Ro.getClass();
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            List<C2363171HVw> list = c20308114Ro.LIZ;
            if (list != null) {
                for (C2363171HVw c2363171HVw : list) {
                    c2363171HVw.getClass();
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(16);
                    C2363201HVz c2363201HVz10 = c2363171HVw.LJFF.LIZ;
                    if (c2363201HVz10 == null || (byteOrder3 = c2363201HVz10.LIZ) == null) {
                        byteOrder3 = ByteOrder.LITTLE_ENDIAN;
                    }
                    byteBufferAllocate2.order(byteOrder3);
                    byte[] bArr3 = c2363171HVw.LIZ;
                    if (bArr3 == null || (bArrPlus = ArraysKt___ArraysJvmKt.plus(new byte[]{0}, bArr3)) == null) {
                        bArrPlus = ArraysKt___ArraysJvmKt.plus(new byte[]{0}, C1HW1.LJIIIZ);
                    }
                    byteBufferAllocate2.put(bArrPlus);
                    byteBufferAllocate2.putInt(c2363171HVw.LIZIZ);
                    byteBufferAllocate2.putInt(c2363171HVw.LIZJ);
                    byteBufferAllocate2.putShort(c2363171HVw.LIZLLL);
                    byteBufferAllocate2.putShort(c2363171HVw.LJ);
                    byte[] bArrArray3 = byteBufferAllocate2.array();
                    Intrinsics.checkNotNullExpressionValue(bArrArray3, "byteBuffer.array()");
                    byteArrayOutputStream3.write(bArrArray3);
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray2, "byteArrayOutputStream.toByteArray()");
            byteArrayOutputStream.write(byteArray2);
            byte[] byteArray3 = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray3, "byteArrayOutputStream.toByteArray()");
            return byteArray3;
        }
        throw new IllegalArgumentException("mpf data should not has null");
    }
}
