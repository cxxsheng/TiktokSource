package X;

import android.view.View;

/* renamed from: X.08Hq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2134308Hq {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(View view, int i, int i2) {
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float f = i;
        if (f >= view.getLeft() + translationX && f <= view.getRight() + translationX) {
            float f2 = i2;
            if (f2 >= view.getTop() + translationY && f2 <= view.getBottom() + translationY) {
                return true;
            }
            return false;
        }
        return false;
    }
}
