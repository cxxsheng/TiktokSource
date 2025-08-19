package X;

import Y.AUListenerS190S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileFollowInfo;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0acM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946070acM extends C946080acN {
    public ImageView f;
    public TextView g;
    public TextView h;
    public boolean i;
    public boolean j;

    @Override // X.C946080acN
    /* renamed from: LJIIIZ */
    public final void LJI(C946090acO data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    private final int getButtonWidth() {
        LinearLayout.LayoutParams layoutParams;
        int iLJIIJJI;
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 instanceof LinearLayout.LayoutParams) {
            layoutParams = (LinearLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        if (layoutParams == null || (iLJIIJJI = (int) UtilityKotlinExtentionsKt.LJIIJJI(layoutParams.width)) <= 0) {
            return 36;
        }
        return iLJIIJJI;
    }

    public final List<Animator> getCancelFollowAnimatorSet() {
        TextView textView = this.g;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fansText");
            textView = null;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.0f).setDuration(150L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        return CollectionsKt__CollectionsJVMKt.listOf(duration);
    }

    public final List<Animator> getFollowAnimatorSet() {
        TextView textView = this.g;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fansText");
            textView = null;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f).setDuration(150L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        return CollectionsKt__CollectionsJVMKt.listOf(duration);
    }

    public final List<Animator> getSecondFollowAnimatotsWithFansGroup() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(UtilityKotlinExtentionsKt.LJIIJ(-36), UtilityKotlinExtentionsKt.LJIIJ(6));
        valueAnimatorOfInt.addUpdateListener(new AUListenerS190S0100000_2(this, 3));
        valueAnimatorOfInt.setDuration(500L);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS190S0100000_2(this, 2));
        valueAnimatorOfFloat.setDuration(500L);
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ValueAnimator[]{valueAnimatorOfInt, valueAnimatorOfFloat});
    }

    public final void setFansGroupEnhance(boolean z) {
        this.i = z;
    }

    public final void setFansGroupTextOpt(boolean z) {
        this.j = z;
    }

    @Override // X.C946080acN, X.InterfaceC953320ao3
    public final /* bridge */ /* synthetic */ void LJI(Object obj) {
        LJI((C946090acO) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C946070acM(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setTalkback(String str) {
        setContentDescription(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ac23, str));
    }

    @Override // X.C946080acN, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.but.ProfileFansGroupButtonView", "com_bytedance_android_live_profile_ui_component_view_button_ProfileFansGroupButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C946080acN
    public final void LJ(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ProfilePreInflateUtil.LIZ()) {
            ProfilePreInflateViewInfo profilePreInflateViewInfo = ProfilePreInflateViewInfo.TTLIVE_PROFILE_FANS_GROUP_BUTTON;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            ProfilePreInflateUtil.LIZJ(profilePreInflateViewInfo, context, layoutInflaterFrom, this, true);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4068, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setContentView((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }

    public final List<Animator> LJIIL(final int i) {
        final boolean z;
        if (i != 2 && i != 1) {
            z = false;
        } else {
            z = true;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(UtilityKotlinExtentionsKt.LJIIJ(6), -UtilityKotlinExtentionsKt.LJIIJ(getButtonWidth()));
        valueAnimatorOfInt.addUpdateListener(new AUListenerS190S0100000_2(this, 1));
        valueAnimatorOfInt.setDuration(500L);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0ZRV
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.LJIILIIL(i, z);
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    C946070acM c946070acM = this.a;
                    marginLayoutParams.leftMargin = -UtilityKotlinExtentionsKt.LJIIJ(36);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c946070acM, marginLayoutParams);
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS190S0100000_2(this, 0));
        valueAnimatorOfFloat.setDuration(500L);
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ValueAnimator[]{valueAnimatorOfInt, valueAnimatorOfFloat});
    }

    @Override // X.C946080acN, X.InterfaceC953320ao3
    public final /* bridge */ /* synthetic */ void LIZ(Object obj, NewProfileUser newProfileUser) {
        LIZ((C946090acO) obj, newProfileUser);
    }

    @Override // X.C946080acN, X.InterfaceC953320ao3
    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, NewProfileUser newProfileUser) {
        LIZIZ((C946090acO) obj, newProfileUser);
    }

    @Override // X.C946080acN, X.InterfaceC953320ao3
    public final /* bridge */ /* synthetic */ void LJFF(Object obj, ProfileSkin profileSkin) {
        LJFF((C946090acO) obj, profileSkin);
    }

    @Override // X.C946080acN
    /* renamed from: LJII */
    public final void LJFF(C946090acO data, ProfileSkin skin) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(skin, "skin");
        super.LJFF(data, skin);
    }

    @Override // X.C946080acN
    /* renamed from: LIZLLL */
    public final void LIZIZ(C946090acO data, NewProfileUser user) {
        int followStatus;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        boolean zIsFollowing = user.isFollowing();
        ProfileFollowInfo profileFollowInfo = user.followInfo;
        if (profileFollowInfo != null) {
            followStatus = (int) profileFollowInfo.getFollowStatus();
        } else {
            followStatus = 0;
        }
        LJIILIIL(followStatus, zIsFollowing);
    }

    @Override // X.C946080acN
    /* renamed from: LJIIJJI */
    public final void LIZ(C946090acO data, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        getContentView().setBackgroundResource(R.drawable.__res_0x7f086470);
        ImageView imageView = this.f;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fansIcon");
            imageView = null;
        }
        imageView.clearColorFilter();
        ImageView imageView2 = this.f;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fansIcon");
            imageView2 = null;
        }
        imageView2.setImageResource(R.drawable.__res_0x7f086aa0);
        TextView textView2 = this.g;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fansText");
            textView2 = null;
        }
        textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062117));
        TextView textView3 = this.h;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fansTextV2");
        } else {
            textView = textView3;
        }
        textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062117));
        LIZIZ(data, user);
        ProfileSkin profileSkin = user.mProfileSkin;
        if (profileSkin != null) {
            LJFF(data, profileSkin);
        }
    }

    public final void LJIILIIL(int i, boolean z) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout.LayoutParams layoutParams3;
        LinearLayout.LayoutParams layoutParams4;
        int i2;
        LinearLayout.LayoutParams layoutParams5;
        ImageView imageView = null;
        if (this.i && z) {
            ViewGroup.LayoutParams layoutParams6 = getLayoutParams();
            if ((layoutParams6 instanceof LinearLayout.LayoutParams) && (layoutParams5 = (LinearLayout.LayoutParams) layoutParams6) != null) {
                layoutParams5.weight = 0.0f;
                layoutParams5.width = UtilityKotlinExtentionsKt.LJIIJ(36);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams5);
            }
            TextView textView = this.g;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fansText");
                textView = null;
            }
            UtilityKotlinExtentionsKt.LJIJI(textView);
            TextView textView2 = this.g;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fansText");
                textView2 = null;
            }
            textView2.setAlpha(0.0f);
            TextView textView3 = this.h;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fansTextV2");
                textView3 = null;
            }
            UtilityKotlinExtentionsKt.LJIJI(textView3);
            TextView textView4 = this.h;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fansTextV2");
                textView4 = null;
            }
            textView4.setAlpha(0.0f);
            ImageView imageView2 = this.f;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fansIcon");
                imageView2 = null;
            }
            UtilityKotlinExtentionsKt.LJIL(imageView2);
            ImageView imageView3 = this.f;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fansIcon");
            } else {
                imageView = imageView3;
            }
            if (i == 2) {
                i2 = R.drawable.__res_0x7f087055;
            } else {
                i2 = R.drawable.__res_0x7f087056;
            }
            imageView.setImageResource(i2);
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a30c);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            setTalkback(strLJJIII);
            return;
        }
        if (this.j) {
            if (z) {
                ViewGroup.LayoutParams layoutParams7 = getLayoutParams();
                if ((layoutParams7 instanceof LinearLayout.LayoutParams) && (layoutParams4 = (LinearLayout.LayoutParams) layoutParams7) != null) {
                    layoutParams4.weight = 1.0f;
                    layoutParams4.width = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams4);
                }
                TextView textView5 = this.h;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fansTextV2");
                    textView5 = null;
                }
                UtilityKotlinExtentionsKt.LJIL(textView5);
                TextView textView6 = this.h;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fansTextV2");
                    textView6 = null;
                }
                textView6.setAlpha(1.0f);
                TextView textView7 = this.g;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fansText");
                    textView7 = null;
                }
                UtilityKotlinExtentionsKt.LJIJI(textView7);
                TextView textView8 = this.g;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fansText");
                    textView8 = null;
                }
                textView8.setAlpha(0.0f);
                ImageView imageView4 = this.f;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fansIcon");
                } else {
                    imageView = imageView4;
                }
                UtilityKotlinExtentionsKt.LJIJI(imageView);
            } else {
                ViewGroup.LayoutParams layoutParams8 = getLayoutParams();
                if ((layoutParams8 instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams8) != null) {
                    layoutParams3.weight = 0.0f;
                    layoutParams3.width = UtilityKotlinExtentionsKt.LJIIJ(54);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams3);
                }
                TextView textView9 = this.h;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fansTextV2");
                    textView9 = null;
                }
                UtilityKotlinExtentionsKt.LJIL(textView9);
                TextView textView10 = this.h;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fansTextV2");
                    textView10 = null;
                }
                textView10.setAlpha(1.0f);
                TextView textView11 = this.g;
                if (textView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fansText");
                    textView11 = null;
                }
                UtilityKotlinExtentionsKt.LJIJI(textView11);
                TextView textView12 = this.g;
                if (textView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fansText");
                    textView12 = null;
                }
                textView12.setAlpha(0.0f);
                ImageView imageView5 = this.f;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fansIcon");
                } else {
                    imageView = imageView5;
                }
                UtilityKotlinExtentionsKt.LJIJI(imageView);
            }
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a307);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            setTalkback(strLJJIII2);
            return;
        }
        if (z) {
            ViewGroup.LayoutParams layoutParams9 = getLayoutParams();
            if ((layoutParams9 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams9) != null) {
                layoutParams2.weight = 1.0f;
                layoutParams2.width = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams2);
            }
            TextView textView13 = this.g;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fansText");
                textView13 = null;
            }
            UtilityKotlinExtentionsKt.LJIL(textView13);
            TextView textView14 = this.g;
            if (textView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fansText");
                textView14 = null;
            }
            textView14.setAlpha(1.0f);
            TextView textView15 = this.h;
            if (textView15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fansTextV2");
                textView15 = null;
            }
            UtilityKotlinExtentionsKt.LJIJI(textView15);
            TextView textView16 = this.h;
            if (textView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fansTextV2");
                textView16 = null;
            }
            textView16.setAlpha(0.0f);
            ImageView imageView6 = this.f;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fansIcon");
                imageView6 = null;
            }
            UtilityKotlinExtentionsKt.LJIL(imageView6);
            ImageView imageView7 = this.f;
            if (imageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fansIcon");
            } else {
                imageView = imageView7;
            }
            imageView.setImageResource(R.drawable.__res_0x7f087054);
            return;
        }
        ViewGroup.LayoutParams layoutParams10 = getLayoutParams();
        if ((layoutParams10 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams10) != null) {
            layoutParams.weight = 0.0f;
            layoutParams.width = UtilityKotlinExtentionsKt.LJIIJ(36);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        }
        TextView textView17 = this.g;
        if (textView17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fansText");
            textView17 = null;
        }
        UtilityKotlinExtentionsKt.LJIJI(textView17);
        TextView textView18 = this.g;
        if (textView18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fansText");
            textView18 = null;
        }
        textView18.setAlpha(0.0f);
        TextView textView19 = this.h;
        if (textView19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fansTextV2");
            textView19 = null;
        }
        UtilityKotlinExtentionsKt.LJIJI(textView19);
        TextView textView20 = this.h;
        if (textView20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fansTextV2");
            textView20 = null;
        }
        textView20.setAlpha(0.0f);
        ImageView imageView8 = this.f;
        if (imageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fansIcon");
            imageView8 = null;
        }
        UtilityKotlinExtentionsKt.LJIL(imageView8);
        ImageView imageView9 = this.f;
        if (imageView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fansIcon");
        } else {
            imageView = imageView9;
        }
        imageView.setImageResource(R.drawable.__res_0x7f087054);
    }
}
