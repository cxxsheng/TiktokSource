package X;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;

/* renamed from: X.0Wbs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830890Wbs {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, Paint paint) {
        boolean z;
        if (i >= 0 && i <= 1000 && Build.VERSION.SDK_INT >= 28 && paint != null) {
            Typeface typeface = paint.getTypeface();
            Typeface typeface2 = paint.getTypeface();
            if (typeface2 != null && typeface2.getStyle() == 2) {
                z = true;
            } else {
                z = false;
            }
            paint.setTypeface(Typeface.create(typeface, i, z));
        }
    }
}
