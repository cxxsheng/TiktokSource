package X;

import android.view.Choreographer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11m2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19640311m2 {
    public static final void LIZ(final int i, final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (i <= 0) {
            action.invoke();
        } else {
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.11m3
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j) {
                    C19640311m2.LIZ(i - 1, action);
                }
            });
        }
    }
}
