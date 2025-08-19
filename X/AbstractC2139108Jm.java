package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC2139108Jm extends FrameLayout {
    public final String a;
    public boolean b;

    public abstract void LIZ();

    public abstract void LIZIZ();

    public abstract void LIZJ();

    public abstract void LIZLLL();

    public final void setTabSelected(boolean z) {
    }

    public final String getTabType() {
        return this.a;
    }

    public final void setRefreshing(boolean z) {
        this.b = z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.fal.ui.MainTabFallback", "com_ss_android_ugc_aweme_teen_fallback_ui_MainTabFallback_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2139108Jm(Context context, String tabType) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.a = tabType;
        setClipChildren(false);
    }
}
