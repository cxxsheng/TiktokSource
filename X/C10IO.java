package X;

import Y.ACListenerS57S0100000_20;
import Y.AObjectS158S0100000_20;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.BlueVBrandInfo;
import com.ss.android.ugc.aweme.profile.model.DogCardInfoStruct;
import com.ss.android.ugc.aweme.profile.model.RankingInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameUser;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.settings.CraftsmanBillBoardNewLineExperiment;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10IO, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10IO extends C10TV {
    public View d;
    public DmtTextView e;
    public User f;
    public boolean g;
    public DuxPopover h;
    public boolean i;
    public final int j = R.color.ConstTextInverse;
    public final ViewOnTouchListenerC1222310hnu k = ViewOnTouchListenerC1222310hnu.a;
    public final ACListenerS57S0100000_20 l = new ACListenerS57S0100000_20(this, 144);

    public abstract int LJJZZIII();

    public abstract void LJLIIIL(User user, String str);

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.d;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        LJJZ(null);
    }

    @Override // X.C10TV
    public void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.f = user;
        this.g = false;
        LJJZ(user);
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.f = user;
        this.g = true;
        LJJZ(user);
    }

    public static void LJLI(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("button_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("others_homepage_name_panel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickName", "com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickName", "mobOthersHomepageNamePanelClick", "(Ljava/lang/String;)V", "0");
    }

    public String LJL(User user) {
        if (user != null && UserNameUtils.LIZIZ(user, "profile").length() != 0) {
            return UserNameUtils.LIZIZ(user, "profile");
        }
        return "";
    }

    public final void LJJZ(User user) {
        Boolean boolValueOf;
        boolean zLJLIL;
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI == null) {
            return;
        }
        String strLJL = LJL(user);
        DmtTextView dmtTextView = this.e;
        if (dmtTextView != null) {
            dmtTextView.setText(strLJL);
        }
        if (user != null) {
            LJLIIIL(user, strLJL);
        }
        DmtTextView dmtTextView2 = this.e;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI, this.j));
        }
        if (!TextUtils.isEmpty(strLJL) && user != null) {
            LJJLJ(user);
        }
        C10TZ c10tzLJJIZ = LJJIZ();
        if (c10tzLJJIZ != null) {
            C19295710Ue c19295710Ue = (C19295710Ue) c10tzLJJIZ.LIZLLL(C19295710Ue.class);
            if (c19295710Ue != null) {
                zLJLIL = c19295710Ue.LJLIL(user);
            } else {
                zLJLIL = false;
            }
            boolValueOf = Boolean.valueOf(zLJLIL);
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            DmtTextView dmtTextView3 = this.e;
            if (dmtTextView3 != null) {
                dmtTextView3.setShadowLayer(2.0f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000"));
                return;
            }
            return;
        }
        DmtTextView dmtTextView4 = this.e;
        if (dmtTextView4 == null) {
            return;
        }
        dmtTextView4.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public final void LJJLJLI(String enterMethod) {
        String nickname;
        FragmentActivity fragmentActivityLJJIJIIJI;
        String uid;
        ClipboardManager clipboardManager;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        User user = this.f;
        if (user == null || (nickname = user.getNickname()) == null || (fragmentActivityLJJIJIIJI = LJJIJIIJI()) == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
        User user2 = this.f;
        if (user2 == null || (uid = user2.getUid()) == null) {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("copy_nick_name", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickName", "com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickName", "copyToClipboard", "(Ljava/lang/String;)V", "0");
        try {
            Object systemService = fragmentActivityLJJIJIIJI.getSystemService("clipboard");
            if ((systemService instanceof ClipboardManager) && (clipboardManager = (ClipboardManager) systemService) != null) {
                TMClipboardSuiteAbWrapper.setPrimaryClip(clipboardManager, TokenCert.Companion.with("bpea-profile_copy_name"), ClipData.newPlainText("copy_nick_name", nickname));
                DmtToast.makePositiveToast(fragmentActivityLJJIJIIJI, "已复制用户名字：".concat(nickname)).show();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.nic.pan21", "coptcli2", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    public boolean LJJLJ(final User user) {
        DmtTextView dmtTextView;
        Intrinsics.checkNotNullParameter(user, "user");
        if (!((Boolean) CraftsmanBillBoardNewLineExperiment.LIZ.getValue()).booleanValue() && user.getCraftsmanRankStruct() == null) {
            final BlueVBrandInfo brandInfo = user.getBrandInfo();
            String str = "personal_homepage";
            if (brandInfo != null && brandInfo.getRank() > 0 && brandInfo.getRank() <= 30) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (!C10W6.LJIL(user)) {
                    str = "others_homepage";
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                eventMapBuilderNewBuilder.appendParam("author_id", user.getUid());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_brand_list_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickName", "com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickName", "appendBlueV", "(Lcom/ss/android/ugc/aweme/profile/model/User;)Z", "0");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" T");
                int rank = brandInfo.getRank();
                String tagName = brandInfo.getTagName();
                int displayMaxCount = brandInfo.getDisplayMaxCount();
                ProfileLargeFontModeUtil.LIZ.getClass();
                spannableStringBuilder.setSpan(C2263821DcP.LIZIZ.LJIILIIL(new RankingInfo(rank, displayMaxCount, ProfileLargeFontModeUtil.LJIJJ(), tagName)), 1, 2, 33);
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0YSC
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        String str2;
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        if (C10W6.LJIL(user)) {
                            str2 = "personal_homepage";
                        } else {
                            str2 = "others_homepage";
                        }
                        eventMapBuilderNewBuilder2.appendParam("enter_from", str2);
                        eventMapBuilderNewBuilder2.appendParam("author_id", user.getUid());
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_brand_list_entrance", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickName", "com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickName$appendBlueV$clickableSpan$1", "onClick", "(Landroid/view/View;)V", "0");
                        String cache = SharePrefCache.inst().getBrandScheme().getCache();
                        Intrinsics.checkNotNullExpressionValue(cache, "getCache(...)");
                        C029F c029fLIZ = C029G.LIZ(cache);
                        c029fLIZ.LIZ("brand_category_id", String.valueOf(brandInfo.getCategoryId()));
                        String string = c029fLIZ.LIZIZ().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        if (TextUtils.isEmpty(string)) {
                            return;
                        }
                        C2249061Cth.LIZLLL();
                        C2249061Cth.LJFF.LJIIIZ(string);
                    }
                }, 1, 2, 33);
                DmtTextView dmtTextView2 = this.e;
                if (dmtTextView2 != null) {
                    dmtTextView2.setMovementMethod(LinkMovementMethod.getInstance());
                }
                DmtTextView dmtTextView3 = this.e;
                if (dmtTextView3 != null) {
                    dmtTextView3.append(spannableStringBuilder);
                }
                if ((this instanceof PandaNickNameUser) && (dmtTextView = this.e) != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtTextView, this.k);
                    return true;
                }
                return true;
            }
            final DogCardInfoStruct dogCardInfo = user.getDogCardInfo();
            if (dogCardInfo != null && dogCardInfo.getRank() > 0) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                if (!C10W6.LJIL(user)) {
                    str = "others_homepage";
                }
                eventMapBuilderNewBuilder2.appendParam("enter_from", str);
                eventMapBuilderNewBuilder2.appendParam("author_id", user.getUid());
                eventMapBuilderNewBuilder2.appendParam("rank_type", dogCardInfo.getRankType());
                eventMapBuilderNewBuilder2.appendParam("enter_method", "play_detail");
                eventMapBuilderNewBuilder2.appendParam("label_id", dogCardInfo.getDogCardId());
                eventMapBuilderNewBuilder2.appendParam("label_name", dogCardInfo.getDogCardText());
                eventMapBuilderNewBuilder2.appendParam("uid", AccountProxyService.userService().getCurUserId());
                eventMapBuilderNewBuilder2.appendParam("label_order", dogCardInfo.getRank());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_playlet_tag_entrance", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickName", "com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickName", "appendDogCard", "(Lcom/ss/android/ugc/aweme/profile/model/User;)Z", "0");
                BlueVBrandInfo blueVBrandInfo = new BlueVBrandInfo();
                blueVBrandInfo.setTagName(dogCardInfo.getDogCardText());
                blueVBrandInfo.setRank(dogCardInfo.getRank());
                blueVBrandInfo.setDisplayMaxCount(10);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(" T");
                int rank2 = blueVBrandInfo.getRank();
                String tagName2 = blueVBrandInfo.getTagName();
                int displayMaxCount2 = blueVBrandInfo.getDisplayMaxCount();
                ProfileLargeFontModeUtil.LIZ.getClass();
                spannableStringBuilder2.setSpan(C2263821DcP.LIZIZ.LJIILIIL(new RankingInfo(rank2, displayMaxCount2, ProfileLargeFontModeUtil.LJIJJ(), tagName2)), 1, 2, 33);
                spannableStringBuilder2.setSpan(new ClickableSpan() { // from class: X.10IL
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        String str2;
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        if (NoDoubleClickUtils.isDoubleClick(widget)) {
                            return;
                        }
                        EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                        if (C10W6.LJIL(user)) {
                            str2 = "personal_homepage";
                        } else {
                            str2 = "others_homepage";
                        }
                        eventMapBuilderNewBuilder3.appendParam("enter_from", str2);
                        eventMapBuilderNewBuilder3.appendParam("author_id", user.getUid());
                        eventMapBuilderNewBuilder3.appendParam("enter_method", "play_detail");
                        eventMapBuilderNewBuilder3.appendParam("label_id", dogCardInfo.getDogCardId());
                        eventMapBuilderNewBuilder3.appendParam("label_name", dogCardInfo.getDogCardText());
                        eventMapBuilderNewBuilder3.appendParam("uid", AccountProxyService.userService().getCurUserId());
                        eventMapBuilderNewBuilder3.appendParam("label_order", dogCardInfo.getRank());
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_playlet_tag_entrance", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickName", "com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickName$appendDogCard$clickableSpan$1", "onClick", "(Landroid/view/View;)V", "0");
                        C2249061Cth.LIZLLL();
                        C2249061Cth.LJFF.LJIIIZ(dogCardInfo.getRankSchema());
                    }
                }, 1, 2, 33);
                DmtTextView dmtTextView4 = this.e;
                if (dmtTextView4 != null) {
                    dmtTextView4.setMovementMethod(LinkMovementMethod.getInstance());
                }
                DmtTextView dmtTextView5 = this.e;
                if (dmtTextView5 != null) {
                    dmtTextView5.append(spannableStringBuilder2);
                }
                DmtTextView dmtTextView6 = this.e;
                if (dmtTextView6 != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtTextView6, this.k);
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C10TV
    public View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        DmtTextView dmtTextView;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup instanceof LinearLayout) {
            this.d = PandaViewUtils.LJII(activity, LJJZZIII(), LJJJLIIL());
            if (!LJJJLIIL()) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(DuxUnitExtensionKt.dp2px(16), DuxUnitExtensionKt.dp2px(12), DuxUnitExtensionKt.dp2px(16), DuxUnitExtensionKt.dp2px(0));
                viewGroup.addView(this.d, layoutParams);
            } else {
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams2.topMargin = DuxUnitExtensionKt.dp2px(10);
                viewGroup.addView(this.d, layoutParams2);
            }
            View view = this.d;
            if (view != null) {
                dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_5_res_0x7f0a7879);
            } else {
                dmtTextView = null;
            }
            this.e = dmtTextView;
            C556160Lkp.LIZ.LJJIIJ(C08CP.LIZ(new ALambdaS904S0100000_20(this, 273)), new AObjectS158S0100000_20(this, 76));
            return this.d;
        }
        "rootView is Illegal".toString();
        throw new IllegalArgumentException("rootView is Illegal");
    }
}
