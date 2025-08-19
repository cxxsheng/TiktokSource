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

/* renamed from: X.1CRa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2234511CRa extends C285500B0v implements InterfaceC8308036h {
    public final C2234541CRd d;
    public final C2234521CRb e;

    public String getFpsGroup() {
        return this.d.LIZJ;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.LIZIZ();
    }

    @Override // X.InterfaceC8308036h
    public void setFpsGroup(String str) {
        this.d.LJ(str);
    }

    @Override // X.C285500B0v, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.highperformanceview.fp.FpsControlRelativeLayout", "com_bytedance_highperformanceview_fps_FpsControlRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void LIZLLL(Context context, AttributeSet attributeSet) {
        if (context == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040607});
        String string = typedArrayObtainStyledAttributes.getString(0);
        typedArrayObtainStyledAttributes.recycle();
        this.d.LJ(string);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1CRb] */
    public C2234511CRa(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new C2234541CRd();
        this.e = new C1CRX() { // from class: X.1CRb
            @Override // X.C1CRX
            public final void LIZ(View view, View view2) {
                super/*android.widget.RelativeLayout*/.onDescendantInvalidated(view, view2);
            }
        };
        LIZLLL(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View view, View view2) {
        if (isAttachedToWindow() && !isInLayout() && !this.d.LIZJ()) {
            C2234541CRd c2234541CRd = this.d;
            C2234521CRb c2234521CRb = this.e;
            c2234521CRb.LIZ = view;
            c2234521CRb.LIZIZ = view2;
            c2234541CRd.LJFF(c2234521CRb.LIZLLL);
            return;
        }
        super.onDescendantInvalidated(view, view2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1CRb] */
    public C2234511CRa(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.d = new C2234541CRd();
        this.e = new C1CRX() { // from class: X.1CRb
            @Override // X.C1CRX
            public final void LIZ(View view, View view2) {
                super/*android.widget.RelativeLayout*/.onDescendantInvalidated(view, view2);
            }
        };
        LIZLLL(context, attributeSet);
    }
}
