package X;

import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PcL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC652820PcL {
    public static final /* synthetic */ int LJFF = 0;
    public int LIZ = 1;
    public final float LIZIZ = C1752906my.LIZ(C442650HHg.LIZ(), 10.0f);
    public final ArrayList<Float> LIZJ;
    public final float LIZLLL;
    public final float LJ;

    public abstract void LIZ(RectF rectF, int i, int i2, float f, float f2, boolean z);

    public abstract float LIZJ(int i);

    public AbstractC652820PcL() {
        Float fValueOf = Float.valueOf(0.0f);
        this.LIZJ = CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf, fValueOf);
        this.LIZLLL = C1752906my.LIZ(C442650HHg.LIZ(), 3.0f);
        this.LJ = C1752906my.LIZ(C442650HHg.LIZ(), 5.5f);
    }

    public ArrayList<Float> LJ(float f) {
        this.LIZJ.set(1, Float.valueOf(f));
        float f2 = 2;
        this.LIZJ.set(0, Float.valueOf(f - ((this.LIZLLL * f2) + this.LJ)));
        this.LIZJ.set(2, Float.valueOf(f + (this.LIZLLL * f2) + this.LJ));
        return this.LIZJ;
    }

    public float LIZLLL(Rect lyricsRect, int i, int i2) {
        float f;
        Intrinsics.checkNotNullParameter(lyricsRect, "lyricsRect");
        if (this.LIZ > 1) {
            f = this.LIZIZ;
        } else {
            f = 0.0f;
        }
        return (((i + lyricsRect.height()) / 2.0f) - i2) - f;
    }
}
