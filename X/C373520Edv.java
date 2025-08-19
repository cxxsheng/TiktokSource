package X;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Edv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373520Edv {
    public int LIZ;
    public long[] LIZIZ = new long[2];

    public final void LIZ(long j) {
        int i = this.LIZ;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.LIZIZ[i2] == j) {
                return;
            }
        }
        int i3 = this.LIZ;
        long[] jArr = this.LIZIZ;
        if (i3 >= jArr.length) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i3 + 1, jArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.LIZIZ = jArrCopyOf;
        }
        this.LIZIZ[i3] = j;
        if (i3 >= this.LIZ) {
            this.LIZ = i3 + 1;
        }
    }
}
