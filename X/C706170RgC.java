package X;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.shortvideo.ar.gesture.StickerGesture;
import com.ss.android.vesdk.VETouchPointer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RgC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C706170RgC extends C706150RgA implements InterfaceC706270RgM {

    /* renamed from: m, reason: collision with root package name */
    public final IEffectController f2087m;
    public final List<StickerGesture> n;
    public boolean o;
    public final List<C706230RgI> p;

    public final void LJIILL() {
        if (((ArrayList) this.p).isEmpty()) {
            return;
        }
        Iterator it = ((ArrayList) this.p).iterator();
        while (it.hasNext()) {
            C706230RgI c706230RgI = (C706230RgI) it.next();
            this.f2087m.LJJLIIIJILLIZJL(c706230RgI.LIZ, c706230RgI.LIZIZ);
        }
        ((ArrayList) this.p).clear();
    }

    @Override // X.C706150RgA, X.AbstractC707580RiT, X.C1FYZ
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        this.o = false;
        super.onScale(scaleGestureDetector);
        return true;
    }

    @Override // X.InterfaceC706270RgM
    public final int LIZIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        List<StickerGesture> list = this.n;
        if (list != null) {
            return C706180RgD.LJFF(type, list);
        }
        return 3000;
    }

    @Override // X.C706150RgA, X.AbstractC707580RiT, X.C1FYZ
    public final boolean onDoubleClick(MotionEvent motionEvent) {
        LJIILL();
        super.onDoubleClick(motionEvent);
        List<StickerGesture> list = this.n;
        if (list == null || !C706180RgD.LIZIZ(list)) {
            return false;
        }
        return true;
    }

    @Override // X.C706150RgA, X.AbstractC707580RiT, X.C1FYZ
    public final boolean onRotation(float f) {
        this.o = false;
        super.onRotation(f);
        List<StickerGesture> list = this.n;
        if (list == null || !C706180RgD.LIZLLL(list)) {
            return false;
        }
        return true;
    }

    @Override // X.C706150RgA, X.AbstractC707580RiT, X.C1FYZ
    public final boolean onRotationEnd(float f) {
        this.o = false;
        super.onRotationEnd(f);
        List<StickerGesture> list = this.n;
        if (list == null || !C706180RgD.LIZLLL(list)) {
            return false;
        }
        return true;
    }

    @Override // X.C706150RgA, X.AbstractC707580RiT, X.C1FYZ
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        LJIILL();
        super.onSingleTapConfirmed(e);
        List<StickerGesture> list = this.n;
        if (list == null || !C706180RgD.LJ(list)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C706170RgC(IEffectController effectController, List list) {
        super(effectController);
        Intrinsics.checkNotNullParameter(effectController, "effectController");
        this.f2087m = effectController;
        this.n = list;
        this.p = new ArrayList();
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean LIZJ(MotionEvent motionEvent, View view) {
        this.o = false;
        List<StickerGesture> list = this.n;
        if (list != null) {
            if (!list.isEmpty()) {
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (StickerGesture stickerGesture : list) {
                        if (Intrinsics.areEqual(stickerGesture.getType(), "long_tap") || Intrinsics.areEqual(stickerGesture.getType(), "all")) {
                            return true;
                        }
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }

    @Override // X.C706150RgA
    public final void LJIILJJIL(VETouchPointer vETouchPointer, int i) {
        if (vETouchPointer.getEvent() == VETouchPointer.TouchEvent.BEGAN) {
            this.o = true;
            List<C706230RgI> list = this.p;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it = ((ArrayList) list).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C706230RgI c706230RgI = (C706230RgI) it.next();
                    if (c706230RgI.LIZ.getPointerId() == i && c706230RgI.LIZ.getEvent() == VETouchPointer.TouchEvent.BEGAN) {
                        ((ArrayList) this.p).clear();
                        break;
                    }
                }
            }
        }
        if (this.o) {
            ((ArrayList) this.p).add(new C706230RgI(vETouchPointer, i));
        } else {
            LJIILL();
            this.f2087m.LJJLIIIJILLIZJL(vETouchPointer, i);
        }
    }

    @Override // X.C706150RgA, X.AbstractC707580RiT, X.C1FYZ
    public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        LJIILL();
        List<StickerGesture> list = this.n;
        if (list != null && C706180RgD.LIZJ(list)) {
            return true;
        }
        return false;
    }

    @Override // X.C706150RgA, X.AbstractC707580RiT, X.C1FYZ
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        this.o = false;
        super.onScroll(motionEvent, e2, f, f2);
        List<StickerGesture> list = this.n;
        if (list == null || !C706180RgD.LIZJ(list)) {
            return false;
        }
        return true;
    }
}
