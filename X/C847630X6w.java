package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.model.compliance.FreshSlideButton;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X6w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C847630X6w extends FrameLayout implements InterfaceC847620X6v {
    public FreshSlideButton a;

    @Override // X.InterfaceC847620X6v
    public final InterfaceC21363318cG LIZ() {
        FreshSlideButton freshSlideButton = this.a;
        if (freshSlideButton == null) {
            return null;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return C21369618dH.LIZ(context, new C21369718dI(0, false, freshSlideButton.LIZJ, freshSlideButton.LIZLLL, freshSlideButton.LJ, freshSlideButton.LJFF));
    }

    public C847630X6w(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.com6.sli9.new27.SplashAdNewSlideButtonView", "com_ss_android_ad_splash_core_ui_compliance_slide_new_SplashAdNewSlideButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
