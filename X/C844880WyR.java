package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WyR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844880WyR {
    public final View LIZ;
    public final int LIZIZ;
    public final ViewGroup.LayoutParams LIZJ;
    public final ViewGroup LIZLLL;
    public final C10857046i LJ;

    public final int hashCode() {
        return (((((((((this.LIZ.hashCode() * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZ.getHeight()) * 31) + hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C844880WyR) {
            if (this.LIZ == ((C844880WyR) obj).LIZ) {
                return true;
            }
            return false;
        }
        return super.equals(obj);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.046i] */
    public C844880WyR(View stickyView, int i) {
        Intrinsics.checkNotNullParameter(stickyView, "stickyView");
        this.LIZ = stickyView;
        this.LIZIZ = i;
        ViewGroup.LayoutParams layoutParams = stickyView.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        this.LIZJ = layoutParams;
        ViewParent parent = stickyView.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        this.LIZLLL = (ViewGroup) parent;
        final Context context = stickyView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LJ = new View(context) { // from class: X.046i
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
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
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.ui.v.stikcy.ClassroomStickyNestedScrollLayout$ViewProxy", "com_bytedance_ies_ugc_aweme_classroom_ui_view_stikcy_ClassroomStickyNestedScrollLayout$ViewProxy_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }
}
