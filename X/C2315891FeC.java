package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FeC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2315891FeC {
    public byte[] LIZ;
    public int LIZIZ;

    public String toString() {
        return this.LIZ.toString();
    }

    public C2315891FeC(int i) {
        if (i >= 0) {
            this.LIZ = new byte[i];
        } else {
            String strStringPlus = Intrinsics.stringPlus("Negative initial size: ", Integer.valueOf(i));
            strStringPlus.toString();
            throw new IllegalArgumentException(strStringPlus);
        }
    }

    public final void LIZ(byte[] b, int i, int i2) {
        Intrinsics.checkNotNullParameter(b, "b");
        if (i >= 0 && i <= b.length && i2 >= 0) {
            int i3 = i + i2;
            if (i3 - b.length <= 0) {
                int i4 = this.LIZIZ + i2;
                byte[] bArr = this.LIZ;
                if (i4 - bArr.length > 0) {
                    int length = bArr.length << 1;
                    if (length - i4 < 0) {
                        length = i4;
                    }
                    if (length - 2147483639 > 0) {
                        if (i4 >= 0) {
                            if (i4 > 2147483639) {
                                length = UserPublishActiveness.INVALID_VALUE;
                            } else {
                                length = 2147483639;
                            }
                        } else {
                            "out of memory!".toString();
                            throw new IllegalStateException("out of memory!");
                        }
                    }
                    byte[] bArrCopyOf = Arrays.copyOf(bArr, length);
                    Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, newSize)");
                    this.LIZ = bArrCopyOf;
                }
                ArraysKt.copyInto(b, this.LIZ, this.LIZIZ, i, i3);
                this.LIZIZ += i2;
                return;
            }
        }
        throw new IndexOutOfBoundsException();
    }
}
