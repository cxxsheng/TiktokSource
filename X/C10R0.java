package X;

import Y.ACListenerS42S0100000_4;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.ProfileHeaderSpaceUIOptExp;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaComponentKey;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.settings.ProfileClearMob;
import com.ss.android.ugc.aweme.profile.ui.header.ProfileSignatureView;
import com.ss.android.ugc.aweme.profile.util.ProfileDynamicTextHelper;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.HintBar;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.10R0, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10R0 extends C10TV implements Observer<PandaEventViewModel.PageVisibleChangedEvent> {
    public View d;
    public ProfileSignatureView e;
    public User f;
    public boolean g;
    public boolean h = true;
    public final String i = AccountProxyService.userService().getCurUserId();

    public void LJJZZIII(View view) {
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        View view = this.d;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            return null;
        }
        return view;
    }

    public final ProfileSignatureView LJJZ() {
        ProfileSignatureView profileSignatureView = this.e;
        if (profileSignatureView != null) {
            return profileSignatureView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileSignatureView");
        return null;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        this.h = true;
        LJJZ().setVisible(false);
        ProfileSignatureView profileSignatureViewLJJZ = LJJZ();
        profileSignatureViewLJJZ.c = false;
        profileSignatureViewLJJZ.r = false;
        profileSignatureViewLJJZ.b = false;
        profileSignatureViewLJJZ.d = false;
        profileSignatureViewLJJZ.a = false;
        profileSignatureViewLJJZ.e = null;
        profileSignatureViewLJJZ.w = profileSignatureViewLJJZ.v;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean zIsVisible;
        PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = (PandaEventViewModel.PageVisibleChangedEvent) obj;
        if (pageVisibleChangedEvent != null) {
            zIsVisible = pageVisibleChangedEvent.isVisible();
        } else {
            zIsVisible = true;
        }
        this.g = zIsVisible;
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.f = user;
        this.h = false;
        LJJLJ(user.getFollowStatus(), user.getSignature(), user.getSignatureExtraList(), user);
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.f = user;
        this.h = true;
        LJJLJ(user.getFollowStatus(), user.getSignature(), user.getSignatureExtraList(), user);
    }

    public int LJJLJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        int iIntValue = 0;
        if (((Number) ProfileLargeFontRefineExp.LIZ.getValue()).intValue() == 2) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            if (ProfileLargeFontModeUtil.LJIL()) {
                return 3;
            }
        }
        Integer num = user.signatureDisplayLines;
        if (num != null) {
            iIntValue = num.intValue();
        }
        return iIntValue - 1;
    }

    @Override // X.C10TV
    public View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        FrameLayout.LayoutParams layoutParams;
        int iLJIILIIL;
        ProfileSignatureView profileSignatureViewLJJZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup != null) {
            this.d = viewGroup;
            FrameLayout frameLayout = new FrameLayout(activity);
            IPadUIService.Companion companion = IPadUIService.LIZ;
            if (companion.getInstance().LJIILJJIL()) {
                layoutParams = new FrameLayout.LayoutParams(-2, -2);
            } else {
                layoutParams = new FrameLayout.LayoutParams(-1, -2);
            }
            final ProfileSignatureView profileSignatureView = new ProfileSignatureView(activity, null);
            profileSignatureView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.TextPrimary));
            if (ProfileLargeFontRefineExp.LIZ()) {
                iLJIILIIL = ProfileLargeFontModeUtil.LIZ.LIZIZ(14, 2, 3);
            } else {
                ProfileLargeFontModeUtil.LIZ.getClass();
                iLJIILIIL = ProfileLargeFontModeUtil.LJIILIIL(14);
            }
            profileSignatureView.setTextSize(0, iLJIILIIL);
            profileSignatureView.setLineSpacing(PandaViewUtils.LJIIL(2.0f), 1.0f);
            LayoutParamExtensionsKt.LJII(0, profileSignatureView);
            LayoutParamExtensionsKt.setLayoutMarginLeft(profileSignatureView, PandaViewUtils.LJIIL(16.0f));
            LayoutParamExtensionsKt.LJFF(profileSignatureView, PandaViewUtils.LJIIL(16.0f));
            ViewCompat.setAccessibilityDelegate(profileSignatureView, new AccessibilityDelegateCompat() { // from class: X.10R2
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final boolean performAccessibilityAction(View host, int i, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    if (i == 16) {
                        this.a.LJJZZIII(host);
                        return true;
                    }
                    return super.performAccessibilityAction(host, i, bundle);
                }
            });
            profileSignatureView.setListener(new C10R9() { // from class: X.10R3
                @Override // X.C10R9
                public final void LIZLLL(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    this.LIZ.LJJZZIII(view);
                }

                @Override // X.C10R9
                public final void LIZ(final boolean z) {
                    final C10R0 c10r0 = this.LIZ;
                    final String uid = profileSignatureView.getUid();
                    if (!c10r0.h) {
                        TimonTransmit.android_view_View_post(c10r0.LJJZ(), new Runnable() { // from class: X.10R5
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String str;
                                if (c10r0.isViewValid()) {
                                    String strLJJIJL = c10r0.LJJIJL();
                                    boolean z2 = z;
                                    Integer numValueOf = Integer.valueOf(c10r0.LJJZ().getLineCount());
                                    String str2 = uid;
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("enter_from", strLJJIJL);
                                    eventMapBuilderNewBuilder.appendParam("enter_method", "show");
                                    if (z2) {
                                        str = "fold";
                                    } else {
                                        str = "unfold";
                                    }
                                    eventMapBuilderNewBuilder.appendParam("status", str);
                                    eventMapBuilderNewBuilder.appendParam("text_lines", numValueOf);
                                    eventMapBuilderNewBuilder.appendParam("to_user_id", str2);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_introduction_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.statistics.ProfileStatistics", "com.ss.android.ugc.aweme.profile.statistics.ProfileStatistics", "mobSignatureShow", "(Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/String;)V", ProfileManager.VERSION);
                                    c10r0.LJJZ().setMobShow(true);
                                }
                            }
                        });
                    }
                }

                @Override // X.C10R9
                public final void LIZIZ(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    String strLJJIJL = this.LIZ.LJJIJL();
                    Integer numValueOf = Integer.valueOf(this.LIZ.LJJZ().getLineCount());
                    String uid = profileSignatureView.getUid();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", strLJJIJL);
                    eventMapBuilderNewBuilder.appendParam("enter_method", "click");
                    eventMapBuilderNewBuilder.appendParam("status", "unfold");
                    eventMapBuilderNewBuilder.appendParam("text_lines", numValueOf);
                    eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_introduction_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.statistics.ProfileStatistics", "com.ss.android.ugc.aweme.profile.statistics.ProfileStatistics", "mobSignatureCollapseButtonClick", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", ProfileManager.VERSION);
                }

                @Override // X.C10R9
                public final void LIZJ(HintBar riskHint) {
                    String uid;
                    Intrinsics.checkNotNullParameter(riskHint, "riskHint");
                    C10R0 c10r0 = this.LIZ;
                    if (!c10r0.h && c10r0.g) {
                        User user = c10r0.f;
                        if (user != null) {
                            uid = user.getUid();
                        } else {
                            uid = null;
                        }
                        String str = c10r0.i;
                        String remindType = riskHint.getRemindType();
                        String text = riskHint.getText();
                        if (!((Boolean) ProfileClearMob.LIZ.getValue()).booleanValue()) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("author_id", uid);
                            eventMapBuilderNewBuilder.appendParam("target_id", str);
                            eventMapBuilderNewBuilder.appendParam("remind_type", remindType);
                            eventMapBuilderNewBuilder.appendParam("notice_text", text);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_risk_remind_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.statistics.ProfileStatistics", "com.ss.android.ugc.aweme.profile.statistics.ProfileStatistics", "mobContactRiskHintShow$profile_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                        }
                    }
                }
            });
            this.e = profileSignatureView;
            ProfileSignatureView profileSignatureViewLJJZ2 = LJJZ();
            if (ProfileHeaderSpaceUIOptExp.LIZ()) {
                layoutParams.setMargins(PandaViewUtils.LJIIL(15.0f), 0, PandaViewUtils.LJIIL(15.0f), 0);
            } else {
                layoutParams.setMargins(PandaViewUtils.LJIIL(15.0f), PandaViewUtils.LJIIL(4.0f), PandaViewUtils.LJIIL(15.0f), 0);
            }
            frameLayout.addView(profileSignatureViewLJJZ2, layoutParams);
            viewGroup.addView(frameLayout, new FrameLayout.LayoutParams(-1, -2));
            LJJLIIJ(this);
            if (companion.getInstance().LJIILJJIL() && (profileSignatureViewLJJZ = LJJZ()) != null) {
                profileSignatureViewLJJZ.setMaxWidth(UnitUtils.dp2px(640.0d));
            }
            return viewGroup;
        }
        throw new IllegalArgumentException("rootView must not null");
    }

    public void LJJLJ(int i, String str, List<? extends TextExtraStruct> list, User user) {
        List<String> profileDisabledComponents;
        List<String> profileDisabledComponents2;
        Intrinsics.checkNotNullParameter(user, "user");
        if (C19295010Tx.LJJIJ(user) && !LJJJLIIL()) {
            LJJZ().setVisible(false);
            return;
        }
        if (user.isBlock() && !LJJJLIIL()) {
            LJJZ().setVisible(false);
            return;
        }
        if (!C928760aAR.LIZIZ(user) || ((profileDisabledComponents2 = user.getProfileDisabledComponents()) != null && profileDisabledComponents2.contains(PandaComponentKey.signature_vs.getValue()))) {
            if (!C10W6.LJIIZILJ(user) || ((profileDisabledComponents = user.getProfileDisabledComponents()) != null && profileDisabledComponents.contains(PandaComponentKey.signature_lvideo.getValue()))) {
                LJJZ().setVisible(true);
                LJJZ().setHintBar(user.getHintBar());
                LJJZ().setUid(user.getUid());
                if (!TextUtils.isEmpty(str)) {
                    LJJZ().setFoldingToLine(LJJLJLI(user));
                    if (C10RI.LJJIIJZLJL(user)) {
                        LJJZ().setMOnSpanClickListener(new C10RA() { // from class: X.10RC
                            @Override // X.C10RA
                            public final void onClick(View widget, TextExtraStruct struct) {
                                int i2;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                Intrinsics.checkNotNullParameter(struct, "struct");
                                C10R0 c10r0 = this.LIZ;
                                c10r0.getClass();
                                if (struct.getType() == 0 && c10r0.LJJIJIIJI() != null && !TextUtils.isEmpty(struct.getUserId())) {
                                    if (c10r0.LJJJLIIL()) {
                                        i2 = 32;
                                    } else {
                                        i2 = 3219;
                                    }
                                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c10r0.LJJIJIIJI(), "aweme://user/profile/");
                                    smartRouteBuildRoute.withParam("uid", struct.getUserId());
                                    String secUid = struct.getSecUid();
                                    String str2 = "";
                                    if (secUid == null) {
                                        secUid = "";
                                    }
                                    smartRouteBuildRoute.withParam("sec_user_id", secUid);
                                    smartRouteBuildRoute.withParam("enter_from", c10r0.LJJIJL());
                                    smartRouteBuildRoute.withParam("follow_from_type_pre", i2);
                                    smartRouteBuildRoute.open();
                                    String userId = struct.getUserId();
                                    if (userId != null) {
                                        str2 = userId;
                                    }
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("previous_page", "bio");
                                    eventMapBuilderNewBuilder.appendParam("previous_page_position", "follow_button");
                                    eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
                                    eventMapBuilderNewBuilder.appendParam("enter_method", "at_prop_click");
                                    eventMapBuilderNewBuilder.appendParam("to_user_id", str2);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.signature.PandaSignature", "com.ss.android.ugc.aweme.profile.panda.signature.PandaSignature", "logEnterPersonalDetail", "(Ljava/lang/String;)V", "0");
                                }
                            }
                        });
                        ProfileSignatureView profileSignatureViewLJJZ = LJJZ();
                        if (list == null) {
                            list = CollectionsKt__CollectionsKt.emptyList();
                        }
                        profileSignatureViewLJJZ.LJJIIJZLJL(str, list);
                    } else {
                        LJJZ().LJJIIJZLJL(str, CollectionsKt__CollectionsKt.emptyList());
                    }
                    LJJZ().setRiskWarning(user.getRiskNoticeText());
                    return;
                }
                if (i != 1 && i != 2) {
                    if (user.getUseRipEntry() != null) {
                        LJJZ().LJJIIJZLJL(ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.OTHER_RIP_DEFAULT_SIGNATURE), CollectionsKt__CollectionsKt.emptyList());
                        return;
                    }
                    if (LJJZ().LJJI(Boolean.TRUE)) {
                        ProfileSignatureView profileSignatureViewLJJZ2 = LJJZ();
                        profileSignatureViewLJJZ2.getClass();
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                        profileSignatureViewLJJZ2.LJIL(spannableStringBuilder, profileSignatureViewLJJZ2.n, ContextCompat.getDrawable(profileSignatureViewLJJZ2.getContext(), R.drawable.__res_0x7f08300d));
                        profileSignatureViewLJJZ2.setText(spannableStringBuilder);
                        profileSignatureViewLJJZ2.e = null;
                        if (profileSignatureViewLJJZ2.u) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(profileSignatureViewLJJZ2, new ACListenerS42S0100000_4(profileSignatureViewLJJZ2, 483));
                            return;
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(profileSignatureViewLJJZ2, null);
                            return;
                        }
                    }
                    LJJZ().setVisible(false);
                    return;
                }
                LJJZ().LJJIIJZLJL(ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.OTHER_FOLLOW_DEFAULT_SIGNATURE), CollectionsKt__CollectionsKt.emptyList());
                return;
            }
            LJJZ().setVisible(false);
            return;
        }
        LJJZ().setVisible(false);
    }
}
