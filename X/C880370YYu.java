package X;

import Y.AObjectS492S0100000_10;
import android.app.Activity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YYu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C880370YYu {
    public final Activity LIZ;
    public final Function0<Unit> LIZIZ;
    public final C880380YYv LIZJ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0YYv] */
    public C880370YYu(Activity activity, AObjectS492S0100000_10 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = activity;
        this.LIZIZ = callback;
        this.LIZJ = new Activity.ScreenCaptureCallback() { // from class: X.0YYv
            @Override // android.app.Activity.ScreenCaptureCallback
            public final void onScreenCaptured() {
                this.LIZ.LIZIZ.invoke();
            }
        };
    }
}
