package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lbs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550610Lbs extends FrameLayout {
    public IRifleContainerHandler a;
    public IKitViewService b;

    public final IKitViewService getKitViewService() {
        return this.b;
    }

    public final IRifleContainerHandler getRifleContainerHandler() {
        return this.a;
    }

    public final void setKitViewService(IKitViewService iKitViewService) {
        this.b = iKitViewService;
    }

    public final void setRifleContainerHandler(IRifleContainerHandler iRifleContainerHandler) {
        this.a = iRifleContainerHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C550610Lbs(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.h.imm4.v.sea240", "com_ss_android_ugc_aweme_helper_immersive_view_SearchAdImmersiveLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
