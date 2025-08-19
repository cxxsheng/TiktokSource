package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Zi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1670706Zi extends FrameLayout {
    public final int a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public InterfaceC1670806Zj g;

    public final InterfaceC1670806Zj getListener() {
        return this.g;
    }

    public final void setListener(InterfaceC1670806Zj interfaceC1670806Zj) {
        this.g = interfaceC1670806Zj;
    }

    public final void LIZ(MotionEvent motionEvent) {
        int i;
        int action = (motionEvent.getAction() & 65280) >> 8;
        if (motionEvent.getPointerId(action) == this.c) {
            if (action == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.d = (int) motionEvent.getY(i);
            this.c = motionEvent.getPointerId(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x006d  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r5 = 0
            if (r7 == 0) goto L10
            int r1 = r7.getAction()
            r3 = 2
            r4 = 1
            if (r1 != r3) goto L1b
            boolean r0 = r6.b
            if (r0 == 0) goto L1b
        Lf:
            r5 = 1
        L10:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            if (r0 == 0) goto Lab
            boolean r5 = r0.booleanValue()
            goto L87
        L1b:
            boolean r0 = super.onInterceptTouchEvent(r7)
            if (r0 != 0) goto Lf
            r2 = r1 & 255(0xff, float:3.57E-43)
            if (r2 == 0) goto L72
            r1 = -1
            if (r2 == r4) goto L6d
            if (r2 == r3) goto L36
            r0 = 3
            if (r2 == r0) goto L6d
            r0 = 6
            if (r2 != r0) goto L33
            r6.LIZ(r7)
        L33:
            boolean r5 = r6.b
            goto L10
        L36:
            int r0 = r6.c
            if (r0 == r1) goto L10
            int r2 = r7.findPointerIndex(r0)
            if (r2 == r1) goto L10
            float r0 = r7.getX(r2)
            int r1 = (int) r0
            float r0 = r7.getY(r2)
            int r3 = (int) r0
            int r0 = r6.e
            int r1 = r1 - r0
            int r2 = java.lang.Math.abs(r1)
            int r0 = r6.d
            int r0 = r3 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r6.a
            if (r1 <= r0) goto L33
            if (r1 <= r2) goto L33
            r6.b = r4
            r6.d = r3
            android.view.ViewParent r0 = r6.getParent()
            if (r0 == 0) goto L33
            r0.requestDisallowInterceptTouchEvent(r4)
            goto L33
        L6d:
            r6.b = r5
            r6.c = r1
            goto L33
        L72:
            float r0 = r7.getX()
            int r0 = (int) r0
            r6.e = r0
            float r0 = r7.getY()
            int r0 = (int) r0
            r6.d = r0
            int r0 = r7.getPointerId(r5)
            r6.c = r0
            goto L33
        L87:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L9e
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L9e
            if (r0 == 0) goto Laa
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L9e
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L9e
            if (r0 == 0) goto Laa
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L9e
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L9e
            return r5
        L9e:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.p.new1.w.trip.NestedScrollFrameLayout"
            java.lang.String r0 = "com_bytedance_locallife_poi_newdetail_widget_trip_NestedScrollFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Laa:
            return r5
        Lab:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1670706Zi.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (motionEvent == null) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (actionMasked != 5) {
                                if (actionMasked == 6) {
                                    LIZ(motionEvent);
                                    this.d = (int) motionEvent.getY(motionEvent.findPointerIndex(this.c));
                                }
                            } else {
                                int actionIndex = motionEvent.getActionIndex();
                                this.d = (int) motionEvent.getY(actionIndex);
                                this.c = motionEvent.getPointerId(actionIndex);
                            }
                        } else if (this.b && getChildCount() > 0) {
                            this.c = -1;
                            this.b = false;
                            this.f = false;
                            InterfaceC1670806Zj interfaceC1670806Zj = this.g;
                            if (interfaceC1670806Zj != null) {
                                interfaceC1670806Zj.LJIIIIZZ();
                            }
                        }
                    } else {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.c);
                        if (iFindPointerIndex != -1) {
                            float y = motionEvent.getY(iFindPointerIndex);
                            float f = this.d - y;
                            if (!this.b && Math.abs(f) > this.a) {
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                                this.b = true;
                                f = f > 0.0f ? f - this.a : f + this.a;
                            }
                            if (this.b) {
                                this.d = (int) y;
                                if (!this.f) {
                                    this.f = true;
                                    InterfaceC1670806Zj interfaceC1670806Zj2 = this.g;
                                    if (interfaceC1670806Zj2 != null) {
                                        interfaceC1670806Zj2.LJII();
                                    }
                                }
                                InterfaceC1670806Zj interfaceC1670806Zj3 = this.g;
                                if (interfaceC1670806Zj3 != null) {
                                    interfaceC1670806Zj3.onScroll((int) f);
                                }
                            }
                        }
                        zOnTouchEvent = false;
                    }
                } else if (this.b) {
                    this.c = -1;
                    this.b = false;
                    this.f = false;
                    InterfaceC1670806Zj interfaceC1670806Zj4 = this.g;
                    if (interfaceC1670806Zj4 != null) {
                        interfaceC1670806Zj4.LJIIIIZZ();
                    }
                }
                zOnTouchEvent = true;
            } else {
                if (getChildCount() != 0) {
                    InterfaceC1670806Zj interfaceC1670806Zj5 = this.g;
                    if (interfaceC1670806Zj5 != null) {
                        interfaceC1670806Zj5.LJII();
                    }
                    this.d = (int) motionEvent.getY();
                    this.c = motionEvent.getPointerId(0);
                    zOnTouchEvent = true;
                }
                zOnTouchEvent = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.w.trip.NestedScrollFrameLayout", "com_bytedance_locallife_poi_newdetail_widget_trip_NestedScrollFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1670706Zi(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.a = 20;
        this.c = -1;
    }
}
