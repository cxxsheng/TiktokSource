package X;

import Y.AObserverS267S0100000_37;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0zdu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908030zdu extends BaseDitoView<C1908780zf7> {
    public boolean v;

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        super.LJJIL();
        C1908780zf7 model = getModel();
        if (model != null && Intrinsics.areEqual(model.LJ("force_set_height_to_zero"), Boolean.TRUE)) {
            LJJJJIZL(0, false);
            return;
        }
        if (this.v) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0zdv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1908030zdu c1908030zdu = this.a;
                    boolean z = C1910470zhq.LIZ;
                    c1908030zdu.LJJJJIZL(C1910470zhq.LJI(c1908030zdu.getDitoViewModel()), true);
                }
            });
        }
        getDataCenter().LJJIJIIJI().observe(this, new AObserverS267S0100000_37(this, 94));
        getDataCenter().LJJJJLL().observe(this, new AObserverS267S0100000_37(this, 95));
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.plu.DitoStickSpaceView", "com_bytedance_locallife_dito_plugin_DitoStickSpaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJJJIZL(int i, boolean z) {
        if (getLayoutParams() == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        C1908780zf7 model = getModel();
        if (model != null && Intrinsics.areEqual(model.LJ("force_set_height_to_zero"), Boolean.TRUE)) {
            i = 0;
        }
        layoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        if (z) {
            this.v = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1908030zdu(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = true;
    }
}
