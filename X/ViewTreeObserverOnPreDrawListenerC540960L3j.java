package X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L3j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class ViewTreeObserverOnPreDrawListenerC540960L3j implements ViewTreeObserver.OnPreDrawListener {
    public final View a;
    public final int b;
    public final int c;
    public Integer d;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        Integer num = this.d;
        int width = this.a.getWidth();
        if (num == null || num.intValue() != width) {
            this.d = Integer.valueOf(this.a.getWidth());
            float width2 = (this.a.getWidth() * this.c) / this.b;
            if (Math.abs(width2 - this.a.getHeight()) > 1.0f) {
                this.a.getLayoutParams().height = (int) width2;
                this.a.requestLayout();
            }
        }
        OnPreDrawLancet.cancelCount = 0;
        return true;
    }

    public ViewTreeObserverOnPreDrawListenerC540960L3j(View surfaceView, int i, int i2) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        this.a = surfaceView;
        this.b = i;
        this.c = i2;
    }
}
