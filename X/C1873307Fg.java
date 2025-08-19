package X;

import Y.ACListenerS5S0300000_3;
import android.content.Context;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.innerflow.widget.ControllerState;
import com.bytedance.android.window.shop.innerflow.widget.ControllerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Fg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1873307Fg extends AppCompatImageView {
    public final Map<ControllerState, Integer> a;
    public final ControllerType b;
    public final Function0<Boolean> c;
    public ControllerState d;

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.inn5.w.ECControllerViewGroup$ControllerView", "com_bytedance_android_window_shop_innerflow_widget_ECControllerViewGroup$ControllerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1873307Fg(Context context, ControllerState initState, Function1<? super ControllerState, ? extends ControllerState> stateTransformer, Function1<? super ControllerState, Unit> stateChangedCallback, Map<ControllerState, Integer> statedResIds, ControllerType controllerType, Function0<Boolean> canClick) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initState, "initState");
        Intrinsics.checkNotNullParameter(stateTransformer, "stateTransformer");
        Intrinsics.checkNotNullParameter(stateChangedCallback, "stateChangedCallback");
        Intrinsics.checkNotNullParameter(statedResIds, "statedResIds");
        Intrinsics.checkNotNullParameter(controllerType, "controllerType");
        Intrinsics.checkNotNullParameter(canClick, "canClick");
        this.a = statedResIds;
        this.b = controllerType;
        this.c = canClick;
        this.d = initState;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS5S0300000_3(this, stateTransformer, stateChangedCallback, 12));
    }
}
