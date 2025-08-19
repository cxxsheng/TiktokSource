package X;

import android.view.MotionEvent;

/* renamed from: X.0FMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392950FMc {
    public static final C392950FMc LIZ = new C392950FMc();

    public final boolean LIZ(MotionEvent motionEvent, int i) {
        float rawX = motionEvent.getRawX(i);
        if (!Float.isInfinite(rawX) && !Float.isNaN(rawX)) {
            float rawY = motionEvent.getRawY(i);
            if (!Float.isInfinite(rawY) && !Float.isNaN(rawY)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
