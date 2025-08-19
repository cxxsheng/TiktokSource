package X;

import android.view.KeyEvent;

/* renamed from: X.0Eb3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C371740Eb3 {
    public static final int LIZ(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                return 1;
            }
            return 0;
        }
        return 2;
    }
}
