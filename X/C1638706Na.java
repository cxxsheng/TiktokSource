package X;

import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.uikit.rtl.AutoRTLTextView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$GuideType;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.06Na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1638706Na extends RelativeLayout {
    public LottieAnimationView a;
    public View b;
    public AutoRTLTextView c;
    public View d;
    public C06M4 e;
    public String f;
    public Animation g;
    public Animation h;
    public Animation i;
    public Animation j;

    public final void LIZIZ() {
        if (this.g != null || this.i != null) {
            this.d.clearAnimation();
        }
        if (this.h != null || this.j != null) {
            this.b.clearAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        View view = this.d;
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new RunnableC1638906Nc(view), 100L);
        }
    }

    public final void LIZLLL() {
        if (this.g == null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            this.g = alphaAnimation;
            alphaAnimation.setDuration(160L);
        }
        if (this.h == null) {
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
            this.h = alphaAnimation2;
            alphaAnimation2.setDuration(320L);
            this.h.setStartOffset(160L);
        }
        this.d.clearAnimation();
        this.b.clearAnimation();
        this.d.startAnimation(this.g);
        this.b.startAnimation(this.h);
    }

    public final void LJ() {
        if (this.i == null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            this.i = alphaAnimation;
            alphaAnimation.setDuration(160L);
            this.i.setStartOffset(160L);
            this.i.setAnimationListener(new Animation.AnimationListener() { // from class: X.06Nb
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    this.a.d.setVisibility(8);
                    this.a.b.setVisibility(8);
                }
            });
        }
        if (this.j == null) {
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
            this.j = alphaAnimation2;
            alphaAnimation2.setDuration(320L);
        }
        this.d.clearAnimation();
        this.b.clearAnimation();
        this.d.startAnimation(this.i);
        this.b.startAnimation(this.j);
    }

    public void setDestText(String str) {
        AutoRTLTextView autoRTLTextView = this.c;
        if (autoRTLTextView != null) {
            autoRTLTextView.setText(str);
        }
        LiveAccessibilityHelper.LIZ(this.d, str);
    }

    public void setDestTextSize(int i) {
        AutoRTLTextView autoRTLTextView = this.c;
        if (autoRTLTextView != null) {
            autoRTLTextView.setTextSize(1, i);
        }
    }

    public void setClickListener(C06M4 c06m4) {
        this.d.setClickable(true);
        this.e = c06m4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS41S0100000_3(this, 171));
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.SlideGuideView", "com_bytedance_android_livesdk_chatroom_widget_SlideGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setAnimResource(String str) {
        if (this.a == null || TextUtils.isEmpty(str) || str.equals(this.f)) {
            return;
        }
        this.f = str;
        this.a.setAnimation(str);
        this.a.loop(true);
        this.a.playAnimation();
    }

    public void setAnimResourceGecko(String str) {
        if (this.a == null || TextUtils.isEmpty(str) || str.equals(this.f)) {
            return;
        }
        this.f = str;
        OfflineImageUtils offlineImageUtils = OfflineImageUtils.INSTANCE;
        LottieAnimationView lottieAnimationView = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/guideview/");
        sb.append(str);
        offlineImageUtils.loadLottieZipAndPlay(lottieAnimationView, StringBuilderCache.release(sb));
    }

    public final void LIZ(ClearScreenConst$GuideType clearScreenConst$GuideType) {
        int i = C060D.LIZ[clearScreenConst$GuideType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.d.setBackground(getResources().getDrawable(R.color.__res_0x7f061cc5));
                return;
            }
            return;
        }
        this.d.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, 83886080, Integer.MIN_VALUE}));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.addRule(12);
        layoutParams.bottomMargin = C1621630sBy.LIZJ(122.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
    }

    public C1638706Na(Context context) {
        super(context);
        RelativeLayout.inflate(getContext(), R.layout.__res_0x7f0d3e9c, this);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ey2);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e11);
        this.a = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yjb);
        this.c = (AutoRTLTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        if (C1639130seC.LIZ(context)) {
            this.c.setText(R.string.__res_0x7f11af6c);
        } else {
            this.c.setText(R.string.__res_0x7f11af6d);
        }
        LiveAccessibilityHelper.LIZ(this.d, this.c.getText().toString());
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
        if (this.e == null) {
            this.d.setClickable(false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS41S0100000_3(this, 170));
        }
    }

    public void LIZJ(String str, String str2) {
        if (this.a == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.equals(this.f)) {
            return;
        }
        this.f = str;
        this.a.setAnimation(str);
        this.a.setImageAssetsFolder(str2);
        this.a.loop(true);
        this.a.playAnimation();
    }
}
