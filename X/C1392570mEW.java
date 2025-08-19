package X;

import android.graphics.Paint;
import com.bytedance.android.livesdk.widget.rollingTextView.Direction;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0mEW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392570mEW {
    public final C1392560mEV LIZ;
    public final Paint LIZIZ;
    public Direction LIZJ;
    public float LIZLLL;
    public char LJ;
    public char LJFF;
    public float LJI;
    public double LJII;
    public double LJIIIIZZ;

    public final void LIZ() {
        float fMeasureText;
        C1392560mEV c1392560mEV = this.LIZ;
        char c = this.LJFF;
        Paint textPaint = this.LIZIZ;
        c1392560mEV.getClass();
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        if (c == 0) {
            fMeasureText = 0.0f;
        } else {
            Float f = c1392560mEV.LIZIZ.get(Character.valueOf(c));
            if (f != null) {
                fMeasureText = f.floatValue();
            } else {
                fMeasureText = textPaint.measureText(String.valueOf(c));
                c1392560mEV.LIZIZ.put(Character.valueOf(c), Float.valueOf(fMeasureText));
            }
        }
        this.LJI = fMeasureText;
        if (fMeasureText != 0.0f && this.LJFF != '.') {
            fMeasureText = RangesKt___RangesKt.coerceAtLeast(this.LIZLLL, fMeasureText);
        }
        this.LIZLLL = fMeasureText;
    }

    public C1392570mEW(C1392560mEV manager, Paint textPaint, Direction direction) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        Intrinsics.checkNotNullParameter(direction, "direction");
        this.LIZ = manager;
        this.LIZIZ = textPaint;
        this.LIZJ = direction;
        LIZ();
    }
}
