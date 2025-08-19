package X;

import android.graphics.Rect;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05C2, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05C2 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("left")
    public float[] LIZIZ;

    @SerializedName("top")
    public float[] LIZJ;

    @SerializedName("right")
    public float[] LIZLLL;

    @SerializedName("bottom")
    public float[] LJ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final Rect[] LIZIZ(int i, int i2) {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4 = this.LIZIZ;
        Rect[] rectArr = null;
        if (fArr4 != null && (fArr = this.LIZJ) != null && (fArr2 = this.LIZLLL) != null && (fArr3 = this.LJ) != null) {
            int length = fArr4.length;
            int length2 = fArr.length;
            int length3 = fArr2.length;
            int length4 = fArr3.length;
            if (length == length2 && length2 == length3 && length3 == length4 && length4 > 0) {
                rectArr = new Rect[length];
                for (int i3 = 0; i3 < length; i3++) {
                    float[] fArr5 = this.LIZIZ;
                    Intrinsics.checkNotNull(fArr5);
                    float f = i;
                    int i4 = (int) (fArr5[i3] * f);
                    float[] fArr6 = this.LIZJ;
                    Intrinsics.checkNotNull(fArr6);
                    float f2 = i2;
                    int i5 = (int) (fArr6[i3] * f2);
                    float[] fArr7 = this.LIZLLL;
                    Intrinsics.checkNotNull(fArr7);
                    int i6 = (int) (fArr7[i3] * f);
                    float[] fArr8 = this.LJ;
                    Intrinsics.checkNotNull(fArr8);
                    rectArr[i3] = new Rect(i4, i5, i6, (int) (fArr8[i3] * f2));
                }
            }
        }
        return rectArr;
    }
}
