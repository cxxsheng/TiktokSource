package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FLm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC392790FLm implements C0FN8 {
    public String LIZ;
    public final int[] LIZIZ = new int[2];

    public final String LIZLLL() {
        String str = this.LIZ;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("text");
        return null;
    }

    public final int[] LIZJ(int i, int i2) {
        if (i >= 0 && i2 >= 0 && i != i2) {
            int[] iArr = this.LIZIZ;
            iArr[0] = i;
            iArr[1] = i2;
            return iArr;
        }
        return null;
    }
}
