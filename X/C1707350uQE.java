package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uQE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707350uQE extends C2140108Jw {
    public View c;
    public AvatarImageView d;
    public DmtTextView e;
    public final SessionInfo f;

    public final AvatarImageView getIvAtAllAvatar() {
        return this.d;
    }

    public final View getIvSelectedStatus() {
        return this.c;
    }

    public final DmtTextView getTvAtByGroup() {
        return this.e;
    }

    public final void E1() {
        String conversationId;
        Boolean boolValueOf;
        SessionInfo sessionInfo = this.f;
        Boolean boolValueOf2 = null;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        SessionInfo sessionInfo2 = this.f;
        if (sessionInfo2 != null) {
            boolValueOf = Boolean.valueOf(sessionInfo2.getFromHalfScreen());
        } else {
            boolValueOf = null;
        }
        SessionInfo sessionInfo3 = this.f;
        if (sessionInfo3 != null) {
            boolValueOf2 = Boolean.valueOf(sessionInfo3.getChatWallpaperSet());
        }
        if (C1722330uoO.LIZJ(boolValueOf, boolValueOf2, conversationId)) {
            DmtTextView dmtTextView = this.e;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(-1);
            }
            AvatarImageView avatarImageView = this.d;
            if (avatarImageView != null) {
                avatarImageView.setImageResource(R.drawable.im_ic_at_all_chat_full_bg);
                return;
            }
            return;
        }
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            DmtTextView dmtTextView2 = this.e;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.TextPrimary));
            }
            AvatarImageView avatarImageView2 = this.d;
            if (avatarImageView2 == null) {
                return;
            }
            avatarImageView2.setImageResource(R.drawable.im_ic_at_all_new);
            return;
        }
        DmtTextView dmtTextView3 = this.e;
        if (dmtTextView3 != null) {
            dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.TextPrimary));
        }
        AvatarImageView avatarImageView3 = this.d;
        if (avatarImageView3 == null) {
            return;
        }
        avatarImageView3.setImageResource(R.drawable.im_ic_at_all);
    }

    public final void setIvAtAllAvatar(AvatarImageView avatarImageView) {
        this.d = avatarImageView;
    }

    public final void setIvSelectedStatus(View view) {
        this.c = view;
    }

    public final void setTvAtByGroup(DmtTextView dmtTextView) {
        this.e = dmtTextView;
    }

    public final void D1(boolean z) {
        int i;
        View view = this.c;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        if (z) {
            AvatarImageView avatarImageView = this.d;
            if (avatarImageView != null) {
                avatarImageView.setAlpha(0.5f);
                return;
            }
            return;
        }
        AvatarImageView avatarImageView2 = this.d;
        if (avatarImageView2 == null) {
            return;
        }
        avatarImageView2.setAlpha(1.0f);
    }

    @Override // X.C2140108Jw, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.gr.v.AtByGroupItemViewHorizontal", "com_ss_android_ugc_aweme_im_business_group_view_AtByGroupItemViewHorizontal_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1707350uQE(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = (SessionInfo) InjectionViewModelKt.LIZIZ(context, "sessionInfo");
    }
}
