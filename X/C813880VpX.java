package X;

import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;

/* renamed from: X.0VpX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813880VpX {
    public static ShapeDrawable LIZ(float f, int i, int i2) {
        float f2;
        float f3;
        float f4;
        if ((i2 & 4) != 0) {
            f2 = f;
        } else {
            f2 = 0.0f;
        }
        if ((i2 & 8) != 0) {
            f3 = f;
        } else {
            f3 = 0.0f;
        }
        if ((i2 & 16) != 0) {
            f4 = f;
        } else {
            f4 = 0.0f;
        }
        if ((i2 & 32) == 0) {
            f = 0.0f;
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f2, f2, f3, f3, f4, f4, f, f}, null, null));
        shapeDrawable.getPaint().setColor(i);
        return shapeDrawable;
    }
}
