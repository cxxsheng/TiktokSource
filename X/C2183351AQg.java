package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AQg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2183351AQg {
    public final float[] LIZ;
    public final Matrix LIZIZ;
    public final RectF LIZJ;
    public final float LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final int LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoryCancelRedoData(boundPoints=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", imageMatrix=");
        sb.append(this.LIZIZ);
        sb.append(", cropWindowRect=");
        sb.append(this.LIZJ);
        sb.append(", mZoom=");
        sb.append(this.LIZLLL);
        sb.append(", mFlipHorizontally=");
        sb.append(this.LJ);
        sb.append(", mFlipVertically=");
        sb.append(this.LJFF);
        sb.append(", mDegreesRotated=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.LIZ) * 31) + this.LIZIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C2183351AQg.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.infoSticker.customsticker.crop.MemoryCancelRedoData");
        C2183351AQg c2183351AQg = (C2183351AQg) obj;
        if (Arrays.equals(this.LIZ, c2183351AQg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2183351AQg.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C2183351AQg(float[] boundPoints, Matrix imageMatrix, RectF cropWindowRect, float f, boolean z, boolean z2, int i) {
        Intrinsics.checkNotNullParameter(boundPoints, "boundPoints");
        Intrinsics.checkNotNullParameter(imageMatrix, "imageMatrix");
        Intrinsics.checkNotNullParameter(cropWindowRect, "cropWindowRect");
        this.LIZ = boundPoints;
        this.LIZIZ = imageMatrix;
        this.LIZJ = cropWindowRect;
        this.LIZLLL = f;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = i;
    }
}
