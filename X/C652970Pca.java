package X;

import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C652970Pca extends AbstractC652820PcL {
    public int LJI;

    @Override // X.AbstractC652820PcL
    public final float LIZJ(int i) {
        return i;
    }

    @Override // X.AbstractC652820PcL
    public final float LIZLLL(Rect lyricsRect, int i, int i2) {
        Intrinsics.checkNotNullParameter(lyricsRect, "lyricsRect");
        return (lyricsRect.height() - i2) + C1752906my.LIZ(C442650HHg.LIZ(), 4.0f);
    }

    @Override // X.AbstractC652820PcL
    public final void LIZ(RectF dynamicRectF, int i, int i2, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(dynamicRectF, "dynamicRectF");
        float f3 = i2;
        if (this.LJI % 2 == 0) {
            dynamicRectF.set(0.0f, 0.0f, f2, i / 2.0f);
            return;
        }
        float f4 = f3 - f;
        float f5 = i;
        dynamicRectF.set(f4, f5 / 2.0f, f2 + f4, f5);
    }
}
