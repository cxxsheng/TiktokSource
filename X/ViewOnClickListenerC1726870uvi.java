package X;

import Y.AUListenerS209S0100000_24;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.exview.ExViewStub;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.0uvi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class ViewOnClickListenerC1726870uvi extends ExViewStub implements View.OnClickListener {
    public final SessionInfo a;
    public final String b;
    public final int c;
    public DmtTextView d;
    public DmtTextView e;
    public DmtTextView f;
    public AnimatorSet g;
    public int h;
    public boolean i;
    public ConstraintLayout j;
    public Drawable k;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d16af;
    }

    public final int LIZJ() {
        if (this.b == null) {
            return 0;
        }
        int i = this.h;
        if (i > 0) {
            return i;
        }
        DmtTextView dmtTextView = this.f;
        if (dmtTextView != null) {
            this.h = ((int) UIUtils.dip2Px(dmtTextView.getContext(), 111.0f)) + new StaticLayout(this.b, dmtTextView.getPaint(), this.c - ((int) UIUtils.dip2Px(dmtTextView.getContext(), 32.0f)), Layout.Alignment.ALIGN_CENTER, 1.0f, UIUtils.dip2Px(dmtTextView.getContext(), 2.0f), false).getHeight();
        }
        return this.h;
    }

    public final void LIZLLL() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.g;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.g) != null) {
            animatorSet.end();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(LIZJ(), 0);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS209S0100000_24(this, 30));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getParentView(), "alpha", 1.0f, 0.0f);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(objectAnimatorOfFloat);
        animatorSet3.playTogether(valueAnimatorOfInt);
        this.g = animatorSet3;
        AnimatorSet duration = animatorSet3.setDuration(50L);
        if (duration != null) {
            TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0ctk
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.setVisibility(8);
                    this.a.getClass();
                }
            });
            duration.setInterpolator(new InterpolatorC827910WTa(0.32f, 0.94f, 0.6f, 1.0f));
            duration.start();
        }
    }

    public final void LJFF() {
        String conversationId;
        String uniqueId;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo sessionInfo = this.a;
        Integer numValueOf = null;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII != null) {
            if (conversationLJII.isSingleChat()) {
                SessionInfo sessionInfo2 = this.a;
                Intrinsics.checkNotNull(sessionInfo2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
                IMUser fromUser = ((SingleSessionInfo) sessionInfo2).getFromUser();
                Activity activityLJ = C1740710vI2.LJ();
                if (fromUser != null) {
                    uniqueId = fromUser.getUniqueId();
                } else {
                    uniqueId = null;
                }
                SessionInfo sessionInfo3 = this.a;
                if (sessionInfo3 != null) {
                    numValueOf = Integer.valueOf(sessionInfo3.getChatType());
                }
                ConversationExtKt.LLJJJJLIIL(conversationLJII, activityLJ, fromUser, uniqueId, numValueOf, null, null, null);
                return;
            }
            conversationLJII.isGroupChat();
        }
    }

    @Override // com.ss.android.ugc.exview.ExViewStub, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.exview.ExViewStub, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        EventBusWrapper.unregister(this);
    }

    public final void LJ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("event_type", eventType);
        C1866710yZG.LJFF("seduce_user_warn_window", c1849320y7D.builder());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C558270LoE e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.a.isSameConversation(e.LIZ) && !this.a.getFromHalfScreen()) {
            if (e.LIZIZ) {
                ConstraintLayout constraintLayout = this.j;
                if (constraintLayout != null) {
                    constraintLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(constraintLayout.getContext(), R.color.__res_0x7f060eb0));
                    return;
                }
                return;
            }
            ConstraintLayout constraintLayout2 = this.j;
            if (constraintLayout2 == null) {
                return;
            }
            constraintLayout2.setBackground(this.k);
        }
    }

    public final void LJI(long j) {
        AnimatorSet animatorSet;
        tryInflate();
        AnimatorSet animatorSet2 = this.g;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.g) != null) {
            animatorSet.end();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, LIZJ());
        valueAnimatorOfInt.addUpdateListener(new AUListenerS209S0100000_24(this, 31));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getParentView(), "alpha", 0.0f, 1.0f);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(objectAnimatorOfFloat);
        animatorSet3.playTogether(valueAnimatorOfInt);
        this.g = animatorSet3;
        AnimatorSet duration = animatorSet3.setDuration(j);
        if (duration != null) {
            TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0ctj
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.getClass();
                    View parentView = this.a.getParentView();
                    if (parentView != null) {
                        parentView.setAlpha(1.0f);
                    }
                }
            });
            duration.setInterpolator(new LinearInterpolator());
            duration.start();
        }
    }

    public void onClick(View view) {
        String conversationId;
        String conversationId2;
        ViewEventTracker.onViewClick(view);
        if (view != null) {
            int id = view.getId();
            if (id == R.id._259_res_0x7f0abd1e) {
                LJFF();
                View parentView = getParentView();
                if (parentView != null) {
                    parentView.setVisibility(8);
                }
                SessionInfo sessionInfo = this.a;
                if (sessionInfo != null && (conversationId2 = sessionInfo.getConversationId()) != null) {
                    C1754050vdY.LJ().LJZL(conversationId2, null);
                }
                LJ("complain");
                return;
            }
            if (id != R.id._2jf_res_0x7f0ab987) {
                return;
            }
            LIZLLL();
            SessionInfo sessionInfo2 = this.a;
            if (sessionInfo2 != null && (conversationId = sessionInfo2.getConversationId()) != null) {
                C1754050vdY.LJ().LJZL(conversationId, null);
            }
            LJ("ok");
        }
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Drawable background = null;
        if (parentView instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) parentView;
        } else {
            constraintLayout = null;
        }
        this.j = constraintLayout;
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id._259_res_0x7f0abd1e);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id._2jf_res_0x7f0ab987);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tv_desc);
        this.f = dmtTextView;
        if (dmtTextView != null) {
            dmtTextView.setText(this.b);
        }
        DmtTextView dmtTextView2 = this.e;
        if (dmtTextView2 != null) {
            boolean zLJIILJJIL = C1865790yXm.LJIILJJIL();
            if (zLJIILJJIL) {
                i = R.drawable.im_btn_bg_clickable;
            } else {
                i = R.drawable.im_btn_bg_clickable_bottom;
            }
            dmtTextView2.setBackgroundResource(i);
            Resources resources = dmtTextView2.getResources();
            if (zLJIILJJIL) {
                i2 = R.color.TextPrimary;
            } else {
                i2 = R.color.__res_0x7f0600fd;
            }
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, this);
            C1720800ulv.LIZIZ(dmtTextView2);
        }
        DmtTextView dmtTextView3 = this.d;
        if (dmtTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView3, this);
            C1720800ulv.LIZIZ(dmtTextView3);
        }
        ConstraintLayout constraintLayout3 = this.j;
        if (constraintLayout3 != null) {
            background = constraintLayout3.getBackground();
        }
        this.k = background;
        if (C1722330uoO.LIZ(Boolean.valueOf(this.a.getFromHalfScreen()), this.a.getConversationId()) && (constraintLayout2 = this.j) != null) {
            constraintLayout2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(constraintLayout2.getContext(), R.color.__res_0x7f060eb0));
        }
        parentView.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1726870uvi(ViewStub viewStub, SessionInfo sessionInfo, String str, int i) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.a = sessionInfo;
        this.b = str;
        this.c = i;
        this.h = -1;
        this.i = true;
    }
}
