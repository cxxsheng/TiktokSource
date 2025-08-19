package com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong;

import X.C0CID;
import X.C0CIO;
import X.C0XNL;
import X.C1621630sBy;
import X.C665160PwF;
import X.C665170PwG;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class RequestSongAvatarMicSeatView extends FrameLayout {
    public View a;
    public TextView b;
    public LinkMicQuickInteractView c;
    public C665170PwG d;
    public int e;
    public ILinkPlayerInfoBridge f;
    public Boolean g;
    public boolean h;

    public final ILinkPlayerInfoBridge getMCurPositionInfo() {
        return this.f;
    }

    private final int getCurGoldMicrophoneNum() {
        C0CIO currentMicInfo = getCurrentMicInfo();
        if (currentMicInfo != null) {
            return currentMicInfo.LIZIZ;
        }
        return 0;
    }

    private final C0CIO getCurrentMicInfo() {
        ConcurrentHashMap<String, C0CIO> concurrentHashMapBl1;
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null) {
            concurrentHashMapBl1 = interactiveSongContextLIZIZ.bl1();
        } else {
            concurrentHashMapBl1 = null;
        }
        String currentUserId = getCurrentUserId();
        if (concurrentHashMapBl1 == null) {
            return null;
        }
        return concurrentHashMapBl1.get(currentUserId);
    }

    private final String getCurrentUserId() {
        IBaseUser user;
        String idString;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.f;
        if (iLinkPlayerInfoBridge == null || (user = iLinkPlayerInfoBridge.getUser()) == null || (idString = user.getIdString()) == null) {
            return "";
        }
        return idString;
    }

    public final void LIZLLL() {
        int curGoldMicrophoneNum = getCurGoldMicrophoneNum();
        if (curGoldMicrophoneNum != this.e) {
            if (curGoldMicrophoneNum > 999) {
                curGoldMicrophoneNum = 999;
            }
            LIZ(curGoldMicrophoneNum);
        }
    }

    public final void setMCurPositionInfo(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        this.f = iLinkPlayerInfoBridge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestSongAvatarMicSeatView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = -1;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.sea388.lay1.interactivesong.RequestSongAvatarMicSeatView", "com_bytedance_android_live_liveinteract_chatroom_chatroom_seat_layer_interactivesong_RequestSongAvatarMicSeatView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(final int i) {
        AnimatorSet animatorSet;
        this.e = i;
        LJ(i);
        final C665170PwG c665170PwG = this.d;
        if (c665170PwG != null && c665170PwG.LIZJ == 0) {
            final ALambdaS899S0100000_15 aLambdaS899S0100000_15 = new ALambdaS899S0100000_15(this, 119);
            AnimatorSet animatorSet2 = c665170PwG.LIZIZ;
            if (animatorSet2 != null && animatorSet2.isStarted() && (animatorSet = c665170PwG.LIZIZ) != null) {
                animatorSet.end();
            }
            c665170PwG.LIZIZ = null;
            c665170PwG.LIZJ = 1;
            c665170PwG.LIZIZ = new AnimatorSet();
            final C665160PwF c665160PwF = c665170PwG.LIZ;
            c665160PwF.getClass();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1);
            valueAnimatorOfInt.setDuration(350L);
            valueAnimatorOfInt.setStartDelay(0L);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0PwE
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    c665160PwF.LIZIZ.clearAnimation();
                    c665160PwF.LIZJ.clearAnimation();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    c665160PwF.LIZ.setText(String.valueOf(i));
                }
            });
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.play(valueAnimatorOfInt);
            AnimatorSet animatorSet4 = c665170PwG.LIZIZ;
            if (animatorSet4 != null) {
                animatorSet4.play(animatorSet3);
            }
            AnimatorSet animatorSet5 = c665170PwG.LIZIZ;
            if (animatorSet5 != null) {
                TimonTransmit.android_animation_Animator_addListener(animatorSet5, new AnimatorListenerAdapter() { // from class: X.0PwD
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C665170PwG c665170PwG2 = c665170PwG;
                        c665170PwG2.LIZIZ = null;
                        c665170PwG2.LIZJ = 0;
                        aLambdaS899S0100000_15.invoke(Integer.valueOf(i));
                    }
                });
            }
            AnimatorSet animatorSet6 = c665170PwG.LIZIZ;
            if (animatorSet6 != null) {
                animatorSet6.start();
            }
        }
    }

    public final void LIZIZ(ILinkPlayerInfoBridge positionInfo) {
        TextView textView;
        AnimatorSet animatorSet;
        Intrinsics.checkNotNullParameter(positionInfo, "positionInfo");
        this.f = positionInfo;
        int curGoldMicrophoneNum = getCurGoldMicrophoneNum();
        LJ(curGoldMicrophoneNum);
        C665170PwG c665170PwG = this.d;
        if (c665170PwG != null) {
            AnimatorSet animatorSet2 = c665170PwG.LIZIZ;
            if (animatorSet2 != null && animatorSet2.isStarted() && (animatorSet = c665170PwG.LIZIZ) != null) {
                animatorSet.end();
            }
            c665170PwG.LIZIZ = null;
            C665160PwF c665160PwF = c665170PwG.LIZ;
            c665160PwF.LIZ.setCurrentText("0");
            View nextView = c665160PwF.LIZ.getNextView();
            if ((nextView instanceof TextView) && (textView = (TextView) nextView) != null) {
                textView.setText("0");
            }
            c665170PwG.LIZ.LIZ.setCurrentText(String.valueOf(curGoldMicrophoneNum));
        }
        LIZLLL();
    }

    public final void LJ(int i) {
        ImageView staticBg;
        if (this.h) {
            return;
        }
        if (i > 0) {
            LinkMicQuickInteractView linkMicQuickInteractView = this.c;
            if (linkMicQuickInteractView != null) {
                linkMicQuickInteractView.getMainContainer().setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0864cf));
                linkMicQuickInteractView.getExtraContainer().setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0864d0));
                linkMicQuickInteractView.setTextColor("#673405");
            }
            View view = this.a;
            if (view != null) {
                view.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086caf));
            }
            TextView textView = this.b;
            if (textView != null) {
                textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06222d));
            }
        } else {
            LinkMicQuickInteractView linkMicQuickInteractView2 = this.c;
            if (linkMicQuickInteractView2 != null) {
                linkMicQuickInteractView2.getMainContainer().setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0864d2));
                linkMicQuickInteractView2.getExtraContainer().setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0864d3));
                linkMicQuickInteractView2.setTextColor("#494949");
            }
            View view2 = this.a;
            if (view2 != null) {
                view2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086cb0));
            }
            TextView textView2 = this.b;
            if (textView2 != null) {
                textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06222e));
            }
        }
        LinkMicQuickInteractView linkMicQuickInteractView3 = this.c;
        if (linkMicQuickInteractView3 != null && (staticBg = linkMicQuickInteractView3.getStaticBg()) != null) {
            staticBg.setVisibility(8);
        }
    }

    public final void LIZJ(Context context, LinkMicQuickInteractView linkMicQuickInteractView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean bool = this.g;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return;
        }
        this.g = bool2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4117, this, true);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v37);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fg2);
        this.d = new C665170PwG(this);
        this.c = linkMicQuickInteractView;
        View view = this.a;
        if (view != null) {
            view.setScaleX(0.8f);
        }
        View view2 = this.a;
        if (view2 != null) {
            view2.setScaleY(0.8f);
        }
        if (linkMicQuickInteractView != null) {
            ALambdaS540S0200000_15 aLambdaS540S0200000_15 = new ALambdaS540S0200000_15(this, linkMicQuickInteractView, 13);
            ALambdaS540S0200000_15 aLambdaS540S0200000_152 = new ALambdaS540S0200000_15(linkMicQuickInteractView, this, 14);
            linkMicQuickInteractView.y = aLambdaS540S0200000_15;
            linkMicQuickInteractView.z = aLambdaS540S0200000_152;
        }
    }
}
