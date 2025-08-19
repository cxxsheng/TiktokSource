package com.bytedance.android.live.effect.gesture;

import X.C1431860nFt;
import X.C1435400nLb;
import X.C1449310ni2;
import X.C1449380ni9;
import X.InterfaceC15845062e;
import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import androidx.core.view.GestureDetectorCompat;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes25.dex */
public final class EffectGestureDetectorV2 implements InterfaceC15845062e, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, ScaleGestureDetector.OnScaleGestureListener {
    public final LiveEffectContextFactoryDelegate$Type a;
    public final GestureDetectorCompat b;
    public final ScaleGestureDetector c;
    public boolean d;
    public int e;
    public int f;
    public int g;
    public int h;
    public float i = 1.0f;
    public Type j = Type.BEF_GESTURE_TYPE_PAN;

    public enum Type {
        BEF_GESTURE_TYPE_UNKNOWN,
        BEF_GESTURE_TYPE_TAP,
        BEF_GESTURE_TYPE_PAN,
        BEF_GESTURE_TYPE_ROTATE,
        BEF_GESTURE_TYPE_SCALE,
        BEF_GESTURE_TYPE_LONG_PRESS
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return true;
    }

    @Override // X.InterfaceC15845062e
    public final boolean LIZIZ() {
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = this.a;
        List<String> list = LiveEffectContext.LJII;
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ();
        if (iLiveEffectComposerManagerLIZ != null) {
            boolean zLJ = LJ(iLiveEffectComposerManagerLIZ.getCurrentSticker(C1431860nFt.LIZJ));
            if (!zLJ) {
                return LJ(iLiveEffectComposerManagerLIZ.getCurrentSticker("livegame"));
            }
            return zLJ;
        }
        return false;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        this.i = 1.0f;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        LJFF(208, LIZLLL(motionEvent, false));
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        LJFF(201, LIZLLL(motionEvent, true));
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        this.j = Type.BEF_GESTURE_TYPE_LONG_PRESS;
        LJFF(204, LIZLLL(motionEvent, false));
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        this.j = Type.BEF_GESTURE_TYPE_TAP;
        LJFF(206, LIZLLL(motionEvent, false));
        return false;
    }

    public static boolean LJ(List list) {
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List<String> types = ((Sticker) it.next()).getTypes();
                if (types != null && types.size() > 0) {
                    return types.contains("TouchGes");
                }
            }
            return false;
        }
        return false;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        this.j = Type.BEF_GESTURE_TYPE_SCALE;
        float scaleFactor = scaleGestureDetector.getScaleFactor() / this.i;
        C1449310ni2 c1449310ni2 = new C1449310ni2();
        c1449310ni2.LJI = scaleFactor;
        c1449310ni2.LJFF = 3.0f;
        LJFF(205, c1449310ni2);
        this.i = scaleGestureDetector.getScaleFactor();
        return false;
    }

    @Override // X.InterfaceC15845062e
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!LIZIZ()) {
            return false;
        }
        if ((motionEvent.getAction() & 255) == 2) {
            for (int i = 0; i < motionEvent.getPointerCount(); i++) {
                RxBus.LIZJ().LIZ(new C1449380ni9(207, LIZJ(motionEvent.getPointerId(i), motionEvent)));
            }
        } else {
            RxBus.LIZJ().LIZ(new C1449380ni9(207, LIZJ(motionEvent.getPointerId(motionEvent.getActionIndex()), motionEvent)));
        }
        int action = motionEvent.getAction() & 255;
        this.c.onTouchEvent(motionEvent);
        if (action == 0) {
            this.d = false;
        }
        if (motionEvent.getPointerCount() > 1) {
            this.d = true;
        }
        if (!this.d) {
            this.b.onTouchEvent(motionEvent);
        }
        if (action == 1) {
            LJFF(202, LIZLLL(motionEvent, true));
        }
        return true;
    }

    public static void LJFF(int i, C1449310ni2 c1449310ni2) {
        RxBus.LIZJ().LIZ(new C1449380ni9(i, c1449310ni2));
    }

    public final C1449310ni2 LIZLLL(MotionEvent motionEvent, boolean z) {
        Type type;
        C1449310ni2 c1449310ni2 = new C1449310ni2();
        c1449310ni2.LIZIZ = motionEvent.getX() / this.e;
        c1449310ni2.LIZJ = motionEvent.getY() / this.f;
        if (z && (type = this.j) != null) {
            c1449310ni2.LIZ = type.ordinal();
        }
        return c1449310ni2;
    }

    public EffectGestureDetectorV2(Context context, LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type) {
        this.a = liveEffectContextFactoryDelegate$Type;
        this.e = context.getApplicationContext().getResources().getDisplayMetrics().widthPixels;
        this.f = context.getApplicationContext().getResources().getDisplayMetrics().heightPixels;
        GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(context, this);
        this.b = gestureDetectorCompat;
        gestureDetectorCompat.setIsLongpressEnabled(false);
        gestureDetectorCompat.setOnDoubleTapListener(this);
        this.c = new ScaleGestureDetector(context, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1449310ni2 LIZJ(long r7, android.view.MotionEvent r9) {
        /*
            r6 = this;
            X.0ni2 r2 = new X.0ni2
            r2.<init>()
            r2.LJII = r7
            int r0 = r6.h
            r3 = 10
            if (r0 <= r3) goto L9b
            int r0 = (int) r7
            int r0 = r9.findPointerIndex(r0)
            float r1 = r9.getX(r0)
            int r0 = r6.h
            float r0 = (float) r0
            float r1 = r1 - r0
        L1a:
            int r0 = r6.e
            float r0 = (float) r0
            float r1 = r1 / r0
            r2.LIZIZ = r1
            int r0 = r6.g
            if (r0 <= r3) goto L91
            int r0 = (int) r7
            int r0 = r9.findPointerIndex(r0)
            float r5 = r9.getY(r0)
            int r0 = r6.g
            float r0 = (float) r0
            float r5 = r5 - r0
        L31:
            int r0 = r6.f
            float r0 = (float) r0
            float r5 = r5 / r0
            r2.LIZJ = r5
            float r4 = r2.LIZIZ
            r3 = 0
            int r0 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 <= 0) goto L8f
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 < 0) goto L46
            r4 = 1065353216(0x3f800000, float:1.0)
        L46:
            r2.LIZIZ = r4
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 <= 0) goto L8d
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 < 0) goto L52
            r5 = 1065353216(0x3f800000, float:1.0)
        L52:
            r2.LIZJ = r5
            int r0 = (int) r7
            int r0 = r9.findPointerIndex(r0)
            float r0 = r9.getPressure(r0)
            r2.LJIIIIZZ = r0
            r0 = 1106247680(0x41f00000, float:30.0)
            r2.LJIIIZ = r0
            int r4 = r9.getActionMasked()
            if (r4 == 0) goto L89
            r3 = 3
            r1 = 1
            if (r4 == r1) goto L86
            r0 = 2
            if (r4 == r0) goto L83
            if (r4 == r3) goto L7f
            r0 = 5
            if (r4 == r0) goto L89
            r0 = 6
            if (r4 == r0) goto L86
        L78:
            int r0 = r9.getPointerCount()
            r2.LJIIJJI = r0
            return r2
        L7f:
            r0 = 4
            r2.LJIIJ = r0
            goto L78
        L83:
            r2.LJIIJ = r1
            goto L78
        L86:
            r2.LJIIJ = r3
            goto L78
        L89:
            r0 = 0
            r2.LJIIJ = r0
            goto L78
        L8d:
            r5 = 0
            goto L52
        L8f:
            r4 = 0
            goto L46
        L91:
            int r0 = (int) r7
            int r0 = r9.findPointerIndex(r0)
            float r5 = r9.getY(r0)
            goto L31
        L9b:
            int r0 = (int) r7
            int r0 = r9.findPointerIndex(r0)
            float r1 = r9.getX(r0)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.gesture.EffectGestureDetectorV2.LIZJ(long, android.view.MotionEvent):X.0ni2");
    }

    @Override // X.InterfaceC15845062e
    public final void LIZ(int i, int i2, int i3, int i4) {
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = i4;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.j = Type.BEF_GESTURE_TYPE_PAN;
        C1449310ni2 c1449310ni2LIZLLL = LIZLLL(motionEvent2, false);
        c1449310ni2LIZLLL.LIZLLL = f / this.e;
        c1449310ni2LIZLLL.LJ = f2 / this.f;
        c1449310ni2LIZLLL.LJFF = 1.0f;
        LJFF(203, c1449310ni2LIZLLL);
        return true;
    }
}
