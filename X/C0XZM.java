package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import Y.ACListenerS75S0100000_38;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.experiment.ShowSearchIconIInProfilePageV3;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.titlebar.MoleInfo;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;
import com.ss.android.ugc.aweme.profile.ui.view.UnClickableFrameLayout;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.views.RoundedRelativeLayout;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0XZM, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XZM extends C0XZ1 {
    public UnClickableFrameLayout e;
    public RoundedRelativeLayout f;
    public SmartAvatarImageView g;
    public ImageView h;
    public ImageView i;
    public TextView j;
    public TextView k;

    @Override // X.C0XZ1
    public final MoleInfo LJ() {
        return MoleInfo.FOLLOW_CHAT;
    }

    @Override // X.C0XZ1
    public final View LJIIIZ() {
        return this.e;
    }

    @Override // X.C0XZ1
    public final void LJIJ() {
        C19348710g6 c19348710g6LJIIJJI = LJIIJJI();
        if (c19348710g6LJIIJJI != null) {
            LJIJJLI(c19348710g6LJIIJJI.LJJIIJ, c19348710g6LJIIJJI.LJJIIZ);
        }
    }

    @Override // X.C0XZ1
    public final boolean LIZ() {
        if (!LJIILJJIL() && !C1328330kYu.LIZIZ.LJ()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0XZN] */
    @Override // X.C0XZ1
    public final void LJIILIIL() {
        RoundedRelativeLayout roundedRelativeLayout;
        SmartAvatarImageView smartAvatarImageView;
        ImageView imageView;
        ImageView imageView2;
        TextView textView;
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        if (fragmentActivityLIZJ == null) {
            return;
        }
        TextView textView2 = null;
        this.e = new UnClickableFrameLayout(fragmentActivityLIZJ, null);
        LayoutInflater.from(fragmentActivityLIZJ).inflate(R.layout.__res_0x7f0d2b44, this.e);
        UnClickableFrameLayout unClickableFrameLayout = this.e;
        if (unClickableFrameLayout != null) {
            roundedRelativeLayout = (RoundedRelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(unClickableFrameLayout, R.id._0oq_res_0x7f0aadb6);
        } else {
            roundedRelativeLayout = null;
        }
        this.f = roundedRelativeLayout;
        UnClickableFrameLayout unClickableFrameLayout2 = this.e;
        if (unClickableFrameLayout2 != null) {
            smartAvatarImageView = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(unClickableFrameLayout2, R.id._0my_res_0x7f0aad6e);
        } else {
            smartAvatarImageView = null;
        }
        this.g = smartAvatarImageView;
        UnClickableFrameLayout unClickableFrameLayout3 = this.e;
        if (unClickableFrameLayout3 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(unClickableFrameLayout3, R.id._0mz_res_0x7f0aad6f);
        } else {
            imageView = null;
        }
        this.h = imageView;
        UnClickableFrameLayout unClickableFrameLayout4 = this.e;
        if (unClickableFrameLayout4 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(unClickableFrameLayout4, R.id.jbm);
        } else {
            imageView2 = null;
        }
        this.i = imageView2;
        UnClickableFrameLayout unClickableFrameLayout5 = this.e;
        if (unClickableFrameLayout5 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(unClickableFrameLayout5, R.id.jbq);
        } else {
            textView = null;
        }
        this.j = textView;
        UnClickableFrameLayout unClickableFrameLayout6 = this.e;
        if (unClickableFrameLayout6 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(unClickableFrameLayout6, R.id.de0);
        }
        this.k = textView2;
        CoinShareManagerServiceImpl.LJJIJLIJ().LJIILL(new InterfaceC1105210el2() { // from class: X.0XZN
            @Override // X.InterfaceC1104470ejq
            public final void LJFF() {
                ImageView imageView3 = this.a.h;
                if (imageView3 != null) {
                    imageView3.setAlpha(0.0f);
                }
            }

            @Override // X.InterfaceC1104470ejq
            public final void LJIIZILJ(String feedUrl) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(feedUrl, "feedUrl");
                FunctoolsKt.LIZIZ(this);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReplaceStart: coinFollowService mUser.followStatus:");
                C19348710g6 c19348710g6LJIIJJI = this.a.LJIIJJI();
                if (c19348710g6LJIIJJI != null) {
                    numValueOf = Integer.valueOf(c19348710g6LJIIJJI.LJJIIJ);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
            }
        });
        UnClickableFrameLayout unClickableFrameLayout7 = this.e;
        if (unClickableFrameLayout7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(unClickableFrameLayout7, new ACListenerS40S0100000_2(this, 3508));
        }
        C564520LyJ.LIZ(this.j);
        C564520LyJ.LIZ(this.k);
        RoundedRelativeLayout roundedRelativeLayout2 = this.f;
        if (roundedRelativeLayout2 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            LayoutParamExtensionsKt.LIZLLL(roundedRelativeLayout2, ProfileLargeFontModeUtil.LJIIZILJ(28));
        }
        RoundedRelativeLayout roundedRelativeLayout3 = this.f;
        if (roundedRelativeLayout3 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            roundedRelativeLayout3.setBorderRadius(ProfileLargeFontModeUtil.LJIIZILJ(14));
        }
        ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
        profileLargeFontModeUtil.LIZLLL(22, this.g);
        profileLargeFontModeUtil.LIZLLL(12, this.h);
        profileLargeFontModeUtil.LIZLLL(10, this.i);
        TextView textView3 = this.j;
        if (textView3 != null) {
            textView3.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
        }
        TextView textView4 = this.k;
        if (textView4 != null) {
            textView4.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
        }
    }

    public final void LJIJJ(User user) {
        if ((ShowSearchIconIInProfilePageV3.LIZ() == 3 || ShowSearchIconIInProfilePageV3.LIZIZ() || ShowSearchIconIInProfilePageV3.LIZ() == 4 || ShowSearchIconIInProfilePageV3.LIZ() == 1 || ShowSearchIconIInProfilePageV3.LIZ() == 2) && user != null) {
            int iDip2Px = (int) UIUtils.dip2Px(LIZJ(), 22);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(C0W3D.LIZIZ(user)));
            lightenImageRequestBuilderLoad.callerId(FunctoolsKt.LIZIZ(this));
            lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
            lightenImageRequestBuilderLoad.resize(iDip2Px, iDip2Px);
            lightenImageRequestBuilderLoad.LJJIZ = false;
            lightenImageRequestBuilderLoad.into(this.g);
            lightenImageRequestBuilderLoad.display();
        }
    }

    @Override // X.C0XZ1
    public void onEvent(TitleBarEvent event, User user) {
        int followStatus;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event, user);
        int i = C0XVR.LIZ[event.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    CoinShareManagerServiceImpl.LJJIJLIJ().LJIILL(null);
                    return;
                }
                return;
            }
            int followerStatus = 0;
            if (user != null) {
                followStatus = user.getFollowStatus();
                followerStatus = user.getFollowerStatus();
            } else {
                followStatus = 0;
            }
            LJIJJLI(followStatus, followerStatus);
            LJIJJ(user);
            return;
        }
        LJIJJ(user);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, kotlin.Unit] */
    public final void LJIJJLI(int i, int i2) {
        int i3;
        int i4;
        int i5;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        TextView textView;
        String imPigeonText;
        TextView textView2;
        User user;
        User user2;
        RoundedRelativeLayout roundedRelativeLayout;
        FragmentActivity fragmentActivityLIZJ;
        int i6;
        int i7;
        int i8;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams5;
        ViewGroup.MarginLayoutParams marginLayoutParams6;
        if (LIZJ() == null) {
            return;
        }
        TextView textView3 = this.j;
        if (textView3 != null) {
            textView3.setText(ApplicationUtil.INSTANCE.getApplication().getString(R.string.__res_0x7f117650));
        }
        String imPigeonText2 = null;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 4 && (fragmentActivityLIZJ = LIZJ()) != null) {
                    ImageView imageView = this.i;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    TextView textView4 = this.j;
                    if (textView4 != null) {
                        textView4.setVisibility(0);
                    }
                    TextView textView5 = this.k;
                    if (textView5 != null) {
                        textView5.setVisibility(8);
                    }
                    TextView textView6 = this.j;
                    if (textView6 != null) {
                        textView6.setText(R.string.__res_0x7f113291);
                    }
                    TextView textView7 = this.j;
                    if (textView7 != null) {
                        textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLIZJ, R.color.TextPrimary));
                    }
                    TextView textView8 = this.j;
                    if (textView8 != null) {
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        ViewGroup.LayoutParams layoutParams = textView8.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            i6 = marginLayoutParams6.topMargin;
                        } else {
                            i6 = 0;
                        }
                        ViewGroup.LayoutParams layoutParams2 = textView8.getLayoutParams();
                        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                            i7 = marginLayoutParams5.rightMargin;
                        } else {
                            i7 = 0;
                        }
                        ViewGroup.LayoutParams layoutParams3 = textView8.getLayoutParams();
                        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                            i8 = marginLayoutParams4.bottomMargin;
                        } else {
                            i8 = 0;
                        }
                        ViewExtensionFunctionsKt.setMargin(textView8, iRoundToInt, i6, i7, i8);
                    }
                    if (TiktokSkinHelper.isNightMode()) {
                        RoundedRelativeLayout roundedRelativeLayout2 = this.f;
                        if (roundedRelativeLayout2 != null) {
                            roundedRelativeLayout2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLIZJ, R.color.__res_0x7f060040));
                        }
                    } else {
                        RoundedRelativeLayout roundedRelativeLayout3 = this.f;
                        if (roundedRelativeLayout3 != null) {
                            roundedRelativeLayout3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLIZJ, R.color.BGInput));
                        }
                    }
                    RoundedRelativeLayout roundedRelativeLayout4 = this.f;
                    if (roundedRelativeLayout4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundedRelativeLayout4, new ACListenerS57S0100000_20(this, 146));
                    }
                }
            } else {
                FragmentActivity fragmentActivityLIZJ2 = LIZJ();
                if (fragmentActivityLIZJ2 != null) {
                    ImageView imageView2 = this.i;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                    TextView textView9 = this.j;
                    if (textView9 != null) {
                        textView9.setVisibility(8);
                    }
                    if (!IMProxy.get().isImReduction()) {
                        TextView textView10 = this.k;
                        if (textView10 != null) {
                            textView10.setVisibility(0);
                        }
                        TextView textView11 = this.k;
                        if (textView11 != null) {
                            textView11.setEnabled(true);
                        }
                        if (TiktokSkinHelper.isNightMode()) {
                            RoundedRelativeLayout roundedRelativeLayout5 = this.f;
                            if (roundedRelativeLayout5 != null) {
                                roundedRelativeLayout5.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLIZJ2, R.color.__res_0x7f060040));
                            }
                        } else {
                            RoundedRelativeLayout roundedRelativeLayout6 = this.f;
                            if (roundedRelativeLayout6 != null) {
                                roundedRelativeLayout6.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLIZJ2, R.color.BGInput));
                            }
                        }
                        RoundedRelativeLayout roundedRelativeLayout7 = this.f;
                        if (roundedRelativeLayout7 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundedRelativeLayout7, new ACListenerS75S0100000_38(this, 25));
                        }
                    } else {
                        TextView textView12 = this.k;
                        if (textView12 != null) {
                            textView12.setVisibility(8);
                        }
                    }
                }
            }
        } else {
            FragmentActivity fragmentActivityLIZJ3 = LIZJ();
            if (fragmentActivityLIZJ3 != null) {
                ImageView imageView3 = this.i;
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
                TextView textView13 = this.j;
                if (textView13 != null) {
                    textView13.setVisibility(0);
                }
                TextView textView14 = this.k;
                if (textView14 != null) {
                    textView14.setVisibility(8);
                }
                if (i2 == 1 && (textView = this.j) != null) {
                    textView.setText(fragmentActivityLIZJ3.getString(R.string.__res_0x7f113150));
                }
                TextView textView15 = this.j;
                if (textView15 != null) {
                    ViewGroup.LayoutParams layoutParams4 = textView15.getLayoutParams();
                    if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                        i3 = marginLayoutParams3.topMargin;
                    } else {
                        i3 = 0;
                    }
                    ViewGroup.LayoutParams layoutParams5 = textView15.getLayoutParams();
                    if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                        i4 = marginLayoutParams2.rightMargin;
                    } else {
                        i4 = 0;
                    }
                    ViewGroup.LayoutParams layoutParams6 = textView15.getLayoutParams();
                    if ((layoutParams6 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
                        i5 = marginLayoutParams.bottomMargin;
                    } else {
                        i5 = 0;
                    }
                    ViewExtensionFunctionsKt.setMargin(textView15, 0, i3, i4, i5);
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                if (TiktokSkinHelper.isNightMode()) {
                    TextView textView16 = this.j;
                    if (textView16 != null) {
                        textView16.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLIZJ3, R.color.TextPrimary));
                    }
                    RoundedRelativeLayout roundedRelativeLayout8 = this.f;
                    if (roundedRelativeLayout8 != null) {
                        roundedRelativeLayout8.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLIZJ3, R.color.__res_0x7f060040));
                    }
                } else {
                    TextView textView17 = this.j;
                    if (textView17 != null) {
                        textView17.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLIZJ3, R.color.__res_0x7f060156));
                    }
                    RoundedRelativeLayout roundedRelativeLayout9 = this.f;
                    if (roundedRelativeLayout9 != null) {
                        roundedRelativeLayout9.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLIZJ3, R.color.__res_0x7f060018));
                    }
                }
                RoundedRelativeLayout roundedRelativeLayout10 = this.f;
                if (roundedRelativeLayout10 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundedRelativeLayout10, new ACListenerS57S0100000_20(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                }
            }
        }
        RoundedRelativeLayout roundedRelativeLayout11 = this.f;
        if (roundedRelativeLayout11 != null) {
            roundedRelativeLayout11.setVisibility(0);
        }
        RoundedRelativeLayout roundedRelativeLayout12 = this.f;
        if (roundedRelativeLayout12 != null) {
            roundedRelativeLayout12.requestLayout();
        }
        if (C1328330kYu.LIZIZ.LJ() && (roundedRelativeLayout = this.f) != null) {
            roundedRelativeLayout.setVisibility(8);
        }
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            CallResult callResult = callScope2.getCallResult();
            C19348710g6 c19348710g6LJIIJJI = LJIIJJI();
            if (c19348710g6LJIIJJI != null && (user2 = c19348710g6LJIIJJI.LJJLL) != null) {
                imPigeonText = user2.getImPigeonText();
            } else {
                imPigeonText = null;
            }
            if (StringExtKt.isNotNullOrEmpty(imPigeonText) && (textView2 = this.k) != null) {
                C19348710g6 c19348710g6LJIIJJI2 = LJIIJJI();
                if (c19348710g6LJIIJJI2 != null && (user = c19348710g6LJIIJJI2.LJJLL) != null) {
                    imPigeonText2 = user.getImPigeonText();
                }
                textView2.setText(imPigeonText2);
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope2.getCallResult();
    }
}
