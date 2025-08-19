package X;

import Y.AObjectS46S0000000_43;
import Y.AObjectS521S0100000_43;
import android.content.Context;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.170n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210022170n {
    public final FrameLayout LIZ;
    public final C20996216zF LIZIZ;
    public final Context LIZJ;
    public View LIZLLL;
    public final String LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public final void onRoomRootViewTouchEvent(View view, MotionEvent motionEvent) {
        View view2;
        if (view == null || motionEvent == null || (view2 = this.LIZLLL) == null) {
            return;
        }
        view2.getGlobalVisibleRect((Rect) this.LJFF.getValue());
        if (((Rect) this.LJFF.getValue()).contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            ((GestureDetector) this.LJI.getValue()).onTouchEvent(motionEvent);
        }
    }

    public C210022170n(FrameLayout container, C20996216zF renderState, Context context, String selfLinkerID) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(selfLinkerID, "selfLinkerID");
        this.LIZ = container;
        this.LIZIZ = renderState;
        this.LIZJ = context;
        this.LJ = renderState.LIZ;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(365));
        this.LJI = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 234));
    }
}
