package X;

import com.bytedance.forest.model.ForestBuffer;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ppv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531080ppv extends ByteArrayOutputStream {
    public C1530850ppY a;

    public final int LIZJ() {
        return ((ByteArrayOutputStream) this).count;
    }

    public final byte[] LIZIZ() {
        byte[] buf = ((ByteArrayOutputStream) this).buf;
        Intrinsics.checkExpressionValueIsNotNull(buf, "buf");
        return buf;
    }

    public final void LIZ() {
        int length = ((ByteArrayOutputStream) this).buf.length;
        int i = ((ByteArrayOutputStream) this).count;
        if (i > length) {
            C1530670ppG c1530670ppG = this.a.LJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unexpected count is larger than the size of buf, count=");
            sb.append(((ByteArrayOutputStream) this).count);
            sb.append(", bufSize=");
            sb.append(length);
            C1530670ppG.LIZ(c1530670ppG, 6, ForestBuffer.TAG, StringBuilderCache.release(sb), true, null, null, 48);
            return;
        }
        if (i < length) {
            C1530670ppG c1530670ppG2 = this.a.LJI;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("trim buf from ");
            sb2.append(length);
            sb2.append(" to ");
            sb2.append(((ByteArrayOutputStream) this).count);
            C1530670ppG.LIZ(c1530670ppG2, 3, ForestBuffer.TAG, StringBuilderCache.release(sb2), true, null, null, 48);
            byte[] buf = ((ByteArrayOutputStream) this).buf;
            Intrinsics.checkExpressionValueIsNotNull(buf, "buf");
            byte[] bArrCopyOf = Arrays.copyOf(buf, ((ByteArrayOutputStream) this).count);
            Intrinsics.checkExpressionValueIsNotNull(bArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
            ((ByteArrayOutputStream) this).buf = bArrCopyOf;
        }
    }

    public C1531080ppv(int i, C1530850ppY c1530850ppY) {
        super(i);
        this.a = c1530850ppY;
    }

    public final void LIZLLL(int i, int i2, int i3, byte[] bArr) {
        if (i >= 0) {
            if (i2 + i3 <= bArr.length) {
                if (i >= ((ByteArrayOutputStream) this).buf.length) {
                    C1530670ppG c1530670ppG = this.a.LJI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startPos ");
                    sb.append(i);
                    sb.append(" larger than cached data size, count=");
                    sb.append(((ByteArrayOutputStream) this).count);
                    sb.append(", buf size=");
                    sb.append(((ByteArrayOutputStream) this).buf.length);
                    C1530670ppG.LIZ(c1530670ppG, 6, ForestBuffer.TAG, StringBuilderCache.release(sb), false, null, null, 48);
                }
                ((ByteArrayOutputStream) this).count = i;
                write(bArr, i2, i3);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("can not copy bytes from ");
            sb2.append(i2);
            sb2.append(" to ");
            sb2.append(i3);
            sb2.append(", input bytearray size is ");
            sb2.append(bArr.length);
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
        throw new IllegalArgumentException("startPos less than zero");
    }
}
