package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.widget.dialog.abs.BaseDialog;
import defpackage.v2;

/* renamed from: X.0WOe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC826650WOe extends BaseDialog {
    public FrameLayout.LayoutParams g;
    public View h;

    public AbstractC826650WOe(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.base.widget.dialog.abs.BaseDialog
    public final void LJI(final Activity activity, FrameLayout frameLayout) {
        FrameLayout frameLayout2 = new FrameLayout(activity) { // from class: X.041C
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.w.SizeSensitiveFrameLayout", "com_ss_android_ugc_aweme_base_widget_SizeSensitiveFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onSizeChanged(int i, int i2, int i3, int i4) {
                super.onSizeChanged(i, i2, i3, i4);
            }
        };
        View viewLIZJ = LIZJ(activity, frameLayout2);
        this.h = viewLIZJ;
        frameLayout2.addView(viewLIZJ);
        this.e = frameLayout2;
        if (this.g == null) {
            this.g = new FrameLayout.LayoutParams(-1, -1);
        }
        frameLayout.addView(frameLayout2, this.g);
    }

    @Override // com.ss.android.ugc.aweme.base.widget.dialog.abs.BaseDialog
    public void LJII(int i, Activity activity) {
        Window window;
        super.LJII(i, activity);
        View view = this.h;
        if (view != null) {
            ((FrameLayout.LayoutParams) view.getLayoutParams()).gravity = 17;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJFF(), new ACListenerS40S0100000_2(this, 1479));
        BaseDialog.CustomBackPressedDialog customBackPressedDialog = this.d;
        if (customBackPressedDialog != null && (window = customBackPressedDialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            window.setAttributes(attributes);
        }
    }
}
