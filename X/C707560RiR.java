package X;

import Y.ARunnableS352S0100000_16;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.creativex.recorder.gesture.api.VideoRecordGestureLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0RiR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C707560RiR implements C1FYZ, InterfaceC707620RiX, ByteXGenericLifecycleObserver {
    public VideoRecordGestureLayout e;
    public final InterfaceC707600RiV f;
    public final int h;
    public C694510R5y<C0RCG> j;
    public boolean a = true;
    public final List<AbstractC707570RiS> b = new ArrayList();
    public final List<InterfaceC707620RiX> c = new ArrayList();
    public final Map<Integer, Integer> d = new ConcurrentHashMap();
    public float g = 0.0f;
    public boolean i = true;
    public final List<String> k = new ArrayList();

    public void LJIILLIIL(AbstractC707570RiS abstractC707570RiS, int i, int i2) {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            disAttachView();
        }
    }

    public float LJFF() {
        return this.g;
    }

    public List<AbstractC707570RiS> LJII() {
        return this.b;
    }

    public List<AbstractC707570RiS> LJIIIIZZ() {
        return this.b;
    }

    public List<AbstractC707570RiS> LJIIJ() {
        return this.b;
    }

    public List<AbstractC707570RiS> LJIIJJI() {
        return this.b;
    }

    public List<AbstractC707570RiS> LJIIL() {
        return this.b;
    }

    @Override // X.C1FYZ
    public C0RCS scene() {
        return new C0RCS() { // from class: X.0RMF
        };
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void disAttachView() {
        this.e.setOnGestureListener(null);
        this.e.setOnInterceptListener(null);
    }

    @Override // X.C1FYZ
    public boolean onPointerDown() {
        if (!this.a) {
            return false;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AbstractC707580RiT abstractC707580RiT = (AbstractC707580RiT) it.next();
            if (abstractC707580RiT != null && abstractC707580RiT.onPointerDown()) {
                return true;
            }
        }
        return false;
    }

    @Override // X.C1FYZ
    public boolean onPointerUp() {
        if (!this.a) {
            return false;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AbstractC707580RiT abstractC707580RiT = (AbstractC707580RiT) it.next();
            if (abstractC707580RiT != null && abstractC707580RiT.onPointerUp()) {
                return true;
            }
        }
        return false;
    }

    public void LJIIZILJ(float f) {
        this.g = f;
    }

    public void LJIJ(boolean z) {
        this.a = z;
    }

    public void LJIJI(C694510R5y<C0RCG> c694510R5y) {
        this.j = c694510R5y;
    }

    public void LJIILL(AbstractC707570RiS abstractC707570RiS) {
        LJIILJJIL(1, abstractC707570RiS);
    }

    public void LJIJJ(InterfaceC707620RiX interfaceC707620RiX) {
        ((ArrayList) this.c).add(interfaceC707620RiX);
    }

    public void LIZIZ(View view) {
        if (view instanceof VideoRecordGestureLayout) {
            VideoRecordGestureLayout videoRecordGestureLayout = (VideoRecordGestureLayout) view;
            this.e = videoRecordGestureLayout;
            videoRecordGestureLayout.setOnGestureListener(this);
            this.e.setOnInterceptListener(this);
        }
    }

    public AbstractC707570RiS LJ(int i) {
        Integer num = (Integer) ((ConcurrentHashMap) this.d).get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (AbstractC707570RiS) ((ArrayList) this.b).get(num.intValue());
    }

    public boolean LJIILIIL(int i) {
        Integer num = (Integer) ((ConcurrentHashMap) this.d).get(Integer.valueOf(i));
        if (num == null) {
            return false;
        }
        ((ArrayList) this.b).set(num.intValue(), new C0RCT());
        return true;
    }

    @Override // X.C1FYZ
    public boolean onDown(MotionEvent motionEvent) {
        if (!this.a) {
            return false;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AbstractC707580RiT abstractC707580RiT = (AbstractC707580RiT) it.next();
            if (abstractC707580RiT != null && abstractC707580RiT.onDown(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.C1FYZ
    public boolean onMove(C1FYK c1fyk) {
        if (!this.a) {
            return false;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AbstractC707580RiT abstractC707580RiT = (AbstractC707580RiT) it.next();
            if (abstractC707580RiT != null && abstractC707580RiT.onMove(c1fyk)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.C1FYZ
    public void onMoveEnd(C1FYK c1fyk) {
        if (!this.a) {
            return;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AbstractC707580RiT abstractC707580RiT = (AbstractC707580RiT) it.next();
            if (abstractC707580RiT != null) {
                abstractC707580RiT.onMoveEnd(c1fyk);
            }
        }
    }

    @Override // X.C1FYZ
    public boolean onRotation(float f) {
        if (!this.a) {
            return false;
        }
        for (AbstractC707570RiS abstractC707570RiS : LJIIJ()) {
            if (abstractC707570RiS != null && abstractC707570RiS.onRotation(f)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.C1FYZ
    public boolean onRotationBegin(C1FYP c1fyp) {
        if (!this.a) {
            return false;
        }
        for (AbstractC707570RiS abstractC707570RiS : LJIIJ()) {
            if (abstractC707570RiS != null && abstractC707570RiS.onRotationBegin(c1fyp)) {
                LIZLLL("rotation", abstractC707570RiS.scene().LIZ);
                return true;
            }
        }
        return false;
    }

    @Override // X.C1FYZ
    public boolean onRotationEnd(float f) {
        if (!this.a) {
            return false;
        }
        for (AbstractC707570RiS abstractC707570RiS : LJIIJ()) {
            if (abstractC707570RiS != null && abstractC707570RiS.onRotationEnd(f)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.C1FYZ
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        if (!this.a) {
            return false;
        }
        for (AbstractC707570RiS abstractC707570RiS : LJIIJJI()) {
            if (abstractC707570RiS != null && abstractC707570RiS.onScale(scaleGestureDetector)) {
                return true;
            }
        }
        InterfaceC707600RiV interfaceC707600RiV = this.f;
        if (interfaceC707600RiV != null) {
            scaleGestureDetector.getScaleFactor();
            if (interfaceC707600RiV.LJ()) {
                return true;
            }
        }
        InterfaceC707600RiV interfaceC707600RiV2 = this.f;
        if (interfaceC707600RiV2 == null) {
            return false;
        }
        return interfaceC707600RiV2.onScale(scaleGestureDetector);
    }

    @Override // X.C1FYZ
    public boolean onScaleEnd(float f) {
        if (!this.a) {
            return false;
        }
        InterfaceC707600RiV interfaceC707600RiV = this.f;
        if (interfaceC707600RiV != null) {
            interfaceC707600RiV.LIZJ();
        }
        for (AbstractC707570RiS abstractC707570RiS : LJIIJJI()) {
            if (abstractC707570RiS != null && abstractC707570RiS.onScaleEnd(f)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.C1FYZ
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        if (!this.a) {
            return false;
        }
        for (AbstractC707570RiS abstractC707570RiS : LJIIL()) {
            if (abstractC707570RiS != null && abstractC707570RiS.onSingleTapUp(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.C1FYZ
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a) {
            return false;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AbstractC707570RiS abstractC707570RiS = (AbstractC707570RiS) it.next();
            if (abstractC707570RiS != null) {
                abstractC707570RiS.onTouchEvent(motionEvent);
            }
        }
        return false;
    }

    @Override // X.C1FYZ
    public boolean onUp(MotionEvent motionEvent) {
        if (!this.a) {
            return false;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AbstractC707580RiT abstractC707580RiT = (AbstractC707580RiT) it.next();
            if (abstractC707580RiT != null && abstractC707580RiT.onUp(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.C1FYZ
    public boolean onDoubleClick(MotionEvent motionEvent) {
        if ((!this.a) || !this.i) {
            return false;
        }
        this.i = false;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "DefaultGesturePresenter_onDoubleClick");
        transmitHandler.postDelayed(new ARunnableS352S0100000_16(this, 0), 300L);
        for (AbstractC707570RiS abstractC707570RiS : LJII()) {
            if (abstractC707570RiS != null && abstractC707570RiS.onDoubleClick(motionEvent)) {
                LIZLLL("double_tap", abstractC707570RiS.scene().LIZ);
                return true;
            }
        }
        InterfaceC707600RiV interfaceC707600RiV = this.f;
        if (interfaceC707600RiV != null && interfaceC707600RiV.switchFrontRearCamera()) {
            LIZLLL("double_tap", "camera_old");
            return true;
        }
        return false;
    }

    @Override // X.C1FYZ
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        if (!this.a) {
            return false;
        }
        for (AbstractC707570RiS abstractC707570RiS : LJIIJJI()) {
            if (abstractC707570RiS != null && abstractC707570RiS.onScaleBegin(scaleGestureDetector)) {
                LIZLLL("scale", abstractC707570RiS.scene().LIZ);
                return true;
            }
        }
        InterfaceC707600RiV interfaceC707600RiV = this.f;
        if (interfaceC707600RiV == null) {
            return false;
        }
        boolean zLIZIZ = interfaceC707600RiV.LIZIZ();
        if (zLIZIZ) {
            LIZLLL("scale", "camera_old");
        }
        return zLIZIZ;
    }

    @Override // X.C1FYZ
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        if (!this.a) {
            return false;
        }
        for (AbstractC707570RiS abstractC707570RiS : LJIIL()) {
            if (abstractC707570RiS != null && abstractC707570RiS.onSingleTapConfirmed(motionEvent)) {
                LIZLLL("single_tap", abstractC707570RiS.scene().LIZ);
                return true;
            }
        }
        InterfaceC707600RiV interfaceC707600RiV = this.f;
        if (interfaceC707600RiV != null && interfaceC707600RiV.LJFF(motionEvent)) {
            LIZLLL("single_tap", "camera_old");
            return true;
        }
        return false;
    }

    @Override // X.C1FYZ
    public boolean LIZJ(MotionEvent motionEvent, View view) {
        if (!this.a) {
            return false;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AbstractC707580RiT abstractC707580RiT = (AbstractC707580RiT) it.next();
            if (abstractC707580RiT != null) {
                abstractC707580RiT.LIZJ(motionEvent, view);
            }
        }
        return false;
    }

    public void LIZLLL(String str, String str2) {
        if (this.j == null) {
            return;
        }
        List<String> list = this.k;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        if (((ArrayList) list).contains(StringBuilderCache.release(sb))) {
            return;
        }
        List<String> list2 = this.k;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(str2);
        ((ArrayList) list2).add(StringBuilderCache.release(sb2));
        this.j.LJI(new C0RCG(str, str2));
    }

    public void LJIIIZ(MotionEvent motionEvent, int[] iArr) {
        if (!this.a) {
            return;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AbstractC707570RiS abstractC707570RiS = (AbstractC707570RiS) it.next();
            if (abstractC707570RiS != null) {
                abstractC707570RiS.LJIIIIZZ(motionEvent, iArr);
            }
        }
    }

    public void LJIILJJIL(int i, AbstractC707570RiS abstractC707570RiS) {
        Integer num = (Integer) ((ConcurrentHashMap) this.d).get(Integer.valueOf(i));
        if (num != null) {
            ((ArrayList) this.b).set(num.intValue(), abstractC707570RiS);
        } else {
            ((ArrayList) this.b).add(abstractC707570RiS);
            ((ConcurrentHashMap) this.d).put(Integer.valueOf(i), Integer.valueOf(((ArrayList) this.b).size() - 1));
        }
    }

    @Override // X.C1FYZ
    public void onMultiPointerDown(MotionEvent motionEvent, int[] iArr) {
        if (!this.a) {
            return;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AbstractC707570RiS abstractC707570RiS = (AbstractC707570RiS) it.next();
            if (abstractC707570RiS != null) {
                abstractC707570RiS.onMultiPointerDown(motionEvent, iArr);
            }
        }
    }

    @Override // X.C1FYZ
    public void onMultiPointerMove(MotionEvent motionEvent, int[] iArr) {
        if (!this.a) {
            return;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AbstractC707570RiS abstractC707570RiS = (AbstractC707570RiS) it.next();
            if (abstractC707570RiS != null) {
                abstractC707570RiS.onMultiPointerMove(motionEvent, iArr);
            }
        }
    }

    @Override // X.C1FYZ
    public void onMultiPointerSingleTapDown(MotionEvent motionEvent, int[] iArr) {
        if (!this.a) {
            return;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AbstractC707570RiS abstractC707570RiS = (AbstractC707570RiS) it.next();
            if (abstractC707570RiS != null) {
                abstractC707570RiS.onMultiPointerSingleTapDown(motionEvent, iArr);
            }
        }
    }

    @Override // X.C1FYZ
    public void onMultiPointerUp(MotionEvent motionEvent, int[] iArr) {
        if (!this.a) {
            return;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AbstractC707570RiS abstractC707570RiS = (AbstractC707570RiS) it.next();
            if (abstractC707570RiS != null) {
                abstractC707570RiS.onMultiPointerUp(motionEvent, iArr);
            }
        }
    }

    public synchronized void LJIJJLI(int i, AbstractC707570RiS abstractC707570RiS) {
        Integer num = (Integer) ((ConcurrentHashMap) this.d).get(Integer.valueOf(i));
        if (num != null) {
            ((ArrayList) this.b).set(num.intValue(), abstractC707570RiS);
        } else {
            ((ArrayList) this.b).add(0, abstractC707570RiS);
            for (Map.Entry entry : ((ConcurrentHashMap) this.d).entrySet()) {
                ((ConcurrentHashMap) this.d).put((Integer) entry.getKey(), Integer.valueOf(((Integer) entry.getValue()).intValue() + 1));
            }
            ((ConcurrentHashMap) this.d).put(Integer.valueOf(i), 0);
        }
    }

    @Override // X.InterfaceC707620RiX
    public boolean LIZ(MotionEvent motionEvent, float f, float f2) {
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            if (((InterfaceC707620RiX) it.next()).LIZ(motionEvent, f, f2)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.C1FYZ
    public boolean onMoveBegin(C1FYK c1fyk, float f, float f2) {
        if (!this.a) {
            return false;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AbstractC707580RiT abstractC707580RiT = (AbstractC707580RiT) it.next();
            if (abstractC707580RiT != null && abstractC707580RiT.onMoveBegin(c1fyk, f, f2)) {
                return true;
            }
        }
        return false;
    }

    public final void LJI(MotionEvent motionEvent, MotionEvent motionEvent2, String str) {
        if (motionEvent != null && motionEvent2 != null) {
            if (Math.abs(motionEvent.getX() - motionEvent2.getX()) > Math.abs(motionEvent.getY() - motionEvent2.getY())) {
                if (motionEvent2.getX() > motionEvent.getX()) {
                    LIZLLL("swipe_drag_mix_right", str);
                    return;
                } else {
                    LIZLLL("swipe_drag_mix_left", str);
                    return;
                }
            }
            if (motionEvent2.getY() > motionEvent.getY()) {
                LIZLLL("swipe_drag_mix_down", str);
            } else {
                LIZLLL("swipe_drag_mix_up", str);
            }
        }
    }

    public C707560RiR(Context context, LifecycleOwner lifecycleOwner, InterfaceC707600RiV interfaceC707600RiV, View view) {
        this.f = interfaceC707600RiV;
        LIZIZ(view);
        lifecycleOwner.getLifecycle().addObserver(this);
        this.h = ViewConfiguration.get(context).getScaledPagingTouchSlop();
    }

    @Override // X.C1FYZ
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        AbstractC707580RiT abstractC707580RiT;
        boolean z = true;
        if (!this.a) {
            return false;
        }
        if (((ConcurrentHashMap) this.d).get(13) != null) {
            abstractC707580RiT = (AbstractC707580RiT) ((ArrayList) this.b).get(((Integer) ((ConcurrentHashMap) this.d).get(13)).intValue());
            if (abstractC707580RiT != null && abstractC707580RiT.onFling(motionEvent, motionEvent2, f, f2)) {
                LJI(motionEvent, motionEvent2, abstractC707580RiT.scene().LIZ);
                return true;
            }
        } else {
            abstractC707580RiT = null;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AbstractC707580RiT abstractC707580RiT2 = (AbstractC707580RiT) it.next();
            if (abstractC707580RiT == null || abstractC707580RiT2 != abstractC707580RiT) {
                if (abstractC707580RiT2 != null && abstractC707580RiT2.onFling(motionEvent, motionEvent2, f, f2)) {
                    LJI(motionEvent, motionEvent2, abstractC707580RiT2.scene().LIZ);
                    return true;
                }
            }
        }
        if (motionEvent == null || motionEvent2 == null || Math.abs(motionEvent.getX() - motionEvent2.getX()) <= Math.abs(motionEvent.getY() - motionEvent2.getY())) {
            return false;
        }
        InterfaceC707600RiV interfaceC707600RiV = this.f;
        if (interfaceC707600RiV == null || !interfaceC707600RiV.S0(f, this.g)) {
            z = false;
        }
        this.g = 0.0f;
        LJI(motionEvent, motionEvent2, "camera_old");
        return z;
    }

    @Override // X.C1FYZ
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        InterfaceC707600RiV interfaceC707600RiV;
        if (!this.a) {
            return false;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AbstractC707580RiT abstractC707580RiT = (AbstractC707580RiT) it.next();
            if (abstractC707580RiT != null && abstractC707580RiT.onScroll(motionEvent, motionEvent2, f, f2)) {
                return true;
            }
        }
        int iAbs = (int) Math.abs(motionEvent.getX() - motionEvent2.getX());
        int iAbs2 = (int) Math.abs(motionEvent.getY() - motionEvent2.getY());
        if (iAbs > this.h && iAbs > iAbs2) {
            float width = this.g + (f / this.e.getWidth());
            this.g = width;
            float fMin = Math.min(width, 1.0f);
            this.g = fMin;
            float fMax = Math.max(fMin, -1.0f);
            this.g = fMax;
            InterfaceC707600RiV interfaceC707600RiV2 = this.f;
            if (interfaceC707600RiV2 != null && interfaceC707600RiV2.LJI(fMax)) {
                return true;
            }
            return false;
        }
        if (iAbs < iAbs2 && (interfaceC707600RiV = this.f) != null && interfaceC707600RiV.setExposureSeekBarProgress(f2)) {
            return true;
        }
        return false;
    }
}
