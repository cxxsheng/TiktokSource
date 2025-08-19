package X;

import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E2N, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E2N {
    public static final String LIZ(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "<this>");
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return String.valueOf(motionEvent.getAction());
                    }
                    return "CANCEL";
                }
                return "MOVE";
            }
            return "UP";
        }
        return "DOWN";
    }
}
