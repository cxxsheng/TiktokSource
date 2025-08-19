package X;

import android.view.Choreographer;
import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Y8s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class ChoreographerFrameCallbackC873590Y8s implements Choreographer.FrameCallback {
    public final Choreographer a;
    public final WeakReference<View> b;
    public final WeakReference<View> c;
    public final long d;
    public long e;

    public final void LIZ() {
        this.e = 0L;
        LIZIZ(0.0f, this.b.get());
        LIZIZ(1.0f, this.c.get());
        this.a.removeFrameCallback(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        View view;
        View view2 = this.b.get();
        if (view2 == null || (view = this.c.get()) == null) {
            return;
        }
        long jCoerceAtMost = RangesKt___RangesKt.coerceAtMost(System.currentTimeMillis() - this.e, this.d);
        float f = (jCoerceAtMost * 1.0f) / this.d;
        LIZIZ(RangesKt___RangesKt.coerceAtLeast(view2.getAlpha(), f), view2);
        LIZIZ(RangesKt___RangesKt.coerceAtMost(view.getAlpha(), 1 - f), view);
        if (jCoerceAtMost < this.d) {
            this.a.postFrameCallback(this);
        }
    }

    public static void LIZIZ(float f, View view) {
        if (view == null) {
            return;
        }
        if (f <= 0.0f) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
        }
        view.setAlpha(f);
    }

    public ChoreographerFrameCallbackC873590Y8s(View playView, View useView) {
        Intrinsics.checkNotNullParameter(playView, "playView");
        Intrinsics.checkNotNullParameter(useView, "useView");
        this.a = Choreographer.getInstance();
        this.b = new WeakReference<>(playView);
        this.c = new WeakReference<>(useView);
        this.d = 100L;
    }
}
