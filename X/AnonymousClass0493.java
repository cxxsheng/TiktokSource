package X;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;

/* renamed from: X.0493, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0493 extends FrameLayout {
    public final View a;
    public final View b;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.v.AssistLineView", "com_ss_android_ugc_aweme_editSticker_text_view_AssistLineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AnonymousClass0493(AppCompatActivity appCompatActivity) {
        super(appCompatActivity, null);
        int iDip2Px = (int) UIUtils.dip2Px(appCompatActivity, 1.5f);
        View view = new View(appCompatActivity);
        this.a = view;
        view.setBackgroundColor(-16717825);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, iDip2Px);
        layoutParams.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        View view2 = new View(appCompatActivity);
        this.b = view2;
        view2.setBackgroundColor(-16717825);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iDip2Px, -1);
        layoutParams2.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
        addView(view);
        addView(view2);
        view.setVisibility(8);
        view2.setVisibility(8);
    }
}
