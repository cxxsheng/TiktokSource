package X;

import Y.ACListenerS54S0100000_17;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView;
import com.ss.android.ugc.aweme.profile.model.User;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m07, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383640m07 extends BaseBarrageItemView<C1384110m0s> {
    public final View q;
    public final AvatarImageView r;
    public final CircleImageView s;

    /* renamed from: t, reason: collision with root package name */
    public User f3293t;

    @Override // com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView
    public int getContentResId() {
        return R.layout.__res_0x7f0d107f;
    }

    @Override // com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView
    public final void LJII() {
        super.LJII();
        View mRootView = this.q;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        BaseBarrageItemView.LIZJ(this, mRootView);
    }

    @Override // com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView
    public final void LIZ() {
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        InterfaceC1383690m0C interfaceC1383690m0CLIZIZ = c19452010wl.LIZIZ();
        AvatarImageView avatarImageView = this.r;
        LargeFontRule largeFontRule = LargeFontRule.MAX_130;
        interfaceC1383690m0CLIZIZ.LIZLLL(avatarImageView, 40, 40, largeFontRule);
        c19452010wl.LIZIZ().LIZLLL(this.s, 20, 20, largeFontRule);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1383640m07(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMItemView(), R.id.root);
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.r = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.iv_avatar);
        this.s = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.f6k);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS54S0100000_17(this, 25));
    }

    @Override // com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.DiggBarrageItemView", "com_ss_android_ugc_aweme_interaction_barrage_widget_DiggBarrageItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
