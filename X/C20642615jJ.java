package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.15jJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20642615jJ {
    public int[] LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LUTImage{lutWidth=");
        sb.append(this.LIZIZ);
        sb.append(", lutHeight=");
        sb.append(this.LIZJ);
        sb.append(", sideSize=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C20642615jJ(Bitmap lutBitmap) {
        boolean z;
        int i;
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(lutBitmap, "lutBitmap");
        int width = lutBitmap.getWidth();
        int height = lutBitmap.getHeight();
        int[] iArr = new int[width * height];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(lutBitmap, iArr, 0, width, 0, 0, width, height);
        this.LIZIZ = width;
        this.LIZJ = height;
        this.LIZ = iArr;
        if (width == height) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(Math.pow(width * width, 0.3333333333333333d));
        } else {
            if (width > height) {
                i = height;
            } else {
                i = width;
            }
            iRoundToInt = MathKt__MathJVMKt.roundToInt(Math.pow(i * (width <= height ? height : width), 0.3333333333333333d));
        }
        this.LIZLLL = iRoundToInt;
        this.LJ = height / iRoundToInt;
        this.LJFF = 256 / iRoundToInt;
        lutBitmap.recycle();
    }
}
