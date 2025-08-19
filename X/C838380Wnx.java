package X;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* renamed from: X.0Wnx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838380Wnx implements TypeEvaluator<Rect> {
    public final Rect LIZ;

    public C838380Wnx() {
    }

    public C838380Wnx(Rect rect) {
        this.LIZ = rect;
    }

    @Override // android.animation.TypeEvaluator
    public final Rect evaluate(float f, Rect rect, Rect rect2) {
        Rect rect3 = rect;
        Rect rect4 = rect2;
        int i = rect3.left + ((int) ((rect4.left - r4) * f));
        int i2 = rect3.top + ((int) ((rect4.top - r3) * f));
        int i3 = rect3.right + ((int) ((rect4.right - r2) * f));
        int i4 = rect3.bottom + ((int) ((rect4.bottom - r1) * f));
        Rect rect5 = this.LIZ;
        if (rect5 == null) {
            return new Rect(i, i2, i3, i4);
        }
        rect5.set(i, i2, i3, i4);
        return this.LIZ;
    }
}
