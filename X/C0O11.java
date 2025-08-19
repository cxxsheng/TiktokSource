package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* renamed from: X.0O11, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O11 extends AbstractC2287641EZj implements InterfaceC2287851Ea4 {
    public C0O11(View view) {
        super(view);
    }

    @Override // X.AbstractC2287641EZj, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
