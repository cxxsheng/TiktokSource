package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.route.AbsSidebarRevisitService;
import com.minigame.merge.miniapp.business.route.SidebarRevisitServiceImpl$getOrCreateView$onViewClickListener$1;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BAJ, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0BAJ extends FrameLayout {
    public C0BAH a;

    public abstract void LIZ(C192199101a c192199101a, boolean z, Function0<Unit> function0);

    public abstract AbsSidebarRevisitService.AdType getAdType();

    public final C0BAH getOnViewClickListener() {
        return this.a;
    }

    public final void setOnViewClickListener(C0BAH c0bah) {
        this.a = c0bah;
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.revisit.SidebarRevisitView", "com_minigame_merge_miniapp_view_revisit_SidebarRevisitView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BAJ(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZIZ(SidebarRevisitServiceImpl$getOrCreateView$onViewClickListener$1 onViewClickListener, C192199101a config, boolean z, Function0 onSuccess) {
        Intrinsics.checkNotNullParameter(onViewClickListener, "onViewClickListener");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.a = onViewClickListener;
        LIZ(config, z, new ALambdaS531S0200000_6(this, (C0BAJ) onSuccess, (Function0<Unit>) 55));
    }
}
