package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CsM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331510CsM extends View {
    public View a;
    public final ViewOnLayoutChangeListenerC331630CsY b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0CsY] */
    public C331510CsM(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new View.OnLayoutChangeListener() { // from class: X.0CsY
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                C331510CsM c331510CsM = this.a;
                Intrinsics.checkNotNull(view);
                c331510CsM.LIZ(view, true);
            }
        };
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.pen1.ind1.TabHighLightView", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_pendant_indicator_TabHighLightView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(View view, boolean z) {
        if (view.getHeight() != getHeight() || view.getWidth() != getWidth()) {
            if (view.isLaidOut() || z) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new ViewGroup.LayoutParams(-2, -2);
                }
                layoutParams.width = view.getWidth();
                layoutParams.height = view.getHeight();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
                if (z) {
                    setMeasuredDimension(view.getWidth(), getMeasuredHeight());
                    layout(0, view.getTop(), view.getWidth(), view.getBottom());
                    invalidate();
                }
            }
        }
    }
}
