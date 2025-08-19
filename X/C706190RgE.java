package X;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.shortvideo.ar.gesture.StickerGesture;
import com.ss.android.vesdk.VETouchPointer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RgE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C706190RgE extends C706200RgF implements InterfaceC706270RgM {
    public final IEffectController g;
    public final List<StickerGesture> h;
    public boolean i;
    public final List<C706230RgI> j;

    public final void LJIILJJIL() {
        if (((ArrayList) this.j).isEmpty()) {
            return;
        }
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            C706230RgI c706230RgI = (C706230RgI) it.next();
            this.g.LJJLIIIJILLIZJL(c706230RgI.LIZ, c706230RgI.LIZIZ);
        }
        ((ArrayList) this.j).clear();
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        this.i = false;
        return false;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onRotation(float f) {
        this.i = false;
        List<StickerGesture> list = this.h;
        if (list == null || !C706180RgD.LIZLLL(list)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onRotationEnd(float f) {
        this.i = false;
        List<StickerGesture> list = this.h;
        if (list == null || !C706180RgD.LIZLLL(list)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC706270RgM
    public final int LIZIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        List<StickerGesture> list = this.h;
        if (list != null) {
            return C706180RgD.LJFF(type, list);
        }
        return 3000;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onDoubleClick(MotionEvent motionEvent) {
        LJIILJJIL();
        List<StickerGesture> list = this.h;
        if (list == null || !C706180RgD.LIZIZ(list)) {
            return false;
        }
        return true;
    }

    @Override // X.C706200RgF, X.AbstractC707580RiT, X.C1FYZ
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        LJIILJJIL();
        super.onSingleTapConfirmed(e);
        List<StickerGesture> list = this.h;
        if (list == null || !C706180RgD.LJ(list)) {
            return false;
        }
        return true;
    }

    @Override // X.C706200RgF
    public final void LJIILIIL(VETouchPointer vETouchPointer, int i) {
        if (vETouchPointer.getEvent() == VETouchPointer.TouchEvent.BEGAN) {
            this.i = true;
            List<C706230RgI> list = this.j;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it = ((ArrayList) list).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C706230RgI c706230RgI = (C706230RgI) it.next();
                    if (c706230RgI.LIZ.getPointerId() == i && c706230RgI.LIZ.getEvent() == VETouchPointer.TouchEvent.BEGAN) {
                        ((ArrayList) this.j).clear();
                        break;
                    }
                }
            }
        }
        if (this.i) {
            ((ArrayList) this.j).add(new C706230RgI(vETouchPointer, i));
        } else {
            LJIILJJIL();
            this.g.LJJLIIIJILLIZJL(vETouchPointer, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C706190RgE(FragmentActivity context, IEffectController effectController, List list) {
        super(context, effectController);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effectController, "effectController");
        this.g = effectController;
        this.h = list;
        this.j = new ArrayList();
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        LJIILJJIL();
        List<StickerGesture> list = this.h;
        if (list != null && C706180RgD.LIZJ(list)) {
            return true;
        }
        return false;
    }

    @Override // X.C706200RgF, X.AbstractC707580RiT, X.C1FYZ
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        this.i = false;
        super.onScroll(motionEvent, e2, f, f2);
        List<StickerGesture> list = this.h;
        if (list == null || !C706180RgD.LIZJ(list)) {
            return false;
        }
        return true;
    }
}
