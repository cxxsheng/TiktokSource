package X;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.interact.view.DefaultBorderLineView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Szt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C743860Szt extends DefaultBorderLineView {
    public static final /* synthetic */ int C = 0;
    public float A;
    public float B;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2268t;
    public boolean u;
    public boolean v;
    public boolean w;
    public float x;
    public float y;
    public float z;

    static {
        new C743500SzJ();
    }

    @Override // com.ss.android.ugc.aweme.editSticker.interact.view.DefaultBorderLineView, X.C0SXG
    public final void LIZIZ() {
        super.LIZIZ();
        this.s = false;
        this.f2268t = false;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = 0.0f;
        this.y = 0.0f;
        this.z = 0.0f;
        this.A = 0.0f;
        this.B = 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.interact.view.DefaultBorderLineView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.int3.v.NewBorderLineView", "com_ss_android_ugc_aweme_editSticker_interact_view_NewBorderLineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C743860Szt(Context context, float f, Float f2) {
        super(context, null, f, f2);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.editSticker.interact.view.DefaultBorderLineView, X.C0SXG
    public final PointF LJIIJ(PointF[] pointFArr, float f, float f2, boolean z) {
        if (pointFArr == null) {
            return new PointF(0.0f, 0.0f);
        }
        RectF rectFLIZJ = C726660SVp.LIZJ(pointFArr);
        rectFLIZJ.offset(getMDeltaX(), 0.0f);
        PointF pointF = new PointF();
        pointF.x = f;
        pointF.y = f2;
        float f3 = rectFLIZJ.top;
        RectF mBorderRect = getMBorderRect();
        Intrinsics.checkNotNull(mBorderRect);
        float f4 = f3 - mBorderRect.top;
        if (this.w) {
            float f5 = this.B + f2;
            this.B = f5;
            if (f5 <= -60.0f) {
                pointF.y = -35.0f;
                this.B = 0.0f;
                this.w = false;
            } else if (f5 >= 60.0f) {
                pointF.y = 35.0f;
                this.B = 0.0f;
                this.w = false;
            } else {
                pointF.y = 0.0f;
            }
        } else if (Math.abs(f4) < 5.0f) {
            pointF.y = -f4;
            this.w = true;
        } else {
            this.B = 0.0f;
        }
        float fCenterY = rectFLIZJ.centerY() - (getHeight() / 2.0f);
        if (this.s) {
            float f6 = this.y + f2;
            this.y = f6;
            if (f6 <= -35.0f) {
                pointF.y = -35.0f;
                this.y = 0.0f;
                this.s = false;
            } else if (f6 >= 35.0f) {
                pointF.y = 35.0f;
                this.y = 0.0f;
                this.s = false;
            } else {
                pointF.y = 0.0f;
            }
        } else if (Math.abs(fCenterY) < 5.0f) {
            pointF.y = -fCenterY;
            this.s = true;
        } else {
            this.y = 0.0f;
        }
        float f7 = rectFLIZJ.left;
        RectF mBorderRect2 = getMBorderRect();
        Intrinsics.checkNotNull(mBorderRect2);
        float f8 = f7 - mBorderRect2.left;
        if (this.u) {
            float f9 = this.z + f;
            this.z = f9;
            if (f9 <= -60.0f) {
                pointF.x = -35.0f;
                this.z = 0.0f;
                this.u = false;
            } else if (f9 >= 60.0f) {
                pointF.x = 35.0f;
                this.z = 0.0f;
                this.u = false;
            } else {
                pointF.x = 0.0f;
            }
        } else if (Math.abs(f8) < 5.0f) {
            pointF.x = -f8;
            this.u = true;
        } else {
            this.z = 0.0f;
        }
        float f10 = rectFLIZJ.right;
        RectF mBorderRect3 = getMBorderRect();
        Intrinsics.checkNotNull(mBorderRect3);
        float f11 = f10 - mBorderRect3.right;
        if (this.v) {
            float f12 = this.A + f;
            this.A = f12;
            if (f12 <= -60.0f) {
                pointF.x = -35.0f;
                this.A = 0.0f;
                this.v = false;
            } else if (f12 >= 60.0f) {
                pointF.x = 35.0f;
                this.A = 0.0f;
                this.v = false;
            } else {
                pointF.x = 0.0f;
            }
        } else if (Math.abs(f11) < 5.0f) {
            pointF.x = -f11;
            this.v = true;
        } else {
            this.A = 0.0f;
        }
        float fCenterX = rectFLIZJ.centerX() - (getWidth() / 2.0f);
        if (this.f2268t) {
            float f13 = this.x + f;
            this.x = f13;
            if (f13 <= -35.0f) {
                pointF.x = -35.0f;
                this.x = 0.0f;
                this.f2268t = false;
                return pointF;
            }
            if (f13 >= 35.0f) {
                pointF.x = 35.0f;
                this.x = 0.0f;
                this.f2268t = false;
                return pointF;
            }
            pointF.x = 0.0f;
            return pointF;
        }
        if (Math.abs(fCenterX) < 5.0f) {
            pointF.x = -fCenterX;
            this.f2268t = true;
            return pointF;
        }
        this.x = 0.0f;
        return pointF;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01e7  */
    @Override // com.ss.android.ugc.aweme.editSticker.interact.view.DefaultBorderLineView, X.C0SXG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJII(android.graphics.PointF[] r15, boolean r16, boolean r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 760
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C743860Szt.LJII(android.graphics.PointF[], boolean, boolean, boolean):int");
    }
}
