package X;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pcb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C652980Pcb {
    public static AbstractC652820PcL LIZ(Paint.Align alig, int i) throws Exception {
        AbstractC652820PcL abstractC652820PcL;
        Intrinsics.checkNotNullParameter(alig, "alig");
        int iOrdinal = alig.ordinal();
        if (iOrdinal == Paint.Align.LEFT.ordinal()) {
            abstractC652820PcL = new AbstractC652820PcL() { // from class: X.0PcY
                @Override // X.AbstractC652820PcL
                public final float LIZJ(int i2) {
                    return 0.0f;
                }

                @Override // X.AbstractC652820PcL
                public final ArrayList<Float> LJ(float f) {
                    this.LIZJ.set(0, Float.valueOf(f + this.LIZLLL));
                    ArrayList<Float> arrayList = this.LIZJ;
                    arrayList.set(1, Float.valueOf(arrayList.get(0).floatValue() + this.LIZLLL + this.LJ));
                    ArrayList<Float> arrayList2 = this.LIZJ;
                    arrayList2.set(2, Float.valueOf(arrayList2.get(1).floatValue() + this.LIZLLL + this.LJ));
                    return this.LIZJ;
                }

                @Override // X.AbstractC652820PcL
                public final void LIZ(RectF dynamicRectF, int i2, int i3, float f, float f2, boolean z) {
                    Intrinsics.checkNotNullParameter(dynamicRectF, "dynamicRectF");
                    if (z) {
                        dynamicRectF.set(f2, 0.0f, i3, i2);
                    } else {
                        dynamicRectF.set(0.0f, 0.0f, f2, i2);
                    }
                }
            };
        } else if (iOrdinal == Paint.Align.RIGHT.ordinal()) {
            abstractC652820PcL = new AbstractC652820PcL() { // from class: X.0PcZ
                public final float LJI = C1752906my.LIZ(C442650HHg.LIZ(), 4.0f);

                @Override // X.AbstractC652820PcL
                public final float LIZJ(int i2) {
                    return i2;
                }

                @Override // X.AbstractC652820PcL
                public final ArrayList<Float> LJ(float f) {
                    Collections.fill(this.LIZJ, Float.valueOf(f - this.LJ));
                    int size = this.LIZJ.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ArrayList<Float> arrayList = this.LIZJ;
                        int size2 = (arrayList.size() - i2) - 1;
                        arrayList.set(size2, Float.valueOf(arrayList.get(size2).floatValue() - (i2 * ((this.LIZLLL * 2) + this.LJ))));
                    }
                    return this.LIZJ;
                }

                @Override // X.AbstractC652820PcL
                public final float LIZLLL(Rect lyricsRect, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(lyricsRect, "lyricsRect");
                    return (lyricsRect.height() - i3) + this.LJI;
                }

                @Override // X.AbstractC652820PcL
                public final void LIZ(RectF dynamicRectF, int i2, int i3, float f, float f2, boolean z) {
                    Intrinsics.checkNotNullParameter(dynamicRectF, "dynamicRectF");
                    float f3 = i3;
                    float f4 = f3 - (f - f2);
                    if (z) {
                        dynamicRectF.set(f4, 0.0f, f3, i2);
                    } else {
                        dynamicRectF.set(0.0f, 0.0f, f4, i2);
                    }
                }
            };
        } else if (iOrdinal == Paint.Align.CENTER.ordinal()) {
            abstractC652820PcL = new AbstractC652820PcL() { // from class: X.0Pcg
                @Override // X.AbstractC652820PcL
                public final float LIZJ(int i2) {
                    return i2 / 2.0f;
                }

                @Override // X.AbstractC652820PcL
                public final void LIZ(RectF dynamicRectF, int i2, int i3, float f, float f2, boolean z) {
                    Intrinsics.checkNotNullParameter(dynamicRectF, "dynamicRectF");
                    float f3 = i3;
                    float f4 = ((f3 - f) / 2.0f) + f2;
                    if (z) {
                        dynamicRectF.set(f4, 0.0f, f3, (i2 / 2) + 5);
                    } else {
                        dynamicRectF.set(0.0f, 0.0f, f4, i2);
                    }
                }
            };
        } else {
            throw new Exception("error Paint.Align");
        }
        abstractC652820PcL.LIZ = i;
        return abstractC652820PcL;
    }
}
