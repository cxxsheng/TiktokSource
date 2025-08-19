package X;

import android.view.MotionEvent;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.ScrollMode;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HWr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2363381HWr implements InterfaceC2363391HWs {
    public final List<InterfaceC2363391HWs> a = new ArrayList();

    @Override // X.InterfaceC2363391HWs
    public final void LIZIZ() {
        Iterator<InterfaceC2363391HWs> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // X.InterfaceC2363391HWs
    public final void LIZJ() {
        Iterator<InterfaceC2363391HWs> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }

    @Override // X.InterfaceC2363391HWs
    public final void LJJIZ(ScrollMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC2363391HWs) it.next()).LJJIZ(mode);
        }
    }

    @Override // X.InterfaceC2363391HWs
    public final void LJJLJ(MotionEvent motionEvent) {
        Iterator<InterfaceC2363391HWs> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJJLJ(motionEvent);
        }
    }

    @Override // X.InterfaceC2363391HWs
    public final void LJLJJL(ScrollMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Iterator<InterfaceC2363391HWs> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJLJJL(mode);
        }
    }

    @Override // X.InterfaceC2363391HWs
    public final void LLIIZ(MotionEvent motionEvent) {
        Iterator<InterfaceC2363391HWs> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LLIIZ(motionEvent);
        }
    }

    @Override // X.InterfaceC2363391HWs
    public final void LLILLL(C09F6 scaleParams) {
        Intrinsics.checkNotNullParameter(scaleParams, "scaleParams");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC2363391HWs) it.next()).LLILLL(scaleParams);
        }
    }

    @Override // X.InterfaceC2363391HWs
    public final void onLongPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Iterator<InterfaceC2363391HWs> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onLongPress(e);
        }
    }

    @Override // X.InterfaceC2363391HWs
    public void onTouchEvent(MotionEvent motionEvent) {
        Iterator<InterfaceC2363391HWs> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onTouchEvent(motionEvent);
        }
    }

    @Override // X.InterfaceC2363391HWs
    public final void onUp(MotionEvent motionEvent) {
        Iterator<InterfaceC2363391HWs> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onUp(motionEvent);
        }
    }

    @Override // X.InterfaceC2363391HWs
    public final void LLJJIJIIJIL(MotionEvent motionEvent, TouchSide touchSide) {
        Intrinsics.checkNotNullParameter(touchSide, "touchSide");
        Iterator<InterfaceC2363391HWs> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LLJJIJIIJIL(motionEvent, touchSide);
        }
    }

    @Override // X.InterfaceC2363391HWs
    public final void LJJIJIIJI(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC2363391HWs) it.next()).LJJIJIIJI(motionEvent, motionEvent2, f);
        }
    }

    @Override // X.InterfaceC2363391HWs
    public final void LJJL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC2363391HWs) it.next()).LJJL(motionEvent, motionEvent2, f);
        }
    }

    @Override // X.InterfaceC2363391HWs
    public final void LLILIL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC2363391HWs) it.next()).LLILIL(motionEvent, motionEvent2, f);
        }
    }

    @Override // X.InterfaceC2363391HWs
    public final void LJJLL(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC2363391HWs) it.next()).LJJLL(motionEvent, motionEvent2, f, f2);
        }
    }
}
