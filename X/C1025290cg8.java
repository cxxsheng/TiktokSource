package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.familiar.friends_story.ui.widget.NewFriendNoticeView;
import com.ss.android.ugc.aweme.familiar.notice.exp.ImmerseFriendsRequestNoticeBottomSettings;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cg8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1025290cg8 extends C1025260cg5 {
    public final C119U LIZLLL;

    @Override // X.C1025260cg5
    public final int LIZJ() {
        return UnitUtils.dp2px(4.0d);
    }

    @Override // X.C1025260cg5
    public final void LJ() {
        C1024770cfI c1024770cfIVf0;
        InterfaceC1024630cf4 interfaceC1024630cf4LIZLLL = C1025110cfq.LIZLLL();
        if (interfaceC1024630cf4LIZLLL != null && (c1024770cfIVf0 = interfaceC1024630cf4LIZLLL.vf0()) != null) {
            c1024770cfIVf0.LJIIIIZZ(false);
        }
    }

    @Override // X.C1025260cg5
    public final void LJFF() {
        boolean z;
        C1024770cfI c1024770cfIVf0;
        C119Z c119z = C119Z.LIZ;
        if (C119Z.LJII() > 0) {
            z = true;
        } else {
            z = false;
        }
        C119U c119u = this.LIZLLL;
        if (c119u != null) {
            c119u.LJI(new C118D(z, FamiliarTabService.INSTANCE.baseService().LLILZIL()));
        }
        InterfaceC1024630cf4 interfaceC1024630cf4LIZLLL = C1025110cfq.LIZLLL();
        if (interfaceC1024630cf4LIZLLL != null && (c1024770cfIVf0 = interfaceC1024630cf4LIZLLL.vf0()) != null) {
            c1024770cfIVf0.LJIIIIZZ(true);
        }
    }

    @Override // X.C1025260cg5
    public final void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setVisibility(0);
        view.setAlpha(1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.119U, android.view.View] */
    public C1025290cg8(ViewStub viewStub) {
        final Context context;
        ViewGroup viewGroup;
        super(viewStub);
        View view = this.LIZJ;
        if (view != null && (context = view.getContext()) != null) {
            ?? r2 = new NewFriendNoticeView(context) { // from class: X.119U
                @Override // com.ss.android.ugc.aweme.familiar.friends_story.ui.widget.NewFriendNoticeView
                public final void LIZLLL() {
                    DuxAvatar avatarView = getAvatarView();
                    if (avatarView != null) {
                        avatarView.setAvatar(R.drawable.__res_0x7f081cf3);
                    }
                }

                @Override // com.ss.android.ugc.aweme.familiar.friends_story.ui.widget.NewFriendNoticeView
                public final void LJ() {
                    DuxAvatar avatarView = getAvatarView();
                    if (avatarView != null) {
                        avatarView.setAvatar(R.drawable.__res_0x7f081cf5);
                    }
                }

                private final int getBottomBgColor() {
                    boolean z;
                    String strLJFF = ImmerseFriendsRequestNoticeBottomSettings.LIZ().LJFF();
                    if (strLJFF != null && strLJFF.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060bbe);
                    }
                    try {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJFF);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.fri2.ui.w.imm15", "gbotbgcol", "java/lang/Exception", ProfileManager.VERSION);
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060bbe);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, null, 0);
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // com.ss.android.ugc.aweme.familiar.friends_story.ui.widget.NewFriendNoticeView, android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.fri2.ui.w.imm15", "com_ss_android_ugc_aweme_familiar_friends_story_ui_widget_ImmerseNewFriendNoticeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // com.ss.android.ugc.aweme.familiar.friends_story.ui.widget.NewFriendNoticeView
                public final void LIZ(boolean z) {
                    boolean z2;
                    GradientDrawable gradientDrawable;
                    DuxTextView.TextSpec textSpec;
                    DuxAvatar.AvatarSize avatarSize;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    C118D c118d = this.f;
                    if (c118d != null && !c118d.LIZIZ) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2 && (!C119X.LIZ() || !z)) {
                        DuxAvatar avatarView = getAvatarView();
                        if (avatarView != null) {
                            NewFriendNoticeView.LIZJ(avatarView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060bbf), 4.0d, 4.0d, 4.0d, 4.0d, DuxAvatar.AvatarSize.DP_16);
                        }
                        DuxTextView textView = getTextView();
                        if (textView != null) {
                            textView.setTextSpec(DuxTextView.TextSpec.P2S);
                        }
                        ViewGroup containerView = getContainerView();
                        if (containerView != null) {
                            containerView.setPadding(0, 0, UnitUtils.dp2px(8.0d), 0);
                        }
                        setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f081d1e));
                    } else {
                        DuxAvatar avatarView2 = getAvatarView();
                        if (avatarView2 != null) {
                            int bottomBgColor = getBottomBgColor();
                            double dLIZJ = ImmerseFriendsRequestNoticeBottomSettings.LIZ().LIZJ();
                            double dLIZLLL = ImmerseFriendsRequestNoticeBottomSettings.LIZ().LIZLLL();
                            double dLIZIZ = ImmerseFriendsRequestNoticeBottomSettings.LIZ().LIZIZ();
                            double dLIZ = ImmerseFriendsRequestNoticeBottomSettings.LIZ().LIZ();
                            int iLJ = ImmerseFriendsRequestNoticeBottomSettings.LIZ().LJ();
                            if (iLJ != 24) {
                                if (iLJ != 32) {
                                    if (iLJ != 36) {
                                        avatarSize = DuxAvatar.AvatarSize.DP_24;
                                    } else {
                                        avatarSize = DuxAvatar.AvatarSize.DP_36;
                                    }
                                } else {
                                    avatarSize = DuxAvatar.AvatarSize.DP_32;
                                }
                            } else {
                                avatarSize = DuxAvatar.AvatarSize.DP_24;
                            }
                            NewFriendNoticeView.LIZJ(avatarView2, bottomBgColor, dLIZJ, dLIZLLL, dLIZIZ, dLIZ, avatarSize);
                        }
                        DuxTextView textView2 = getTextView();
                        if (textView2 != null) {
                            int iLJII = ImmerseFriendsRequestNoticeBottomSettings.LIZ().LJII();
                            if (iLJII != 14) {
                                if (iLJII != 15) {
                                    if (iLJII != 17) {
                                        textSpec = DuxTextView.TextSpec.P1S;
                                    } else {
                                        textSpec = DuxTextView.TextSpec.H3S;
                                    }
                                } else {
                                    textSpec = DuxTextView.TextSpec.H4S;
                                }
                            } else {
                                textSpec = DuxTextView.TextSpec.P1S;
                            }
                            textView2.setTextSpec(textSpec);
                        }
                        ViewGroup containerView2 = getContainerView();
                        if (containerView2 != null) {
                            containerView2.setPadding(0, 0, UnitUtils.dp2px(ImmerseFriendsRequestNoticeBottomSettings.LIZ().LJI()), 0);
                        }
                        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f081d1d);
                        if ((drawable instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawable) != null) {
                            gradientDrawable.setColor(getBottomBgColor());
                        }
                        setBackground(drawable);
                    }
                    DuxImageView iconView = getIconView();
                    if (iconView != null) {
                        ViewGroup.LayoutParams layoutParams = iconView.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams.width = UnitUtils.sp2px(14.0d);
                            marginLayoutParams.height = UnitUtils.sp2px(14.0d);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(iconView, marginLayoutParams);
                        }
                    }
                }
            };
            this.LIZLLL = r2;
            View view2 = this.LIZJ;
            if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != 0) {
                viewGroup.addView(r2);
            }
        }
    }

    @Override // X.C1025260cg5
    public final void LIZ(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.animate().alpha(0.0f).setDuration(300L).setInterpolator(new C1383480lzr()).withEndAction(new Runnable() { // from class: X.0cg9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setVisibility(8);
            }
        }).start();
    }
}
