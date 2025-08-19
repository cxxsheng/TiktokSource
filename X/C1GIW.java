package X;

import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GIW, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GIW {
    public byte[] LIZ = new byte[16];
    public int LIZIZ;

    public final byte LIZIZ(int i) {
        if (i < this.LIZIZ) {
            return this.LIZ[i];
        }
        throw new IndexOutOfBoundsException(LIZJ(i, FetchV3Method.METHOD_GET));
    }

    public final void LIZ(byte b) {
        int i = this.LIZIZ + 1;
        byte[] bArr = this.LIZ;
        if (i > bArr.length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + (bArr.length >>> 1));
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(elements, nextCapacity)");
            this.LIZ = bArrCopyOf;
        }
        byte[] bArr2 = this.LIZ;
        int i2 = this.LIZIZ;
        this.LIZIZ = i2 + 1;
        bArr2[i2] = b;
    }

    public final String LIZJ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlcByteArrayList:");
        sb.append(str);
        sb.append(", size: ");
        sb.append(this.LIZIZ);
        sb.append(", index: ");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }
}
