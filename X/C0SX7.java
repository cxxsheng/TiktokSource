package X;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SX7, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SX7 implements InterfaceC2312851FYi {
    public final View a;
    public final Function0<Boolean> b;
    public final Function0<Boolean> c;
    public boolean d;

    @Override // X.InterfaceC2312851FYi
    public final boolean onDoubleClick(MotionEvent motionEvent) {
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onMove(C1FYK c1fyk) {
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onMoveBegin(C1FYK c1fyk, float f, float f2) {
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMoveEnd(C1FYK c1fyk) {
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerDown(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerMove(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerSingleTapDown(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerSingleTapUp(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerUp(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onPointerDown() {
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onPointerUp() {
        this.d = false;
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onRotation(float f) {
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onRotationBegin(C1FYP c1fyp) {
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onRotationEnd(float f) {
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScaleEnd(float f) {
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onSingleTapUp(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onDown(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.d = true;
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!this.b.invoke().booleanValue()) {
            return false;
        }
        return this.c.invoke().booleanValue();
    }

    @Override // X.InterfaceC2312851FYi
    public void onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 1) {
            try {
                this.a.dispatchTouchEvent(event);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ges.vie15", "otoe", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIZ(C1776250wDM.LIZIZ, e);
            }
            this.d = false;
            return;
        }
        if (this.d) {
            try {
                this.a.dispatchTouchEvent(event);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ges.vie15", "otoe", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIZ(C1776250wDM.LIZIZ, e2);
            }
        }
    }

    public C0SX7(ViewPager contentView, Function0 canTouchViewPager, Function0 onSingleTapConfirmed) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(canTouchViewPager, "canTouchViewPager");
        Intrinsics.checkNotNullParameter(onSingleTapConfirmed, "onSingleTapConfirmed");
        this.a = contentView;
        this.b = canTouchViewPager;
        this.c = onSingleTapConfirmed;
    }
}
