package X;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.Scroller;

/* renamed from: X.0tg2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678710tg2 extends Scroller {
    public boolean LIZ;

    @Override // android.widget.Scroller
    public final boolean computeScrollOffset() {
        if (this.LIZ) {
            this.LIZ = false;
            return !isFinished();
        }
        return super.computeScrollOffset();
    }

    public C1678710tg2(Context context, Interpolator interpolator) {
        super(context, interpolator);
    }
}
