package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0taI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675150taI extends View {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public VelocityTracker g;
    public InterfaceC1675160taJ h;

    public C1675150taI(Context context) {
        super(context, null, 0);
    }

    public final void setStatusListener(InterfaceC1675160taJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = listener;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        boolean z;
        Integer numValueOf2;
        InterfaceC1675160taJ interfaceC1675160taJ;
        if (this.g == null) {
            this.g = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.g;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        Integer numValueOf3 = null;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                this.a = motionEvent.getRawX();
                this.b = motionEvent.getRawY();
                this.e = motionEvent.getRawX();
                this.f = motionEvent.getRawY();
            } else if (numValueOf.intValue() == 2) {
                float rawX = this.e - motionEvent.getRawX();
                float rawY = this.f - motionEvent.getRawY();
                this.c = this.e;
                this.d = this.f;
                this.e = motionEvent.getRawX();
                this.f = motionEvent.getRawY();
                InterfaceC1675160taJ interfaceC1675160taJ2 = this.h;
                if (interfaceC1675160taJ2 != null) {
                    interfaceC1675160taJ2.LIZ(rawX, rawY);
                }
            } else if (numValueOf.intValue() == 1) {
                float rawX2 = motionEvent.getRawX() - this.a;
                float rawY2 = motionEvent.getRawY() - this.b;
                float f = this.e - this.c;
                float f2 = this.f - this.d;
                if (rawY2 < 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                VelocityTracker velocityTracker2 = this.g;
                if (velocityTracker2 != null) {
                    velocityTracker2.computeCurrentVelocity(1000, 8000.0f);
                }
                int pointerId = motionEvent.getPointerId(0);
                if (velocityTracker2 != null) {
                    numValueOf2 = Integer.valueOf((int) velocityTracker2.getXVelocity(pointerId));
                } else {
                    numValueOf2 = null;
                }
                int iAbs = Math.abs(NullableExtensionsKt.atLeastZeroInt(numValueOf2));
                if (f <= 0.0f) {
                    iAbs = -iAbs;
                }
                int pointerId2 = motionEvent.getPointerId(0);
                if (velocityTracker2 != null) {
                    numValueOf3 = Integer.valueOf((int) velocityTracker2.getYVelocity(pointerId2));
                }
                int iAbs2 = Math.abs(NullableExtensionsKt.atLeastZeroInt(numValueOf3) * 3);
                if (f2 <= 0.0f) {
                    iAbs2 = -iAbs2;
                }
                InterfaceC1675160taJ interfaceC1675160taJ3 = this.h;
                if (interfaceC1675160taJ3 != null) {
                    interfaceC1675160taJ3.LIZIZ(iAbs, iAbs2, (int) rawX2, (int) rawY2, z, this.a, this.b);
                }
                float fAbs = Math.abs(motionEvent.getRawX() - this.a);
                float fAbs2 = Math.abs(motionEvent.getRawY() - this.b);
                if (fAbs < 30.0f && fAbs2 < 30.0f) {
                    if (!NoDoubleClickUtils.isDoubleClick(this)) {
                        InterfaceC1675160taJ interfaceC1675160taJ4 = this.h;
                        if (interfaceC1675160taJ4 != null) {
                            interfaceC1675160taJ4.LIZJ(this.a, this.b);
                        }
                        if (fAbs < fAbs2) {
                            interfaceC1675160taJ.LIZLLL();
                        }
                    }
                } else if (fAbs < fAbs2 && fAbs2 > 100.0f && !NoDoubleClickUtils.isDoubleClick(this) && (interfaceC1675160taJ = this.h) != null) {
                    interfaceC1675160taJ.LIZLLL();
                }
            }
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2.ui.OverlayView", "com_ss_android_ugc_aweme_c2feed_ui_OverlayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
