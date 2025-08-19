package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* renamed from: X.0O12, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O12 extends AbstractC2287641EZj implements InterfaceC564930Lyy {
    public C0O12(View view) {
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
