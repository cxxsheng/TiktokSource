package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hjn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219760hjn {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Canvas LJ;
    public final Bitmap LJFF;
    public final int LJI;
    public final int LJII;
    public final float LJIIIIZZ;
    public final long LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ), Long.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1219760hjn) {
            return CheckNpe.checkEqual(((C1219760hjn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchAiScreenShot$CaptureBitmapInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1219760hjn(int i, int i2, int i3, int i4, Canvas canvas, Bitmap bitmap, int i5, int i6, float f, long j) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = canvas;
        this.LJFF = bitmap;
        this.LJI = i5;
        this.LJII = i6;
        this.LJIIIIZZ = f;
        this.LJIIIZ = j;
    }
}
