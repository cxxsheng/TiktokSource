package X;

import O.O;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS40S0200000_28;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.profile.model.LongVideoStruct;
import com.ss.android.ugc.aweme.profile.model.PublishRemindInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserRipEntryStruct;
import com.ss.android.ugc.aweme.profile.model.VSStruct;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaComponentKey;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.settings.MemorialFlowerAnimateUrlSetting;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Qx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19287210Qx extends C10TV {
    public static final int l = PandaViewUtils.LJIIL(16.0f);

    /* renamed from: m, reason: collision with root package name */
    public static final int f3915m = PandaViewUtils.LJIIL(10.0f);
    public LinearLayout d;
    public boolean e;
    public ViewStub f;
    public View g;
    public View h;
    public LinearLayout i;
    public LinearLayout j;
    public View k;

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaHeaderContainerA";
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.d;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        LJJLJ(null);
        ViewUtils.LJ(this.i);
        ViewUtils.LJ(this.j);
        LinearLayout linearLayout = this.i;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        LinearLayout linearLayout2 = this.j;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout2);
        }
        ViewUtils.LJ(this.h);
        ViewUtils.LJ(this.k);
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        LJJLJ(user);
    }

    public final void LJJLJ(User user) {
        if (user == null) {
            View view = this.g;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        HotListStruct hotListStruct = user.getmHotListStruct();
        if (hotListStruct != null && this.f != null) {
            if (hotListStruct.getType() == 0) {
                View view2 = this.g;
                if (view2 != null) {
                    view2.setVisibility(8);
                    return;
                }
                return;
            }
            if (user.getProfileDisabledComponents() != null && user.getProfileDisabledComponents().contains(PandaComponentKey.banner_hotlist.getValue())) {
                View view3 = this.g;
                if (view3 != null) {
                    view3.setVisibility(8);
                    return;
                }
                return;
            }
            if (this.g == null) {
                this.f.setLayoutResource(R.layout.__res_0x7f0d2bc5);
                this.g = this.f.inflate();
            }
            this.g.setVisibility(0);
            FrescoHelper.bindImage((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.m5r), hotListStruct.getImageUrl());
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id._2ft_res_0x7f0ab8f2);
            if (textView != null) {
                textView.setText(hotListStruct.getTitile());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new ACListenerS40S0200000_28(this, hotListStruct, 17));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_method", "official_account_entrance");
            eventMapBuilderNewBuilder.appendParam("enter_from", LJJIJL());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_hot_search_board", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderContainerA", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderContainerA", "displayHotSpotRank", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
            return;
        }
        View view4 = this.g;
        if (view4 != null) {
            view4.setVisibility(8);
        }
    }

    @Override // X.C10TV
    public final void LJJJZ(final User user) {
        int iDip2Px;
        LongVideoStruct longVideoStruct;
        float f;
        PublishRemindInfo publishRemindInfo;
        int i;
        int i2;
        String str;
        boolean z;
        float f2;
        int iDip2Px2;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        String string;
        LJJLJ(user);
        String str2 = null;
        if (user != null && user.getVsPersonal() != null) {
            if (user.getProfileDisabledComponents() != null && user.getProfileDisabledComponents().contains(PandaComponentKey.banner_vs.getValue())) {
                ViewUtils.LJ(this.i);
            } else {
                ViewUtils.LJIILLIIL(this.i);
                VSStruct vsPersonal = user.getVsPersonal();
                if (LJJJJLL() != null) {
                    str = LJJJJLL().LJI;
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(vsPersonal.banner_schema)) {
                    String string2 = vsPersonal.banner_schema;
                    String uid = user.getUid();
                    if (string2 != null && string2.length() != 0 && uid != null && uid.length() != 0) {
                        string2 = Uri.parse(string2).buildUpon().appendQueryParameter("uid", uid).appendQueryParameter("previous_page", str).build().toString();
                    }
                    C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
                    if (string2 != null && string2.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    String str3 = "";
                    if (!z && c19348710g6LJJJJLL != null && (aweme = c19348710g6LJJJJLL.LIZIZ) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getDouPlusType() == 2) {
                        Uri.Builder builderAppendQueryParameter = Uri.parse(string2).buildUpon().appendQueryParameter("creative_id", awemeRawAdLIZIZ.getCreativeIdStr());
                        Long adId = awemeRawAdLIZIZ.getAdId();
                        if (adId == null || (string = adId.toString()) == null) {
                            string = "";
                        }
                        string2 = builderAppendQueryParameter.appendQueryParameter("ad_id", string).appendQueryParameter("is_other_channel", "dou_plus").appendQueryParameter("log_extra", awemeRawAdLIZIZ.getLogExtra()).appendQueryParameter("enter_from_dou_plus", ProfileManager.VERSION).build().toString();
                    }
                    if (LJJIJIIJI() != null) {
                        FragmentActivity context = LJJIJIIJI();
                        BasePandaFragment lifecycleOwner = LJJJIL();
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                        if (string2 != null) {
                            str3 = string2;
                        }
                        C10RG c10rg = new C10RG(context, lifecycleOwner, str3);
                        HybridCard hybridCard = c10rg.a;
                        InterfaceC19287310Qy anonymousClass0571 = c10rg;
                        if (hybridCard == null) {
                            anonymousClass0571 = new AnonymousClass0571(context, lifecycleOwner, string2);
                        }
                        if (anonymousClass0571.getSelf() != null) {
                            FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
                            if (fragmentActivityLJJIJIIJI == null) {
                                iDip2Px2 = 0;
                            } else {
                                if (C10W6.LJJIFFI(user)) {
                                    f2 = 74.0f;
                                } else if (C10W6.LJJI(user)) {
                                    f2 = 46.0f;
                                } else {
                                    f2 = 0.0f;
                                }
                                iDip2Px2 = (int) UIUtils.dip2Px(fragmentActivityLJJIJIIJI, f2);
                            }
                            if (LJJJLIIL() && this.i.getChildCount() > 0) {
                                ViewGroup.LayoutParams layoutParams = anonymousClass0571.getSelf().getLayoutParams();
                                if (layoutParams != null) {
                                    layoutParams.height = iDip2Px2;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(anonymousClass0571.getSelf(), layoutParams);
                                    this.i.setVisibility(0);
                                }
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.i);
                                LinearLayout linearLayout = this.i;
                                FragmentActivity context2 = LJJIJIIJI();
                                Intrinsics.checkNotNullParameter(context2, "context");
                                int iDip2Px3 = (int) UIUtils.dip2Px(context2, 2.0f);
                                FragmentActivity context3 = LJJIJIIJI();
                                Intrinsics.checkNotNullParameter(context3, "context");
                                linearLayout.setPadding(0, iDip2Px3, 0, (int) UIUtils.dip2Px(context3, 2.0f));
                                this.i.addView(anonymousClass0571.getSelf(), new LinearLayout.LayoutParams(-1, iDip2Px2));
                            }
                            anonymousClass0571.LIZ(string2);
                        }
                    }
                }
            }
        } else {
            ViewUtils.LJ(this.i);
        }
        if (C19287110Qw.LIZJ(user, LJJJLIIL())) {
            ViewUtils.LJ(this.j);
        } else if (user.getProfileDisabledComponents() != null && user.getProfileDisabledComponents().contains(PandaComponentKey.banner_lvideo.getValue())) {
            ViewUtils.LJ(this.j);
        } else {
            ViewUtils.LJIILLIIL(this.j);
            LongVideoStruct longVideoStruct2 = user.getLongVideoStruct();
            if (LJJJJLL() != null) {
                str2 = LJJJJLL().LJI;
            }
            if (longVideoStruct2 != null && !TextUtils.isEmpty(longVideoStruct2.guideSchema)) {
                String strLIZLLL = C19287110Qw.LIZLLL(longVideoStruct2.guideSchema, user.getUid(), str2, C19287110Qw.LIZIZ(user), String.valueOf(longVideoStruct2.guideType), LJJJLIIL());
                if (LJJIJIIJI() != null) {
                    FragmentActivity context4 = LJJIJIIJI();
                    BasePandaFragment lifecycleOwner2 = LJJJIL();
                    String uid2 = user.getUid();
                    Intrinsics.checkNotNullParameter(context4, "context");
                    Intrinsics.checkNotNullParameter(lifecycleOwner2, "lifecycleOwner");
                    C1154640g2l c1154640g2l = new C1154640g2l(context4, lifecycleOwner2, uid2);
                    c1154640g2l.getSelf();
                    FragmentActivity fragmentActivityLJJIJIIJI2 = LJJIJIIJI();
                    if (fragmentActivityLJJIJIIJI2 != null && (longVideoStruct = user.longVideoStruct) != null) {
                        int i3 = longVideoStruct.guideType;
                        if (i3 != 1) {
                            if (i3 != 2) {
                                f = 0.0f;
                            } else {
                                f = 74.0f;
                            }
                        } else {
                            f = 46.0f;
                        }
                        iDip2Px = (int) UIUtils.dip2Px(fragmentActivityLJJIJIIJI2, f);
                    } else {
                        iDip2Px = 0;
                    }
                    if (LJJJLIIL() && this.j.getChildCount() > 0) {
                        c1154640g2l.getSelf();
                        ViewGroup.LayoutParams layoutParams2 = c1154640g2l.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.height = iDip2Px;
                            c1154640g2l.getSelf();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1154640g2l, layoutParams2);
                            this.j.setVisibility(0);
                        }
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.j);
                        this.j.setPadding(0, PandaViewUtils.LJIIL(2.0f), 0, PandaViewUtils.LJIIL(2.0f));
                        LinearLayout linearLayout2 = this.j;
                        c1154640g2l.getSelf();
                        linearLayout2.addView(c1154640g2l, new LinearLayout.LayoutParams(-1, iDip2Px));
                    }
                    c1154640g2l.LIZ(strLIZLLL);
                }
            }
        }
        if (this.h != null && user != null && !user.isBlock() && user.getUseRipEntry() != null) {
            if (user.getProfileDisabledComponents() != null && user.getProfileDisabledComponents().contains(PandaComponentKey.banner_rip.getValue())) {
                ViewUtils.LJ(this.h);
            } else {
                ViewUtils.LJIILLIIL(this.h);
                LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id.fss);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id.fst);
                textView.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJIIJI(), android.R.color.transparent));
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
                eventMapBuilderNewBuilder.appendParam("enter_from", LJJIJL());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("memorial_account_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderContainerA", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderContainerA", "showIfNeedDeceasedBanner", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
                if (!this.e) {
                    lottieAnimationView.setAnimationFromUrl((String) MemorialFlowerAnimateUrlSetting.LIZ.getValue());
                    this.e = true;
                }
                Keva repo = Keva.getRepo("repo_deceased_banner_click_status");
                new StringBuilder();
                if (!repo.getBoolean(O.C(AccountProxyService.userService().getCurUserId(), user.getUid()), false)) {
                    lottieAnimationView.setMinAndMaxFrame(0, 75);
                } else {
                    lottieAnimationView.setMinAndMaxFrame(178, 268);
                }
                lottieAnimationView.setRepeatCount(-1);
                lottieAnimationView.removeAllAnimatorListeners();
                lottieAnimationView.playAnimation();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(lottieAnimationView, new ACListenerS18S0200000_4(user, this, 310));
                final UserRipEntryStruct useRipEntry = user.getUseRipEntry();
                new StringBuilder();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(O.C(useRipEntry.getTextBeforeLink(), useRipEntry.getTextLink(), useRipEntry.getTextAfterLink()));
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.08e4
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint textPaint) {
                        textPaint.setUnderlineText(false);
                    }

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View view) {
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("enter_from", this.c.LJJIJL());
                        eventMapBuilderNewBuilder2.appendParam("to_user_id", user.getUid());
                        eventMapBuilderNewBuilder2.appendParam("click_position", "account");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("memorial_account_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderContainerA", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderContainerA$2", "onClick", "(Landroid/view/View;)V", "0");
                        SmartRouter.buildRoute(this.c.LJJIJIIJI(), useRipEntry.getLinkUrl()).open();
                    }
                }, useRipEntry.getTextBeforeLink().length(), useRipEntry.getTextBeforeLink().length() + useRipEntry.getTextLink().length(), 17);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJIJIIJI(), R.color.__res_0x7f060180)), useRipEntry.getTextBeforeLink().length(), useRipEntry.getTextBeforeLink().length() + useRipEntry.getTextLink().length(), 17);
                textView.setText(spannableStringBuilder);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
        } else {
            ViewUtils.LJ(this.h);
        }
        if (this.k == null || user == null || ((user.getUseRipEntry() != null && !user.isBlock()) || (publishRemindInfo = user.publishRemindInfo) == null || !publishRemindInfo.isPunish || publishRemindInfo.banType != 2 || ((LJJJLIIL() && C236700p0.LIZ) || (!LJJJLIIL() && C236900p2.LIZ)))) {
            ViewUtils.LJ(this.k);
            return;
        }
        if (user.getProfileDisabledComponents() != null && user.getProfileDisabledComponents().contains(PandaComponentKey.banner_punish.getValue())) {
            ViewUtils.LJ(this.k);
            return;
        }
        ViewUtils.LJIILLIIL(this.k);
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id.bm2);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id.bm4);
        View view = this.k;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.topMargin = UnitUtils.dp2px(8.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, marginLayoutParams);
        }
        this.k.setVisibility(0);
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder2.appendParam("to_user_id", user.getUid());
        eventMapBuilderNewBuilder2.appendParam("enter_from", LJJIJL());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail_punish_pub", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderContainerA", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderContainerA", "showIfNeedPunishInfo", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
        textView2.setText(user.publishRemindInfo.promptBar.content);
        if (TiktokSkinHelper.isNightMode()) {
            i = R.drawable.__res_0x7f084f9f;
        } else {
            i = R.drawable.__res_0x7f084fa0;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(i);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ViewUtils.getActivity(this.k), R.color.__res_0x7f0600fd));
        if (user.publishRemindInfo.promptBar.linkIndex < 0) {
            return;
        }
        SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id.bm0);
        if (TiktokSkinHelper.isNightMode()) {
            i2 = R.drawable.__res_0x7f084f9d;
        } else {
            i2 = R.drawable.__res_0x7f084f9e;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(i2);
        lightenImageRequestBuilderLoad2.into(smartImageView2);
        lightenImageRequestBuilderLoad2.display();
        ACListenerS40S0200000_28 aCListenerS40S0200000_28 = new ACListenerS40S0200000_28(this, user, 18);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, aCListenerS40S0200000_28);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, aCListenerS40S0200000_28);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView2, aCListenerS40S0200000_28);
        smartImageView2.setVisibility(0);
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity fragmentActivity) {
        if (viewGroup != null && (viewGroup instanceof LinearLayout)) {
            this.d = (LinearLayout) viewGroup;
            viewGroup.addView(PandaViewUtils.LJII(LJJIJIIJI(), R.layout.__res_0x7f0d2b88, LJJJLIIL()));
            this.f = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ksb);
            this.i = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.eyp);
            this.j = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.eyq);
            this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.fsv);
            this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.bm3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id.fsu).setVisibility(8);
            if (this.h.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.h.getLayoutParams();
                int i = l;
                int i2 = f3915m;
                marginLayoutParams.setMargins(i, i2, i, i2);
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id.fsr).getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id.fsr).getLayoutParams()).setMargins(0, 0, 0, 0);
            }
            ProfileLargeFontModeUtil.LIZ.LIZLLL(48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id.fss));
            ((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id.fst)).setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id.bm1).setVisibility(8);
            if (this.k.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.k.getLayoutParams();
                int i3 = l;
                int i4 = f3915m;
                marginLayoutParams2.setMargins(i3, i4, i3, i4);
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id.bmz).getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id.bmz).getLayoutParams()).setMargins(0, 0, 0, 0);
            }
            return this.d;
        }
        throw new IllegalArgumentException("rootView is Illegal");
    }
}
