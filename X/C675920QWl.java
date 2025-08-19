package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QWl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C675920QWl extends ConstraintLayout {
    public DuxAccountActionButton a;
    public DuxTextView b;

    public final void setButtonClickable(boolean z) {
        DuxAccountActionButton duxAccountActionButton = this.a;
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setClickable(z);
        }
    }

    public final void setLinkVisible(int i) {
        DuxTextView duxTextView = this.b;
        if (duxTextView != null) {
            duxTextView.setVisibility(i);
        }
    }

    public final void setButtonState(AccountActionState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        DuxAccountActionButton duxAccountActionButton = this.a;
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(state);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountCommonDialogView", "com_ss_android_ugc_aweme_account_business_ui_AccountCommonDialogView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C675920QWl(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0362, this, true);
    }
}
