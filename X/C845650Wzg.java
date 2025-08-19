package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wzg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C845650Wzg {
    public final View LIZ;
    public final int LIZIZ;
    public final ViewGroup.LayoutParams LIZJ;
    public final ViewGroup LIZLLL;
    public final View LJ;

    public final int hashCode() {
        return (((((((((this.LIZ.hashCode() * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZ.getHeight()) * 31) + this.LJ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C845650Wzg) {
            if (this.LIZ == ((C845650Wzg) obj).LIZ) {
                return true;
            }
            return false;
        }
        return super.equals(obj);
    }

    public C845650Wzg(View stickyView, int i) {
        View view;
        Intrinsics.checkNotNullParameter(stickyView, "stickyView");
        this.LIZ = stickyView;
        this.LIZIZ = i;
        ViewGroup.LayoutParams layoutParams = stickyView.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        this.LIZJ = layoutParams;
        ViewParent parent = stickyView.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        this.LIZLLL = (ViewGroup) parent;
        new Object() { // from class: X.0Wzj
        }.getClass();
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ab.sti46", "isena2", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (SettingsManager.getInstance().getBooleanValue("sticky_layout_view_proxy_switch", true)) {
            final View view2 = this.LIZ;
            view = new FrameLayout(view2) { // from class: X.06Og
                public final View a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(view2.getContext());
                    Intrinsics.checkNotNullParameter(view2, "targetView");
                    this.a = view2;
                    setId(view2.getId());
                    SceneContextHookUtil.setViewInvokePoint(this, "com.ss.android.ugc.aweme.ui.StickyNestedScrollLayout$ViewGroupProxy.<init>()");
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
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ui.StickyNestedScrollLayout$ViewGroupProxy", "com_ss_android_ugc_aweme_ui_StickyNestedScrollLayout$ViewGroupProxy_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            };
        } else {
            final View view3 = this.LIZ;
            view = new View(view3) { // from class: X.06Oh
                public final View a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(view3.getContext());
                    Intrinsics.checkNotNullParameter(view3, "targetView");
                    this.a = view3;
                    setId(view3.getId());
                    SceneContextHookUtil.setViewInvokePoint(this, "com.ss.android.ugc.aweme.ui.StickyNestedScrollLayout$ViewProxy.<init>()");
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
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ui.StickyNestedScrollLayout$ViewProxy", "com_ss_android_ugc_aweme_ui_StickyNestedScrollLayout$ViewProxy_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            };
        }
        this.LJ = view;
    }
}
