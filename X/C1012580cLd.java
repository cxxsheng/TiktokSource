package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.notmaintenance.diamond.NearbyDiamondCell;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cLd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C1012580cLd extends ConstraintLayout {
    public NearbyDiamondCell a;
    public ConstraintLayout b;
    public int c;
    public boolean d;
    public final boolean e;

    public void D1() {
    }

    public void E1() {
    }

    public void destroy() {
    }

    public final int getMode() {
        return this.c;
    }

    private final boolean getColorMode() {
        return C1003020c6D.LIZIZ();
    }

    public final ConstraintLayout getContain() {
        ConstraintLayout constraintLayout = this.b;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contain");
        return null;
    }

    public final void setMode(int i) {
        this.c = i;
    }

    public final void setOnlyOneDiamond(boolean z) {
        this.d = z;
    }

    public final void setContain(ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.b = constraintLayout;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.dia.ba.BaseDiamondCardView", "com_ss_android_ugc_aweme_notmaintenance_diamond_base_BaseDiamondCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1012580cLd(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 2;
        this.e = true;
        this.e = getColorMode();
    }
}
