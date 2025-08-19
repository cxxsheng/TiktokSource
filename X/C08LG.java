package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08LG, reason: invalid class name */
/* loaded from: classes45.dex */
public class C08LG extends FollowUserBtn {
    public boolean j;

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public int getLayout() {
        return R.layout.__res_0x7f0d05e7;
    }

    public final boolean getMIsLightOrDark() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public int getFollowedBgResId() {
        if (this.j) {
            return super.getFollowedBgResId();
        }
        return R.drawable.__res_0x7f080eaa;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public int getFollowedTextColorResId() {
        if (this.j) {
            return super.getFollowedTextColorResId();
        }
        return R.color.TextReverse;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public int getUnFollowBgResId() {
        if (this.j) {
            return super.getUnFollowBgResId();
        }
        return R.drawable.__res_0x7f0841e6;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public int getUnFollowTextColorResId() {
        if (this.j) {
            return super.getUnFollowTextColorResId();
        }
        return R.color.ConstTextInverse;
    }

    public final void setMIsLightOrDark(boolean z) {
        this.j = z;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.v.WhiteBgFollowUserBtn", "com_ss_android_ugc_aweme_following_ui_view_WhiteBgFollowUserBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08LG(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }
}
