package X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.ScrollMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HWq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class GestureDetectorOnGestureListenerC2363371HWq implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, InterfaceC2363411HWu {
    public final /* synthetic */ C2363361HWp a;

    @Override // X.InterfaceC2363411HWu
    public final void LIZJ() {
        this.a.getClass();
        InterfaceC2363401HWt interfaceC2363401HWt = this.a.LJ;
        if (interfaceC2363401HWt != null && interfaceC2363401HWt.LIZLLL()) {
            return;
        }
        this.a.LIZ.LIZJ();
    }

    @Override // X.InterfaceC2363411HWu
    public final boolean LIZIZ() {
        C2363361HWp c2363361HWp = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScaleBegin, scrollMode = ");
        sb.append(this.a.LJI);
        StringBuilderCache.release(sb);
        c2363361HWp.getClass();
        C2363361HWp c2363361HWp2 = this.a;
        C1683980toX c1683980toX = c2363361HWp2.LIZIZ;
        if (!c1683980toX.LJII) {
            return false;
        }
        if (!c1683980toX.LJIIJ && c2363361HWp2.LJI == ScrollMode.DOUBLE) {
            return false;
        }
        ScrollMode scrollMode = c2363361HWp2.LJI;
        if (scrollMode != null && !scrollMode.isDoubleScroll()) {
            return false;
        }
        InterfaceC2363401HWt interfaceC2363401HWt = this.a.LJ;
        if (interfaceC2363401HWt != null && interfaceC2363401HWt.LIZLLL()) {
            return false;
        }
        this.a.LIZ.LIZIZ();
        return true;
    }

    public GestureDetectorOnGestureListenerC2363371HWq(C2363361HWp c2363361HWp) {
        this.a = c2363361HWp;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.a.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.a.getClass();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.a.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.a.getClass();
        InterfaceC2363401HWt interfaceC2363401HWt = this.a.LJ;
        if (interfaceC2363401HWt != null && interfaceC2363401HWt.LIZIZ()) {
            return false;
        }
        this.a.LIZ.LJJLJ(e);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.a.getClass();
        InterfaceC2363401HWt interfaceC2363401HWt = this.a.LJ;
        if (interfaceC2363401HWt != null && interfaceC2363401HWt.LJFF()) {
            return;
        }
        this.a.LIZ.onLongPress(e);
        C2363361HWp c2363361HWp = this.a;
        c2363361HWp.LJIIJ = true;
        c2363361HWp.LJIIIZ = true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e.getEventTime() - e.getDownTime() <= 500) {
            this.a.getClass();
            InterfaceC2363401HWt interfaceC2363401HWt = this.a.LJ;
            if (interfaceC2363401HWt == null || !interfaceC2363401HWt.LJII(e)) {
                this.a.LIZ.LLIIZ(e);
                return true;
            }
        }
        return true;
    }

    @Override // X.InterfaceC2363411HWu
    public final boolean LIZ(C2363351HWo c2363351HWo) {
        boolean z;
        float f = c2363351HWo.LIZIZ;
        float f2 = c2363351HWo.LIZJ;
        float f3 = 1.0f;
        if (c2363351HWo.LIZ()) {
            if (!c2363351HWo.LJIILL ? c2363351HWo.LJFF <= c2363351HWo.LJI : c2363351HWo.LJFF >= c2363351HWo.LJI) {
                z = false;
            } else {
                z = true;
            }
            float fAbs = Math.abs(1.0f - (c2363351HWo.LJFF / c2363351HWo.LJI)) * 0.5f;
            if (c2363351HWo.LJI > 0.0f) {
                f3 = z ? 1.0f + fAbs : 1.0f - fAbs;
            }
        } else {
            float f4 = c2363351HWo.LJI;
            if (f4 > 0.0f) {
                f3 = c2363351HWo.LJFF / f4;
            }
        }
        if (Float.isInfinite(f3) || Float.isNaN(f3) || Float.isInfinite(f) || Float.isNaN(f) || Float.isInfinite(f2) || Float.isNaN(f2)) {
            return false;
        }
        C2363361HWp c2363361HWp = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScale, ");
        sb.append(f);
        sb.append(", ");
        sb.append(f2);
        sb.append(", ");
        sb.append(f3);
        StringBuilderCache.release(sb);
        c2363361HWp.getClass();
        C09F6 c09f6 = new C09F6(f, f2, f3);
        InterfaceC2363401HWt interfaceC2363401HWt = this.a.LJ;
        if (interfaceC2363401HWt == null || !interfaceC2363401HWt.LJIIIIZZ(c09f6)) {
            this.a.LIZ.LLILLL(c09f6);
        }
        this.a.LJIIIIZZ = true;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0064 A[PHI: r1
      0x0064: PHI (r1v3 float) = (r1v2 float), (r1v6 float) binds: [B:15:0x005c, B:17:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onDown(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.1HWp r2 = r7.a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onDown, count = "
            r1.append(r0)
            int r0 = r8.getPointerCount()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.getClass()
            X.1HWp r1 = r7.a
            r0 = 0
            r1.LIZIZ(r0)
            X.1HWp r5 = r7.a
            X.0toX r0 = r5.LIZIZ
            boolean r0 = r0.LJIIIIZZ
            r4 = 1
            r3 = 0
            if (r0 != 0) goto L44
            com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide r0 = com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide.DEFAULT
        L33:
            r5.LJII = r0
            X.1HWp r0 = r7.a
            X.1HWt r1 = r0.LJ
            if (r1 == 0) goto L89
            com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide r0 = r0.LJII
            boolean r0 = r1.LIZJ(r8, r0)
            if (r0 != r4) goto L89
            return r3
        L44:
            kotlin.jvm.functions.Function0<java.lang.Integer> r0 = r5.LJFF
            if (r0 == 0) goto L86
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            int r2 = r0.intValue()
            if (r2 <= 0) goto L86
            X.0toX r0 = r5.LIZIZ
            float r6 = r0.LIZJ
            r1 = 1073741824(0x40000000, float:2.0)
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 < 0) goto L64
            r1 = 1098907648(0x41800000, float:16.0)
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 <= 0) goto L65
        L64:
            r6 = r1
        L65:
            float r1 = r8.getX()
            float r2 = (float) r2
            float r0 = r2 / r6
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L73
            com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide r0 = com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide.LEFT
            goto L33
        L73:
            float r1 = r8.getX()
            float r0 = (float) r4
            float r0 = r6 - r0
            float r2 = r2 * r0
            float r2 = r2 / r6
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 < 0) goto L83
            com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide r0 = com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide.RIGHT
            goto L33
        L83:
            com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide r0 = com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide.DEFAULT
            goto L33
        L86:
            com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide r0 = com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide.DEFAULT
            goto L33
        L89:
            X.1HWp r0 = r7.a
            X.1HWs r1 = r0.LIZ
            com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide r0 = r0.LJII
            r1.LLJJIJIIJIL(r8, r0)
            X.1HWp r0 = r7.a
            r0.LJIIIIZZ = r3
            r0.LJIIIZ = r3
            r0.LJIIJ = r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.GestureDetectorOnGestureListenerC2363371HWq.onDown(android.view.MotionEvent):boolean");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        this.a.getClass();
        return false;
    }

    public final boolean LIZLLL(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.a.getClass();
        this.a.LIZIZ(ScrollMode.DOUBLE);
        InterfaceC2363401HWt interfaceC2363401HWt = this.a.LJ;
        if (interfaceC2363401HWt != null && interfaceC2363401HWt.LJI(motionEvent, motionEvent2)) {
            return false;
        }
        this.a.LIZ.LJJLL(motionEvent, motionEvent2, f, f2);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        ScrollMode scrollMode;
        int i;
        Intrinsics.checkNotNullParameter(e2, "e2");
        if (motionEvent != null && e2.getPointerCount() <= 2 && !Float.isInfinite(f) && !Float.isNaN(f) && !Float.isInfinite(f2) && !Float.isNaN(f2)) {
            if (e2.getPointerCount() == 2) {
                C2363361HWp c2363361HWp = this.a;
                C1683980toX c1683980toX = c2363361HWp.LIZIZ;
                if (!c1683980toX.LJI) {
                    return false;
                }
                if (c2363361HWp.LJIIIIZZ) {
                    if (c1683980toX.LJIIIZ) {
                        return LIZLLL(motionEvent, e2, f, f2);
                    }
                } else {
                    ScrollMode scrollMode2 = c2363361HWp.LJI;
                    if (scrollMode2 != null && !scrollMode2.isDoubleScroll()) {
                        this.a.LIZIZ.getClass();
                        return false;
                    }
                    return LIZLLL(motionEvent, e2, f, f2);
                }
            }
            C2363361HWp c2363361HWp2 = this.a;
            if (!c2363361HWp2.LIZIZ.LJFF) {
                return false;
            }
            ScrollMode scrollMode3 = c2363361HWp2.LJI;
            if (scrollMode3 != null && scrollMode3.isDoubleScroll()) {
                this.a.LIZIZ.getClass();
                this.a.getClass();
                return true;
            }
            C2363361HWp c2363361HWp3 = this.a;
            if (c2363361HWp3.LJIIIIZZ) {
                c2363361HWp3.LIZIZ.getClass();
                this.a.getClass();
                return true;
            }
            if (c2363361HWp3.LJIIIZ) {
                return true;
            }
            float rawX = e2.getRawX() - motionEvent.getRawX();
            float rawY = e2.getRawY() - motionEvent.getRawY();
            ScrollMode scrollMode4 = this.a.LJI;
            if (scrollMode4 != null && (i = C23531093u.LIZIZ[scrollMode4.ordinal()]) != -1) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            this.a.getClass();
                            InterfaceC2363401HWt interfaceC2363401HWt = this.a.LJ;
                            if (interfaceC2363401HWt == null || !interfaceC2363401HWt.LJIIIZ(motionEvent, e2)) {
                                this.a.LIZ.LLILIL(motionEvent, e2, rawY);
                                return true;
                            }
                        }
                    } else {
                        this.a.getClass();
                        InterfaceC2363401HWt interfaceC2363401HWt2 = this.a.LJ;
                        if (interfaceC2363401HWt2 != null && interfaceC2363401HWt2.LJ(motionEvent, e2)) {
                            return false;
                        }
                        this.a.LIZ.LJJIJIIJI(motionEvent, e2, rawY);
                        return true;
                    }
                } else {
                    this.a.getClass();
                    InterfaceC2363401HWt interfaceC2363401HWt3 = this.a.LJ;
                    if (interfaceC2363401HWt3 != null && interfaceC2363401HWt3.LIZ(motionEvent, e2)) {
                        return false;
                    }
                    this.a.LIZ.LJJL(motionEvent, e2, f);
                    return true;
                }
            } else {
                float fAbs = Math.abs(rawX);
                float fAbs2 = Math.abs(rawY);
                float f3 = fAbs2 - fAbs;
                C2363361HWp c2363361HWp4 = this.a;
                C1683980toX c1683980toX2 = c2363361HWp4.LIZIZ;
                if (f3 > c1683980toX2.LJ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSingleScroll, _touchSide = ");
                    sb.append(this.a.LJII);
                    StringBuilderCache.release(sb);
                    C2363361HWp c2363361HWp5 = this.a;
                    int i2 = C23531093u.LIZ[c2363361HWp5.LJII.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            scrollMode = null;
                        } else {
                            scrollMode = ScrollMode.SINGLE_VERTICAL_RIGHT;
                        }
                    } else {
                        scrollMode = ScrollMode.SINGLE_VERTICAL_LEFT;
                    }
                    c2363361HWp5.LIZIZ(scrollMode);
                    return true;
                }
                if (fAbs - fAbs2 > c1683980toX2.LIZLLL) {
                    c2363361HWp4.LIZIZ(ScrollMode.SINGLE_HORIZONTAL);
                    return true;
                }
                return true;
            }
        }
        return false;
    }
}
