package X;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewConfiguration;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.TemplateGestureListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Shh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732580Shh implements C03V3, InterfaceC2312851FYi {
    public GestureDetectorOnGestureListenerC2312791FYc b;
    public final InterfaceC707600RiV c;
    public boolean e;
    public final int f;
    public boolean g;
    public boolean h;
    public final List<AbstractC707590RiU> a = new ArrayList();
    public float d = 0.0f;

    @Override // X.InterfaceC2312851FYi
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // X.C03V3
    public final void disAttachView() {
        this.b.setOnGestureListener(null);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onPointerDown() {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null) {
                next.getClass();
                if (next instanceof TemplateGestureListener) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onPointerUp() {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null) {
                next.getClass();
                if (next instanceof TemplateGestureListener) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onDown(MotionEvent motionEvent) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
            if (abstractC732600Shj != null && abstractC732600Shj.onDown(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onMove(C1FYK c1fyk) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
            if (abstractC732600Shj != null && abstractC732600Shj.onMove(c1fyk)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMoveEnd(C1FYK c1fyk) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((AbstractC732600Shj) it.next()).onMoveEnd(c1fyk);
        }
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onRotation(float f) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
            if (abstractC732600Shj != null && abstractC732600Shj.onRotation(f)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onRotationBegin(C1FYP c1fyp) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
            if (abstractC732600Shj != null && abstractC732600Shj.onRotationBegin(c1fyp)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onRotationEnd(float f) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
            if (abstractC732600Shj != null && abstractC732600Shj.onRotationEnd(f)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onUp(MotionEvent motionEvent) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
            if (abstractC732600Shj != null && abstractC732600Shj.onUp(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onDoubleClick(MotionEvent motionEvent) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null) {
                next.getClass();
                if (next instanceof C731880SgZ) {
                    return true;
                }
            }
        }
        return this.c.switchFrontRearCamera();
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
            if (abstractC732600Shj != null && abstractC732600Shj.onScale(scaleGestureDetector)) {
                return true;
            }
        }
        InterfaceC707600RiV interfaceC707600RiV = this.c;
        scaleGestureDetector.getScaleFactor();
        if (interfaceC707600RiV.LJ()) {
            return true;
        }
        return this.c.onScale(scaleGestureDetector);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
            if (abstractC732600Shj != null && abstractC732600Shj.onScaleBegin(scaleGestureDetector)) {
                return true;
            }
        }
        return this.c.LIZIZ();
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScaleEnd(float f) {
        this.c.LIZJ();
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
            if (abstractC732600Shj != null && abstractC732600Shj.onScaleEnd(f)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
            if (abstractC732600Shj != null && abstractC732600Shj.onSingleTapConfirmed(motionEvent)) {
                return true;
            }
        }
        return this.c.LJFF(motionEvent);
    }

    @Override // X.InterfaceC2312851FYi
    public void onTouchEvent(MotionEvent motionEvent) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((AbstractC732600Shj) it.next()).onTouchEvent(motionEvent);
        }
        if (!this.h) {
            this.g = false;
        } else {
            this.g = true;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            this.h = false;
        }
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerDown(MotionEvent motionEvent, int[] iArr) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerMove(MotionEvent motionEvent, int[] iArr) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerSingleTapDown(MotionEvent motionEvent, int[] iArr) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerSingleTapUp(MotionEvent motionEvent, int[] iArr) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerUp(MotionEvent motionEvent, int[] iArr) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    public C732580Shh(LifecycleOwner lifecycleOwner, C727180SXp c727180SXp, GestureDetectorOnGestureListenerC2312791FYc gestureDetectorOnGestureListenerC2312791FYc) {
        this.c = c727180SXp;
        if (gestureDetectorOnGestureListenerC2312791FYc instanceof GestureDetectorOnGestureListenerC2312791FYc) {
            this.b = gestureDetectorOnGestureListenerC2312791FYc;
            gestureDetectorOnGestureListenerC2312791FYc.setOnGestureListener(this);
        }
        lifecycleOwner.getLifecycle().addObserver(this);
        this.f = ViewConfiguration.get(C2268221DjV.LIZIZ()).getScaledPagingTouchSlop();
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onMoveBegin(C1FYK c1fyk, float f, float f2) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
            if (abstractC732600Shj != null && abstractC732600Shj.onMoveBegin(c1fyk, f, f2)) {
                return true;
            }
        }
        this.h = true;
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
            if (abstractC732600Shj != null && abstractC732600Shj.onFling(motionEvent, motionEvent2, f, f2)) {
                return true;
            }
        }
        if (this.g) {
            this.g = false;
            if (!this.e && Math.abs(motionEvent.getX() - motionEvent2.getX()) > Math.abs(motionEvent.getY() - motionEvent2.getY())) {
                boolean zS0 = this.c.S0(f, this.d);
                this.d = 0.0f;
                if (zS0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            AbstractC732600Shj abstractC732600Shj = (AbstractC732600Shj) it.next();
            if (abstractC732600Shj != null && abstractC732600Shj.onScroll(motionEvent, motionEvent2, f, f2)) {
                return true;
            }
        }
        int iAbs = (int) Math.abs(motionEvent.getX() - motionEvent2.getX());
        int iAbs2 = (int) Math.abs(motionEvent.getY() - motionEvent2.getY());
        if (iAbs > this.f && iAbs > iAbs2 && !this.e) {
            float width = this.d + (f / this.b.getWidth());
            this.d = width;
            float fMin = Math.min(width, 1.0f);
            this.d = fMin;
            float fMax = Math.max(fMin, -1.0f);
            this.d = fMax;
            return this.c.LJI(fMax);
        }
        return false;
    }
}
