package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.behavior.ImageInterceptor;
import defpackage.v2;

/* renamed from: X.12cZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19836412cZ extends FrameLayout {
    public LynxViewBuilder a;
    public LynxView b;

    public final LynxView getLynxView() {
        return this.b;
    }

    public final LynxViewBuilder getLynxViewBuilder() {
        return this.a;
    }

    public final LynxView LIZ() {
        LynxView lynxViewBuild = this.b;
        if (lynxViewBuild == null) {
            LynxViewBuilder lynxViewBuilder = this.a;
            if (lynxViewBuilder == null) {
                lynxViewBuilder = new LynxViewBuilder();
            }
            lynxViewBuild = lynxViewBuilder.build(getContext());
            if (lynxViewBuild == null) {
                lynxViewBuild = new LynxView(getContext());
            }
            if (lynxViewBuild.getParent() == null) {
                addView(lynxViewBuild, new FrameLayout.LayoutParams(-1, -1));
            }
            this.b = lynxViewBuild;
        }
        return lynxViewBuild;
    }

    public final void setLynxView(LynxView lynxView) {
        this.b = lynxView;
    }

    public final void setLynxViewBuilder(LynxViewBuilder lynxViewBuilder) {
        this.a = lynxViewBuilder;
    }

    public C19836412cZ(Context context) {
        super(context, null);
    }

    public final void setImageInterceptor(ImageInterceptor imageInterceptor) {
        LIZ().setImageInterceptor(imageInterceptor);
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
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.v.OneCardView", "com_bytedance_bdp_app_onecard_view_OneCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
