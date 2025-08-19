package X;

import android.view.CollapsibleActionView;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* renamed from: X.0B0u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C285490B0u extends FrameLayout implements InterfaceC2232721CKd {
    public final CollapsibleActionView a;

    @Override // X.InterfaceC2232721CKd
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // X.InterfaceC2232721CKd
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C285490B0u(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // android.view.View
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
