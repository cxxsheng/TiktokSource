package X;

import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.anniex.lynxViewComponent.LynxViewComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.LynxContext;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JPS, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JPS extends FrameLayout {
    public final AbsoluteLayout a;
    public final LynxViewComponent b;
    public final MiniAppContext c;
    public C490090J3s d;
    public C0JPR e;

    public final MiniAppContext getAppContext() {
        return this.c;
    }

    public final AbsoluteLayout getContainer() {
        return this.a;
    }

    public final C490090J3s getLynxView() {
        return this.d;
    }

    public final LynxViewComponent getMComponent() {
        return this.b;
    }

    public final C0JPR getMLynxViewModel() {
        return this.e;
    }

    public final LynxContext getLynxContext() {
        AnnieXLynxView annieXLynxView;
        C490090J3s c490090J3s = this.d;
        if (c490090J3s != null && (annieXLynxView = c490090J3s.LJII) != null) {
            return annieXLynxView.getLynxContext();
        }
        return null;
    }

    public final void setLynxView(C490090J3s c490090J3s) {
        this.d = c490090J3s;
    }

    public final void setMLynxViewModel(C0JPR c0jpr) {
        this.e = c0jpr;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        Intrinsics.checkNotNull(motionEvent);
        if ((motionEvent.getAction() & 255) == 0) {
            z = true;
        } else {
            z = false;
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (z && zDispatchTouchEvent) {
            requestDisallowInterceptTouchEvent(true);
        }
        return zDispatchTouchEvent;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ann1.lyn32.bas84", "com_bytedance_bdp_app_miniapp_anniex_lynxViewComponent_BasicLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0JPS(AbsoluteLayout container, LynxViewComponent mComponent, MiniAppContext appContext) {
        super(container.getContext());
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(mComponent, "mComponent");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = container;
        this.b = mComponent;
        this.c = appContext;
    }
}
