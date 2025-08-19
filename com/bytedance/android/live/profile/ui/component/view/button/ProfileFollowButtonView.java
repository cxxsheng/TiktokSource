package com.bytedance.android.live.profile.ui.component.view.button;

import X.C0XNL;
import X.C1621630sBy;
import X.C1635900sYz;
import X.C1639130seC;
import X.C1781606rb;
import X.C21097817aX;
import X.C946080acN;
import X.C946090acO;
import X.C953670aoc;
import X.C955110aqw;
import X.C956810atg;
import X.InterfaceC1614280s07;
import X.InterfaceC21062317Nq;
import X.InterfaceC953550aoQ;
import Y.AUListenerS207S0100000_22;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.NinePatchDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileFollowInfo;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.platform.ILiveProfilePlatformService;
import com.bytedance.android.live.profile.ui.util.DressType;
import com.bytedance.android.live.room.api.follow.FollowUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.paas.HostInfoPresenter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes16.dex */
public final class ProfileFollowButtonView extends C946080acN {
    public ConstraintLayout f;
    public TextView g;
    public LinearLayout h;
    public ImageView i;
    public TextView j;
    public ViewGroup k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6042m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6043t;

    @Override // X.C946080acN
    /* renamed from: LJIIIZ */
    public final void LJI(C946090acO data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final List<Animator> getFirstFollowAnimatorsWithFansGroup() {
        return null;
    }

    private final String getFansGroupString() {
        return (String) this.p.getValue();
    }

    private final String getFollowBackString() {
        return (String) this.q.getValue();
    }

    private final String getFollowEachString() {
        return (String) this.r.getValue();
    }

    private final String getFollowString() {
        return (String) this.f6042m.getValue();
    }

    private final String getFollowedString() {
        return (String) this.n.getValue();
    }

    private final String getFollowedWithFansGroupString() {
        return (String) this.o.getValue();
    }

    public final List<Animator> getCancelFollowAnimatorSet() {
        ConstraintLayout constraintLayout = this.f;
        LinearLayout linearLayout = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followLayout");
            constraintLayout = null;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(constraintLayout, "alpha", 0.0f, 1.0f).setDuration(150L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        LinearLayout linearLayout2 = this.h;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
        } else {
            linearLayout = linearLayout2;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(linearLayout, "alpha", 1.0f, 0.0f).setDuration(150L);
        Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{duration, duration2});
    }

    public final List<Animator> getFollowAnimatorSet() {
        ConstraintLayout constraintLayout = this.f;
        LinearLayout linearLayout = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followLayout");
            constraintLayout = null;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(constraintLayout, "alpha", 1.0f, 0.0f).setDuration(150L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        LinearLayout linearLayout2 = this.h;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
        } else {
            linearLayout = linearLayout2;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(linearLayout, "alpha", 0.0f, 1.0f).setDuration(150L);
        Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{duration, duration2});
    }

    public final List<Animator> getSecondFollowAnimatotsWithFansGroup() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS207S0100000_22(this, 3));
        valueAnimatorOfFloat.setDuration(500L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS207S0100000_22(this, 2));
        valueAnimatorOfFloat2.setDuration(500L);
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ValueAnimator[]{valueAnimatorOfFloat, valueAnimatorOfFloat2});
    }

    @Override // X.C946080acN, X.InterfaceC953320ao3
    public final /* bridge */ /* synthetic */ void LJI(Object obj) {
        LJI((C946090acO) obj);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.but.ProfileFollowButtonView", "com_bytedance_android_live_profile_ui_component_view_button_ProfileFollowButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileFollowButtonView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f6042m = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(414));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(415));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(416));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(411));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(412));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(413));
        this.s = R.drawable.__res_0x7f086b07;
    }

    public final void setFansGroupEnhance(boolean z) {
        this.f6043t = z;
        ImageView imageView = null;
        if (z) {
            ImageView imageView2 = this.i;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followedEachIcon");
            } else {
                imageView = imageView2;
            }
            LayoutParamExtensionsKt.LJIILL(imageView, UtilityKotlinExtentionsKt.LJIIJ(24));
            LayoutParamExtensionsKt.LJIIJ(imageView, UtilityKotlinExtentionsKt.LJIIJ(24));
            LayoutParamExtensionsKt.LJIILIIL(imageView, UtilityKotlinExtentionsKt.LJIIJ(4));
            return;
        }
        ImageView imageView3 = this.i;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followedEachIcon");
        } else {
            imageView = imageView3;
        }
        LayoutParamExtensionsKt.LJIILL(imageView, UtilityKotlinExtentionsKt.LJIIJ(16));
        LayoutParamExtensionsKt.LJIIJ(imageView, UtilityKotlinExtentionsKt.LJIIJ(16));
        LayoutParamExtensionsKt.LJIILIIL(imageView, UtilityKotlinExtentionsKt.LJIIJ(0));
    }

    public final void setFansGroupTextOpt(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        if (z) {
            LinearLayout linearLayout = this.l;
            if (linearLayout != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.r6k)) != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
            }
            LinearLayout linearLayout2 = this.l;
            if (linearLayout2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.r6m)) != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            }
            LinearLayout linearLayout3 = this.l;
            if (linearLayout3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id.r6n)) != null) {
                UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                return;
            }
            return;
        }
        LinearLayout linearLayout4 = this.l;
        if (linearLayout4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout4, R.id.r6k)) != null) {
            UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
        LinearLayout linearLayout5 = this.l;
        if (linearLayout5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout5, R.id.r6m)) != null) {
            UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        LinearLayout linearLayout6 = this.l;
        if (linearLayout6 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout6, R.id.r6n)) == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    private final void setFollowBackground(NewProfileUser newProfileUser) {
        C21097817aX c21097817aX;
        IImageModel iImageModelLIZ;
        IImageModel iImageModelLIZ2;
        InterfaceC953550aoQ interfaceC953550aoQJo;
        String str;
        ProfileCustomSkin profileCustomSkin;
        InterfaceC21062317Nq interfaceC21062317NqLIZIZ = C1635900sYz.LIZIZ();
        if (interfaceC21062317NqLIZIZ != null && (interfaceC953550aoQJo = interfaceC21062317NqLIZIZ.jo()) != null) {
            ProfileSkin profileSkin = newProfileUser.mProfileSkin;
            if (profileSkin == null || (profileCustomSkin = profileSkin.skin) == null || (str = profileCustomSkin.dressId) == null) {
                str = "";
            }
            c21097817aX = (C21097817aX) interfaceC953550aoQJo.LIZ(str, Reflection.getOrCreateKotlinClass(C21097817aX.class));
        } else {
            c21097817aX = null;
        }
        final HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r6o);
        if (hSImageView == null) {
            return;
        }
        C955110aqw c955110aqw = C955110aqw.LIZ;
        if (c955110aqw.getValue().LJFF()) {
            iImageModelLIZ = C956810atg.LIZ(newProfileUser, DressType.MainButtonWebp, c21097817aX);
        } else {
            iImageModelLIZ = null;
        }
        if (c955110aqw.getValue().LJ()) {
            iImageModelLIZ2 = C956810atg.LIZ(newProfileUser, DressType.MainButton9Png, c21097817aX);
        } else {
            iImageModelLIZ2 = null;
        }
        if (iImageModelLIZ != null || iImageModelLIZ2 != null) {
            ConstraintLayout constraintLayout = this.f;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followLayout");
                constraintLayout = null;
            }
            constraintLayout.setBackground(null);
            ViewGroup viewGroup = this.k;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            if (iImageModelLIZ != null) {
                ImageLoader.LJIILJJIL(hSImageView, iImageModelLIZ, null, -1, -1, null, null, true);
            } else {
                if (iImageModelLIZ2 == null) {
                    return;
                }
                LiveImageUtils.LIZLLL(iImageModelLIZ2, C1639130seC.LIZ(C1621630sBy.LJI()), new InterfaceC1614280s07() { // from class: X.0aoP
                    @Override // X.InterfaceC1614280s07
                    public final void onFail() {
                    }

                    @Override // X.InterfaceC1614280s07
                    public final void onNewResult(NinePatchDrawable ninePatchDrawable) {
                        hSImageView.setBackgroundDrawable(ninePatchDrawable);
                    }
                });
            }
        }
    }

    @Override // X.C946080acN
    public final void LJ(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ProfilePreInflateUtil.LIZ()) {
            ProfilePreInflateViewInfo profilePreInflateViewInfo = ProfilePreInflateViewInfo.TTLIVE_PROFILE_FOLLOE_BUTTON;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            ProfilePreInflateUtil.LIZJ(profilePreInflateViewInfo, context, layoutInflaterFrom, this, true);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4069, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setContentView((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r6q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r6p), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r6r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r6t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.h = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r6s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r6u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.j = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.l = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r6l);
        if (new SettingKey<Boolean>() { // from class: X.07zY
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7m);
            this.k = viewGroup;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        }
        if (HostInfoPresenter.INSTANCE.isHuoshan()) {
            ConstraintLayout constraintLayout = this.f;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followLayout");
                constraintLayout = null;
            }
            constraintLayout.setBackgroundResource(R.drawable.__res_0x7f08646f);
        }
    }

    public final void LJIIL(int i) {
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        TextView textView = this.g;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("followText");
                            textView = null;
                        }
                        textView.setText(getFollowBackString());
                        ConstraintLayout constraintLayout = this.f;
                        if (constraintLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("followLayout");
                            constraintLayout = null;
                        }
                        constraintLayout.setAlpha(0.0f);
                        ConstraintLayout constraintLayout2 = this.f;
                        if (constraintLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("followLayout");
                        } else {
                            view = constraintLayout2;
                        }
                        UtilityKotlinExtentionsKt.LJIL(view);
                        String followBackString = getFollowBackString();
                        Intrinsics.checkNotNullExpressionValue(followBackString, "<get-followBackString>(...)");
                        setTalkback(followBackString);
                        return;
                    }
                    return;
                }
                TextView textView2 = this.j;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followedText");
                    textView2 = null;
                }
                textView2.setText(getFollowEachString());
                int i2 = this.s;
                ImageView imageView = this.i;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followedEachIcon");
                } else if (i2 != -1) {
                    imageView.setImageResource(i2);
                    UtilityKotlinExtentionsKt.LJIL(imageView);
                } else {
                    UtilityKotlinExtentionsKt.LJIJI(imageView);
                }
                LinearLayout linearLayout = this.h;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
                    linearLayout = null;
                }
                linearLayout.setAlpha(0.0f);
                LinearLayout linearLayout2 = this.h;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
                } else {
                    view = linearLayout2;
                }
                UtilityKotlinExtentionsKt.LJIL(view);
                String followEachString = getFollowEachString();
                Intrinsics.checkNotNullExpressionValue(followEachString, "<get-followEachString>(...)");
                setTalkback(followEachString);
                return;
            }
            TextView textView3 = this.j;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followedText");
                textView3 = null;
            }
            textView3.setText(getFollowedString());
            LinearLayout linearLayout3 = this.h;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
                linearLayout3 = null;
            }
            linearLayout3.setAlpha(0.0f);
            LinearLayout linearLayout4 = this.h;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
                linearLayout4 = null;
            }
            UtilityKotlinExtentionsKt.LJIL(linearLayout4);
            ImageView imageView2 = this.i;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followedEachIcon");
            } else {
                view = imageView2;
            }
            UtilityKotlinExtentionsKt.LJIJI(view);
            String followedString = getFollowedString();
            Intrinsics.checkNotNullExpressionValue(followedString, "<get-followedString>(...)");
            setTalkback(followedString);
            return;
        }
        TextView textView4 = this.g;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followText");
            textView4 = null;
        }
        textView4.setText(getFollowString());
        ConstraintLayout constraintLayout3 = this.f;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followLayout");
            constraintLayout3 = null;
        }
        constraintLayout3.setAlpha(0.0f);
        ConstraintLayout constraintLayout4 = this.f;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followLayout");
        } else {
            view = constraintLayout4;
        }
        UtilityKotlinExtentionsKt.LJIL(view);
        String followString = getFollowString();
        Intrinsics.checkNotNullExpressionValue(followString, "<get-followString>(...)");
        setTalkback(followString);
    }

    public final void LJIILIIL(int i) {
        String followedWithFansGroupString;
        int i2;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        TextView textView = this.g;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("followText");
                            textView = null;
                        }
                        textView.setText(getFollowBackString());
                        ConstraintLayout constraintLayout = this.f;
                        if (constraintLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("followLayout");
                            constraintLayout = null;
                        }
                        UtilityKotlinExtentionsKt.LJIL(constraintLayout);
                        ConstraintLayout constraintLayout2 = this.f;
                        if (constraintLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("followLayout");
                            constraintLayout2 = null;
                        }
                        constraintLayout2.setAlpha(1.0f);
                        LinearLayout linearLayout = this.h;
                        if (linearLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
                        } else {
                            view = linearLayout;
                        }
                        UtilityKotlinExtentionsKt.LJIJJ(view);
                        LinearLayout linearLayout2 = this.l;
                        if (linearLayout2 != null) {
                            UtilityKotlinExtentionsKt.LJIJJ(linearLayout2);
                        }
                        String followBackString = getFollowBackString();
                        Intrinsics.checkNotNullExpressionValue(followBackString, "<get-followBackString>(...)");
                        setTalkback(followBackString);
                        return;
                    }
                    return;
                }
                followedWithFansGroupString = getFollowEachString();
            } else {
                followedWithFansGroupString = getFollowedWithFansGroupString();
            }
            TextView textView2 = this.j;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followedText");
                textView2 = null;
            }
            textView2.setText(followedWithFansGroupString);
            LinearLayout linearLayout3 = this.h;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
                linearLayout3 = null;
            }
            UtilityKotlinExtentionsKt.LJIL(linearLayout3);
            LinearLayout linearLayout4 = this.h;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
                linearLayout4 = null;
            }
            linearLayout4.setAlpha(1.0f);
            ImageView imageView = this.i;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followedEachIcon");
                imageView = null;
            }
            UtilityKotlinExtentionsKt.LJIL(imageView);
            imageView.setBackground(null);
            if (i == 2) {
                i2 = R.drawable.__res_0x7f087055;
            } else {
                i2 = R.drawable.__res_0x7f087056;
            }
            imageView.setImageResource(i2);
            ConstraintLayout constraintLayout3 = this.f;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followLayout");
            } else {
                view = constraintLayout3;
            }
            UtilityKotlinExtentionsKt.LJIJJ(view);
            LinearLayout linearLayout5 = this.l;
            if (linearLayout5 != null) {
                UtilityKotlinExtentionsKt.LJIL(linearLayout5);
            }
            LinearLayout linearLayout6 = this.l;
            if (linearLayout6 != null) {
                linearLayout6.setAlpha(0.0f);
            }
            Intrinsics.checkNotNull(followedWithFansGroupString);
            setTalkback(followedWithFansGroupString);
            return;
        }
        TextView textView3 = this.g;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followText");
            textView3 = null;
        }
        textView3.setText(getFollowString());
        ConstraintLayout constraintLayout4 = this.f;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followLayout");
            constraintLayout4 = null;
        }
        UtilityKotlinExtentionsKt.LJIL(constraintLayout4);
        ConstraintLayout constraintLayout5 = this.f;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followLayout");
            constraintLayout5 = null;
        }
        constraintLayout5.setAlpha(1.0f);
        LinearLayout linearLayout7 = this.h;
        if (linearLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
        } else {
            view = linearLayout7;
        }
        UtilityKotlinExtentionsKt.LJIJJ(view);
        LinearLayout linearLayout8 = this.l;
        if (linearLayout8 != null) {
            UtilityKotlinExtentionsKt.LJIJJ(linearLayout8);
        }
        String followString = getFollowString();
        Intrinsics.checkNotNullExpressionValue(followString, "<get-followString>(...)");
        setTalkback(followString);
    }

    public final void setFollowStatus(int i) {
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        TextView textView = this.g;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("followText");
                            textView = null;
                        }
                        textView.setText(getFollowBackString());
                        ConstraintLayout constraintLayout = this.f;
                        if (constraintLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("followLayout");
                            constraintLayout = null;
                        }
                        UtilityKotlinExtentionsKt.LJIL(constraintLayout);
                        LinearLayout linearLayout = this.h;
                        if (linearLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
                        } else {
                            view = linearLayout;
                        }
                        UtilityKotlinExtentionsKt.LJIJJ(view);
                        LinearLayout linearLayout2 = this.l;
                        if (linearLayout2 != null) {
                            UtilityKotlinExtentionsKt.LJIJJ(linearLayout2);
                        }
                        String followBackString = getFollowBackString();
                        Intrinsics.checkNotNullExpressionValue(followBackString, "<get-followBackString>(...)");
                        setTalkback(followBackString);
                        return;
                    }
                    return;
                }
                if (this.f6043t) {
                    ConstraintLayout constraintLayout2 = this.f;
                    if (constraintLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("followLayout");
                        constraintLayout2 = null;
                    }
                    UtilityKotlinExtentionsKt.LJIJJ(constraintLayout2);
                    LinearLayout linearLayout3 = this.h;
                    if (linearLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
                    } else {
                        view = linearLayout3;
                    }
                    UtilityKotlinExtentionsKt.LJIJJ(view);
                    LinearLayout linearLayout4 = this.l;
                    if (linearLayout4 != null) {
                        UtilityKotlinExtentionsKt.LJIL(linearLayout4);
                    }
                    String fansGroupString = getFansGroupString();
                    Intrinsics.checkNotNullExpressionValue(fansGroupString, "<get-fansGroupString>(...)");
                    setTalkback(fansGroupString);
                    return;
                }
                TextView textView2 = this.j;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followedText");
                    textView2 = null;
                }
                textView2.setText(getFollowEachString());
                ILiveProfilePlatformService iLiveProfilePlatformService = (ILiveProfilePlatformService) ServiceManager.getService(ILiveProfilePlatformService.class);
                if (iLiveProfilePlatformService != null) {
                    iLiveProfilePlatformService.getProfileBtnResource();
                }
                int i2 = this.s;
                ImageView imageView = this.i;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followedEachIcon");
                } else if (i2 != -1) {
                    imageView.setImageResource(i2);
                    UtilityKotlinExtentionsKt.LJIL(imageView);
                } else {
                    UtilityKotlinExtentionsKt.LJIJI(imageView);
                }
                ConstraintLayout constraintLayout3 = this.f;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followLayout");
                    constraintLayout3 = null;
                }
                UtilityKotlinExtentionsKt.LJIJJ(constraintLayout3);
                LinearLayout linearLayout5 = this.h;
                if (linearLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
                } else {
                    view = linearLayout5;
                }
                UtilityKotlinExtentionsKt.LJIL(view);
                LinearLayout linearLayout6 = this.l;
                if (linearLayout6 != null) {
                    UtilityKotlinExtentionsKt.LJIJJ(linearLayout6);
                }
                String followEachString = getFollowEachString();
                Intrinsics.checkNotNullExpressionValue(followEachString, "<get-followEachString>(...)");
                setTalkback(followEachString);
                return;
            }
            if (this.f6043t) {
                ConstraintLayout constraintLayout4 = this.f;
                if (constraintLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followLayout");
                    constraintLayout4 = null;
                }
                UtilityKotlinExtentionsKt.LJIJJ(constraintLayout4);
                LinearLayout linearLayout7 = this.h;
                if (linearLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
                } else {
                    view = linearLayout7;
                }
                UtilityKotlinExtentionsKt.LJIJJ(view);
                LinearLayout linearLayout8 = this.l;
                if (linearLayout8 != null) {
                    UtilityKotlinExtentionsKt.LJIL(linearLayout8);
                }
                String fansGroupString2 = getFansGroupString();
                Intrinsics.checkNotNullExpressionValue(fansGroupString2, "<get-fansGroupString>(...)");
                setTalkback(fansGroupString2);
                return;
            }
            TextView textView3 = this.j;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followedText");
                textView3 = null;
            }
            textView3.setText(getFollowedString());
            ConstraintLayout constraintLayout5 = this.f;
            if (constraintLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followLayout");
                constraintLayout5 = null;
            }
            UtilityKotlinExtentionsKt.LJIJJ(constraintLayout5);
            LinearLayout linearLayout9 = this.h;
            if (linearLayout9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
                linearLayout9 = null;
            }
            UtilityKotlinExtentionsKt.LJIL(linearLayout9);
            ImageView imageView2 = this.i;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followedEachIcon");
            } else {
                view = imageView2;
            }
            UtilityKotlinExtentionsKt.LJIJI(view);
            LinearLayout linearLayout10 = this.l;
            if (linearLayout10 != null) {
                UtilityKotlinExtentionsKt.LJIJJ(linearLayout10);
            }
            String followedString = getFollowedString();
            Intrinsics.checkNotNullExpressionValue(followedString, "<get-followedString>(...)");
            setTalkback(followedString);
            return;
        }
        TextView textView4 = this.g;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followText");
            textView4 = null;
        }
        textView4.setText(getFollowString());
        ConstraintLayout constraintLayout6 = this.f;
        if (constraintLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followLayout");
            constraintLayout6 = null;
        }
        UtilityKotlinExtentionsKt.LJIL(constraintLayout6);
        LinearLayout linearLayout11 = this.h;
        if (linearLayout11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
        } else {
            view = linearLayout11;
        }
        UtilityKotlinExtentionsKt.LJIJJ(view);
        LinearLayout linearLayout12 = this.l;
        if (linearLayout12 != null) {
            UtilityKotlinExtentionsKt.LJIJJ(linearLayout12);
        }
        String followString = getFollowString();
        Intrinsics.checkNotNullExpressionValue(followString, "<get-followString>(...)");
        setTalkback(followString);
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
    /* renamed from: LIZLLL */
    public final void LIZIZ(C946090acO data, NewProfileUser user) {
        int followStatus;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        if (C1781606rb.LIZ.getValue().booleanValue()) {
            FollowUtil.LIZ(user, new ALambdaS906S0100000_22(this, 122));
        } else {
            ProfileFollowInfo profileFollowInfo = user.followInfo;
            if (profileFollowInfo != null) {
                followStatus = (int) profileFollowInfo.getFollowStatus();
            } else {
                followStatus = 0;
            }
            setFollowStatus(followStatus);
        }
        setFollowBackground(user);
    }

    @Override // X.C946080acN
    /* renamed from: LJII */
    public final void LJFF(C946090acO data, ProfileSkin skin) {
        ProfileCustomSkin.SecondaryButtonUI secondaryButtonUI;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(skin, "skin");
        ProfileCustomSkin profileCustomSkin = skin.skin;
        if (profileCustomSkin != null && (secondaryButtonUI = profileCustomSkin.secondaryButtonSkin) != null) {
            String str = secondaryButtonUI.iconColor;
            String str2 = secondaryButtonUI.borderColor;
            String str3 = secondaryButtonUI.backgroundColor;
            LinearLayout linearLayout = this.h;
            LinearLayout linearLayout2 = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
                linearLayout = null;
            }
            C953670aoc.LJFF(linearLayout, str3);
            LinearLayout linearLayout3 = this.h;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
                linearLayout3 = null;
            }
            C953670aoc.LIZJ(linearLayout3, str2);
            LinearLayout linearLayout4 = this.h;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
            } else {
                linearLayout2 = linearLayout4;
            }
            C953670aoc.LJ(linearLayout2, str);
            LinearLayout linearLayout5 = this.l;
            if (linearLayout5 != null) {
                C953670aoc.LJFF(linearLayout5, str3);
                C953670aoc.LIZJ(linearLayout5, str2);
                C953670aoc.LJ(linearLayout5, str);
            }
        }
    }

    @Override // X.C946080acN
    /* renamed from: LJIIJJI */
    public final void LIZ(C946090acO data, NewProfileUser user) {
        TextView textView;
        TextView textView2;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        LinearLayout linearLayout = this.h;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followedLayout");
            linearLayout = null;
        }
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f086470);
        ImageView imageView2 = this.i;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followedEachIcon");
            imageView2 = null;
        }
        imageView2.clearColorFilter();
        TextView textView3 = this.j;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followedText");
            textView3 = null;
        }
        textView3.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062117));
        LinearLayout linearLayout2 = this.l;
        if (linearLayout2 != null) {
            linearLayout2.setBackgroundResource(R.drawable.__res_0x7f086470);
        }
        LinearLayout linearLayout3 = this.l;
        if (linearLayout3 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id.r6k)) != null) {
            imageView.clearColorFilter();
        }
        LinearLayout linearLayout4 = this.l;
        if (linearLayout4 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout4, R.id.r6m)) != null) {
            textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062117));
        }
        LinearLayout linearLayout5 = this.l;
        if (linearLayout5 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout5, R.id.r6n)) != null) {
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062117));
        }
        ConstraintLayout constraintLayout = this.f;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followLayout");
            constraintLayout = null;
        }
        constraintLayout.setBackgroundResource(R.drawable.__res_0x7f08646e);
        ViewGroup viewGroup = this.k;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r6o);
        if (hSImageView != null) {
            C953670aoc.LIZIZ(hSImageView);
            hSImageView.setBackground(null);
        }
        LIZIZ(data, user);
        ProfileSkin profileSkin = user.mProfileSkin;
        if (profileSkin != null) {
            LJFF(data, profileSkin);
        }
    }
}
