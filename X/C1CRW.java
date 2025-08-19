package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.1CRW, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CRW extends C0B6J implements InterfaceC8308036h {
    public final C2234541CRd d;
    public final C1CRZ e;

    public String getFpsGroup() {
        return this.d.LIZJ;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.LIZIZ();
    }

    @Override // X.InterfaceC8308036h
    public void setFpsGroup(String str) {
        this.d.LJ(str);
    }

    @Override // X.C0B6J, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.highperformanceview.fp.FpsControlLinearLayout", "com_bytedance_highperformanceview_fps_FpsControlLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1CRZ] */
    public C1CRW(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new C2234541CRd();
        this.e = new C1CRX() { // from class: X.1CRZ
            @Override // X.C1CRX
            public final void LIZ(View view, View view2) {
                super/*android.widget.LinearLayout*/.onDescendantInvalidated(view, view2);
            }
        };
        LIZIZ(context, attributeSet);
    }

    public final void LIZIZ(Context context, AttributeSet attributeSet) {
        if (context == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040607});
        String string = typedArrayObtainStyledAttributes.getString(0);
        typedArrayObtainStyledAttributes.recycle();
        this.d.LJ(string);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        if (isAttachedToWindow() && !isInLayout() && !this.d.LIZJ()) {
            C2234541CRd c2234541CRd = this.d;
            C1CRZ c1crz = this.e;
            c1crz.LIZ = view;
            c1crz.LIZIZ = view2;
            c2234541CRd.LJFF(c1crz.LIZLLL);
            return;
        }
        super.onDescendantInvalidated(view, view2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1CRZ] */
    public C1CRW(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new C2234541CRd();
        this.e = new C1CRX() { // from class: X.1CRZ
            @Override // X.C1CRX
            public final void LIZ(View view, View view2) {
                super/*android.widget.LinearLayout*/.onDescendantInvalidated(view, view2);
            }
        };
        LIZIZ(context, attributeSet);
    }
}
