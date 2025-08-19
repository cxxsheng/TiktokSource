package X;

import android.view.MotionEvent;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03rs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class ViewOnTouchListenerC1018903rs implements View.OnTouchListener {
    public final float a;
    public final long b;
    public final View c;
    public final Function2<View, MotionEvent, Unit> d;

    public /* synthetic */ ViewOnTouchListenerC1018903rs(float f, View view) {
        this(f, 100L, view, null);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        Function2<View, MotionEvent, Unit> function2 = this.d;
        if (function2 != null) {
            function2.invoke(v, event);
        }
        int action = event.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            this.c.animate().scaleX(1.0f).scaleY(1.0f).setDuration(this.b).start();
            return false;
        }
        this.c.animate().scaleX(this.a).scaleY(this.a).setDuration(this.b).start();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewOnTouchListenerC1018903rs(float f, long j, View animateView, Function2<? super View, ? super MotionEvent, Unit> function2) {
        Intrinsics.checkNotNullParameter(animateView, "animateView");
        this.a = f;
        this.b = j;
        this.c = animateView;
        this.d = function2;
    }
}
