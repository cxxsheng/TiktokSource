package X;

import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03q7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1008003q7 {
    public static final void LIZ(final View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.animate().scaleX(1.1f).scaleY(1.1f).setDuration(150L).withEndAction(new Runnable() { // from class: X.03q6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L);
            }
        });
    }
}
