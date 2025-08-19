package X;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0Sy2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C742710Sy2 extends AbstractC707590RiU {
    public final /* synthetic */ AbstractC740430SuM a;

    public C742710Sy2(AbstractC740430SuM abstractC740430SuM) {
        this.a = abstractC740430SuM;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public boolean onDown(MotionEvent motionEvent) {
        AbstractC740430SuM abstractC740430SuM = this.a;
        abstractC740430SuM.q = false;
        if (!abstractC740430SuM.c) {
            return false;
        }
        Iterator it = ((ArrayList) abstractC740430SuM.j).iterator();
        while (it.hasNext()) {
            C742870SyI c742870SyI = (C742870SyI) it.next();
            if (c742870SyI != null && c742870SyI.LJIIL(motionEvent)) {
                this.a.getClass();
                return true;
            }
        }
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public boolean onMove(C1FYK c1fyk) {
        AbstractC740430SuM abstractC740430SuM = this.a;
        if (!abstractC740430SuM.c) {
            return false;
        }
        Iterator it = ((ArrayList) abstractC740430SuM.j).iterator();
        while (it.hasNext()) {
            C742870SyI c742870SyI = (C742870SyI) it.next();
            if (c742870SyI != null && (c742870SyI.LJIILJJIL(c1fyk) || c742870SyI.r)) {
                this.a.getClass();
                return true;
            }
        }
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public boolean onRotation(float f) {
        AbstractC740430SuM abstractC740430SuM = this.a;
        if (!abstractC740430SuM.c) {
            return false;
        }
        Iterator it = ((ArrayList) abstractC740430SuM.j).iterator();
        while (it.hasNext()) {
            C742870SyI c742870SyI = (C742870SyI) it.next();
            if (c742870SyI != null && (c742870SyI.LJIILL(f) || c742870SyI.r)) {
                this.a.getClass();
                return true;
            }
        }
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public boolean onRotationBegin(C1FYP c1fyp) {
        AbstractC740430SuM abstractC740430SuM = this.a;
        if (!abstractC740430SuM.c) {
            return false;
        }
        Iterator it = ((ArrayList) abstractC740430SuM.j).iterator();
        while (it.hasNext()) {
            C742870SyI c742870SyI = (C742870SyI) it.next();
            if (c742870SyI != null && (c742870SyI.LJIILLIIL(c1fyp) || c742870SyI.r)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        AbstractC740430SuM abstractC740430SuM = this.a;
        if (!abstractC740430SuM.c) {
            return false;
        }
        Iterator it = ((ArrayList) abstractC740430SuM.j).iterator();
        while (it.hasNext()) {
            C742870SyI c742870SyI = (C742870SyI) it.next();
            if (c742870SyI != null && (c742870SyI.LJIIZILJ(scaleGestureDetector) || c742870SyI.r)) {
                this.a.getClass();
                return true;
            }
        }
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        AbstractC740430SuM abstractC740430SuM = this.a;
        if (!abstractC740430SuM.c) {
            return false;
        }
        Iterator it = ((ArrayList) abstractC740430SuM.j).iterator();
        while (it.hasNext()) {
            C742870SyI c742870SyI = (C742870SyI) it.next();
            if (c742870SyI != null && (c742870SyI.LJIJ(scaleGestureDetector) || c742870SyI.r)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        AbstractC740430SuM abstractC740430SuM = this.a;
        if (!abstractC740430SuM.c) {
            return false;
        }
        Iterator it = ((ArrayList) abstractC740430SuM.j).iterator();
        while (it.hasNext()) {
            C742870SyI c742870SyI = (C742870SyI) it.next();
            if (c742870SyI != null && c742870SyI.LJIJJ()) {
                return true;
            }
        }
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public boolean onUp(MotionEvent motionEvent) {
        AbstractC740430SuM abstractC740430SuM = this.a;
        if (!abstractC740430SuM.c) {
            return false;
        }
        Iterator it = ((ArrayList) abstractC740430SuM.j).iterator();
        while (it.hasNext()) {
            C742870SyI c742870SyI = (C742870SyI) it.next();
            if (c742870SyI != null && c742870SyI.LJIJJLI(motionEvent)) {
                return true;
            }
        }
        C0SEV c0sev = this.a.d;
        if (c0sev != null) {
            c0sev.hide();
        }
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public boolean onMoveBegin(C1FYK c1fyk, float f, float f2) {
        AbstractC740430SuM abstractC740430SuM = this.a;
        if (!abstractC740430SuM.c) {
            return false;
        }
        Iterator it = ((ArrayList) abstractC740430SuM.j).iterator();
        while (it.hasNext()) {
            C742870SyI c742870SyI = (C742870SyI) it.next();
            if (c742870SyI != null && (c742870SyI.LJFF() || c742870SyI.r)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        AbstractC740430SuM abstractC740430SuM = this.a;
        if (!abstractC740430SuM.c) {
            return false;
        }
        Iterator it = ((ArrayList) abstractC740430SuM.j).iterator();
        while (it.hasNext()) {
            C742870SyI c742870SyI = (C742870SyI) it.next();
            if (c742870SyI != null && c742870SyI.LJIILIIL()) {
                return true;
            }
        }
        AbstractC740430SuM abstractC740430SuM2 = this.a;
        if (!abstractC740430SuM2.q) {
            return false;
        }
        abstractC740430SuM2.q = false;
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        AbstractC740430SuM abstractC740430SuM = this.a;
        if (!abstractC740430SuM.c) {
            return false;
        }
        Iterator it = ((ArrayList) abstractC740430SuM.j).iterator();
        while (it.hasNext()) {
            C742870SyI c742870SyI = (C742870SyI) it.next();
            if (c742870SyI != null && c742870SyI.LJIJI()) {
                return true;
            }
        }
        return false;
    }
}
