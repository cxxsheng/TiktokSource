package X;

import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0673, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0673 {
    public final Function2<? super Float, ? super Float, Unit> LIZ;

    public AnonymousClass0673(Function2<? super Float, ? super Float, Unit> triggerOtherClickCallback) {
        Intrinsics.checkNotNullParameter(triggerOtherClickCallback, "triggerOtherClickCallback");
        this.LIZ = triggerOtherClickCallback;
    }

    public final void onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 1) {
            this.LIZ.invoke(Float.valueOf(event.getX()), Float.valueOf(event.getY()));
        }
    }
}
