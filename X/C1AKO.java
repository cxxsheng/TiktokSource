package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* renamed from: X.1AKO, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AKO extends C1ET1 implements C1ET4 {
    public C1AKO(View view) {
        super(view);
    }

    @Override // X.C1ET1, android.view.View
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
