package X;

import android.content.Intent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.PrivacySettingManager;
import com.ss.android.ugc.aweme.setting.model.MentionToMeControl;
import com.ss.android.ugc.aweme.setting.privacy.closerecommend.CloseRecommendActivity;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.ui.PrivacyManagerFindMyWayActivity;
import com.ss.android.ugc.aweme.setting.ui.action.ChatBlockDurationItemAction;
import com.ss.android.ugc.aweme.setting.ui.action.FindMyWayCanBeSearchedByShareItemAction;
import com.ss.android.ugc.aweme.setting.ui.action.MentionToMeControlItemAction;
import com.ss.android.ugc.aweme.setting.ui.action.PhoneProtectItemAction;
import com.ss.android.ugc.aweme.setting.ui.action.PrivacyEnterpriseStatusItemAction;
import com.ss.android.ugc.aweme.setting.ui.action.PrivacyNotFriendShowStoryItemAction;
import com.ss.android.ugc.aweme.setting.ui.action.PrivacyPrivateAccountItemAction;
import com.ss.android.ugc.aweme.setting.ui.action.PrivacyViewerItemAction;
import com.ss.android.ugc.aweme.setting.ui.action.PrivacyVisitorItemAction;
import com.ss.android.ugc.aweme.setting.ui.mention.MentionPrivacyManageFragment;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W0S, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W0S {
    public static final C0W0S LIZ = new C0W0S();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static C0W06 LIZ(String type, final CommonItemView commonItemView, final FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (fragmentActivity == null) {
            return null;
        }
        switch (type.hashCode()) {
            case -1925556925:
                if (type.equals("private_message_permission")) {
                    return new C820530W0q(fragmentActivity);
                }
                return null;
            case -1916531344:
                if (type.equals("gamecp_privacy_comments_can_in_evaluate")) {
                    return new C0W1Y(fragmentActivity, commonItemView);
                }
                return null;
            case -1719829357:
                if (type.equals("key_can_be_searched_by_stranger")) {
                    return new C0W17(fragmentActivity, commonItemView);
                }
                return null;
            case -1650050160:
                if (type.equals("not_let_him_see")) {
                    return new C820150Vze(fragmentActivity, commonItemView);
                }
                return null;
            case -1470363836:
                if (type.equals("mention_permission")) {
                    return new C0W06(fragmentActivity) { // from class: X.0Vzv
                        @Override // X.C0W08
                        public final boolean isVisible() {
                            MentionToMeControl mentionToMeControlLLLLLLIL;
                            PushSettings pushSettingsCache = C2397761Imx.LIZIZ.getPushSettingsCache();
                            if (pushSettingsCache == null || (mentionToMeControlLLLLLLIL = pushSettingsCache.LLLLLLIL()) == null || !mentionToMeControlLLLLLLIL.LIZIZ()) {
                                return false;
                            }
                            return true;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(fragmentActivity);
                            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C820320Vzv.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(C820320Vzv c820320Vzv, View view) {
                            c820320Vzv.getClass();
                            String simpleName = null;
                            if (!ClickUtils.LIZ.isDoubleClick(view, 500L)) {
                                C820250Vzo c820250Vzo = new C820250Vzo();
                                c820250Vzo.LIZ = c820320Vzv.b.d;
                                C820240Vzn.LIZLLL("click_mention_privacy", c820250Vzo.LIZ());
                                C0W05 c0w05 = new C0W05();
                                FragmentTransaction fragmentTransactionBeginTransaction = c820320Vzv.a.getSupportFragmentManager().beginTransaction();
                                fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
                                fragmentTransactionBeginTransaction.replace(R.id.un6, c0w05, (String) null);
                                fragmentTransactionBeginTransaction.addToBackStack(null);
                                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c820320Vzv.toString());
                                    sb.append(',');
                                    if (view != null) {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyMentionPermissionItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyMentionPermissionItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    };
                }
                return null;
            case -1434895728:
                if (type.equals("enterprise_status")) {
                    return new PrivacyEnterpriseStatusItemAction(fragmentActivity, commonItemView);
                }
                return null;
            case -1340723831:
                if (type.equals("following_and_follower_list")) {
                    return new C820410W0e(fragmentActivity, commonItemView);
                }
                return null;
            case -1296102741:
                if (type.equals("key_chat_im_typing")) {
                    return new C819960VzL(fragmentActivity, commonItemView);
                }
                return null;
            case -1142817236:
                if (type.equals("one_key_guard")) {
                    return new C820330Vzw(fragmentActivity, commonItemView);
                }
                return null;
            case -1047805083:
                if (type.equals("key_recommend_me_to_familiar")) {
                    return new C0W16(fragmentActivity, commonItemView);
                }
                return null;
            case -1028097205:
                if (type.equals("active_status")) {
                    return new C820220Vzl(fragmentActivity, commonItemView);
                }
                return null;
            case -991443661:
                if (type.equals("system_authority")) {
                    return new C0W06(fragmentActivity) { // from class: X.0Vzi
                        @Override // X.C0W08
                        public final boolean isVisible() {
                            return !C805902yc.LIZ();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(fragmentActivity);
                            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C820190Vzi.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(C820190Vzi c820190Vzi, View view) {
                            c820190Vzi.getClass();
                            ClickUtils.LIZ.getClass();
                            String simpleName = null;
                            if (!NoDoubleClickUtils.isDoubleClick(view)) {
                                C820250Vzo c820250Vzo = new C820250Vzo();
                                c820250Vzo.LIZ = c820190Vzi.b.d;
                                C820240Vzn.LIZLLL("click_device_auth_settings", c820250Vzo.LIZ());
                                ViewOnClickListenerC821070W2s viewOnClickListenerC821070W2s = new ViewOnClickListenerC821070W2s();
                                FragmentTransaction fragmentTransactionBeginTransaction = c820190Vzi.a.getSupportFragmentManager().beginTransaction();
                                fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
                                fragmentTransactionBeginTransaction.replace(R.id.un6, viewOnClickListenerC821070W2s, (String) null);
                                fragmentTransactionBeginTransaction.addToBackStack(null);
                                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c820190Vzi.toString());
                                    sb.append(',');
                                    if (view != null) {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacySystemAuthorityItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacySystemAuthorityItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    };
                }
                return null;
            case -985016172:
                if (type.equals("profile_collect")) {
                    return new C0W06(fragmentActivity) { // from class: X.0VzF
                        @Override // X.C0W08
                        public final boolean isVisible() {
                            return true;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(fragmentActivity);
                            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C819900VzF.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(C819900VzF c819900VzF, View view) {
                            String stringExtra;
                            String stringExtra2;
                            c819900VzF.getClass();
                            String simpleName = null;
                            if (!ClickUtils.LIZ.isDoubleClick(view, 500L)) {
                                Intent intent = c819900VzF.a.getIntent();
                                if (intent == null || (stringExtra = intent.getStringExtra("enter_from")) == null) {
                                    stringExtra = "privacy_setting";
                                }
                                Intent intent2 = c819900VzF.a.getIntent();
                                if (intent2 == null || (stringExtra2 = intent2.getStringExtra("previous_page")) == null) {
                                    stringExtra2 = "";
                                }
                                C19270310Kk c19270310Kk = C19270310Kk.LIZIZ;
                                c19270310Kk.LJJIZ().LIZIZ(stringExtra, stringExtra2);
                                Fragment fragmentLJJIJLIJ = c19270310Kk.LJJIJLIJ();
                                FragmentTransaction fragmentTransactionBeginTransaction = c819900VzF.a.getSupportFragmentManager().beginTransaction();
                                fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
                                fragmentTransactionBeginTransaction.replace(R.id.un6, fragmentLJJIJLIJ, (String) null);
                                fragmentTransactionBeginTransaction.addToBackStack(null);
                                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c819900VzF.toString());
                                    sb.append(',');
                                    if (view != null) {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyProfileCollectAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyProfileCollectAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    };
                }
                return null;
            case -816631278:
                if (type.equals("viewer")) {
                    return new PrivacyViewerItemAction(fragmentActivity, commonItemView);
                }
                return null;
            case -731610969:
                if (type.equals("mate_add_permission")) {
                    return new C0W0K(fragmentActivity, commonItemView);
                }
                return null;
            case -696483614:
                if (type.equals("key_can_be_searched_by_share")) {
                    return new FindMyWayCanBeSearchedByShareItemAction(fragmentActivity, commonItemView);
                }
                return null;
            case -405800190:
                if (type.equals("nearby_display")) {
                    return new C0W1H(fragmentActivity, commonItemView);
                }
                return null;
            case -350284120:
                if (type.equals("recommend_familiar")) {
                    return new C0W06(fragmentActivity) { // from class: X.0W0B
                        @Override // X.C0W08
                        public final boolean isVisible() {
                            if (!C805902yc.LIZ() && PrivacySettingManager.INSTANCE.isRecUserNewSetting()) {
                                return true;
                            }
                            return false;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(fragmentActivity);
                            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C0W0B.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(C0W0B c0w0b, View view) {
                            String simpleName;
                            c0w0b.getClass();
                            if (!NoDoubleClickUtils.isDoubleClick(view)) {
                                Intent intent = new Intent(c0w0b.a, (Class<?>) CloseRecommendActivity.class);
                                intent.putExtra("enter_from", c0w0b.b.d);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(c0w0b.a, intent);
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c0w0b.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyRecommendFamiliarItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyRecommendFamiliarItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    };
                }
                return null;
            case -198173778:
                if (type.equals("fans_page")) {
                    return new C0W0Z(fragmentActivity, commonItemView);
                }
                return null;
            case -183019509:
                if (type.equals("chatting_status")) {
                    return new C820470W0k(fragmentActivity, commonItemView);
                }
                return null;
            case -131602439:
                if (type.equals("browser_record_and_profile_visitor")) {
                    return new C0W06(fragmentActivity, commonItemView) { // from class: X.0W0T
                        public final CommonItemView c;

                        @Override // X.C0W08
                        public final boolean isVisible() {
                            CommonItemView commonItemView2;
                            CommonItemView commonItemView3;
                            boolean zLIZ = C805902yc.LIZ();
                            boolean zLJII = C114G.LIZIZ.LJII();
                            boolean zShowProfileVisitorSwitch = C19512111Fk.LIZIZ.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), false);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("PrivacyManagerFragment#initView: isBrowseRecordEnabled: ");
                            sb.append(zLJII);
                            sb.append(", showProfileVisitorSwitch: ");
                            sb.append(zShowProfileVisitorSwitch);
                            C0MI7.LIZ(StringBuilderCache.release(sb));
                            if (zLJII) {
                                if (!zShowProfileVisitorSwitch && (commonItemView3 = this.c) != null) {
                                    commonItemView3.setLeftText(this.a.getString(R.string.__res_0x7f117e01));
                                }
                            } else if (zShowProfileVisitorSwitch && (commonItemView2 = this.c) != null) {
                                commonItemView2.setLeftText(this.a.getString(R.string.__res_0x7f11727b));
                            }
                            if (!zLIZ) {
                                if (zLJII || zShowProfileVisitorSwitch) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C0W0T.class.getName());
                                LIZ(this, view);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(fragmentActivity);
                            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
                            this.c = commonItemView;
                        }

                        public static void LIZ(C0W0T c0w0t, View view) {
                            c0w0t.getClass();
                            String simpleName = null;
                            if (!ClickUtils.LIZ.isDoubleClick(view, 500L)) {
                                C820250Vzo c820250Vzo = new C820250Vzo();
                                c820250Vzo.LIZ = c0w0t.b.d;
                                C820240Vzn.LIZLLL("click_view_n_visitor_privacy", c820250Vzo.LIZ());
                                ViewOnClickListenerC820720W1j viewOnClickListenerC820720W1j = new ViewOnClickListenerC820720W1j();
                                FragmentTransaction fragmentTransactionBeginTransaction = c0w0t.a.getSupportFragmentManager().beginTransaction();
                                fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
                                fragmentTransactionBeginTransaction.replace(R.id.un6, viewOnClickListenerC820720W1j, (String) null);
                                fragmentTransactionBeginTransaction.addToBackStack(null);
                                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c0w0t.toString());
                                    sb.append(',');
                                    if (view != null) {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyBrowserRecordAndProfileVisitorItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyBrowserRecordAndProfileVisitorItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    };
                }
                return null;
            case -4399820:
                if (type.equals("key_chat_block_custom_words")) {
                    return new C819990VzO(fragmentActivity, commonItemView);
                }
                return null;
            case 3322092:
                if (type.equals("live")) {
                    return new C820290Vzs(fragmentActivity, true);
                }
                return null;
            case 12609925:
                if (type.equals("recommend_familiar_to_me")) {
                    return new C0W15(fragmentActivity, commonItemView);
                }
                return null;
            case 104263205:
                if (type.equals("music")) {
                    return new C820200Vzj(fragmentActivity, commonItemView);
                }
                return null;
            case 161232869:
                if (type.equals("mobile_search")) {
                    return new C0W1J(fragmentActivity, commonItemView);
                }
                return null;
            case 204551945:
                if (type.equals("key_chat_block_smart_type")) {
                    return new C820540W0r(fragmentActivity, commonItemView);
                }
                return null;
            case 241872065:
                if (type.equals("not_see_daily")) {
                    return new C820020VzR(fragmentActivity, commonItemView);
                }
                return null;
            case 389082164:
                if (type.equals("not_see_him")) {
                    return new C820160Vzf(fragmentActivity, commonItemView);
                }
                return null;
            case 436775146:
                if (type.equals("gamecp_privacy_game_dynamics")) {
                    return new C0W0L(fragmentActivity, commonItemView);
                }
                return null;
            case 466760814:
                if (type.equals("visitor")) {
                    return new PrivacyVisitorItemAction(fragmentActivity, commonItemView);
                }
                return null;
            case 500006792:
                if (type.equals("entertainment")) {
                    return new C0W06(fragmentActivity) { // from class: X.0Vzq
                        @Override // X.C0W08
                        public final boolean isVisible() {
                            if (C0W1N.LIZIZ.LIZ(0, "entertainment_tab") == 0) {
                                return false;
                            }
                            return true;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(fragmentActivity);
                            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C820270Vzq.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(C820270Vzq c820270Vzq, View view) {
                            c820270Vzq.getClass();
                            String simpleName = null;
                            if (!ClickUtils.LIZ.isDoubleClick(view, 500L)) {
                                C820250Vzo c820250Vzo = new C820250Vzo();
                                PrivacySettingViewModel privacySettingViewModel = c820270Vzq.b;
                                c820250Vzo.LIZ = privacySettingViewModel.d;
                                c820250Vzo.LIZIZ = privacySettingViewModel.e;
                                C820240Vzn.LIZLLL("click_live_privacy", c820250Vzo.LIZ());
                                C0W0I c0w0i = new C0W0I();
                                FragmentTransaction fragmentTransactionBeginTransaction = c820270Vzq.a.getSupportFragmentManager().beginTransaction();
                                fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
                                fragmentTransactionBeginTransaction.addToBackStack(null);
                                fragmentTransactionBeginTransaction.replace(R.id.un6, c0w0i, (String) null);
                                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c820270Vzq.toString());
                                    sb.append(',');
                                    if (view != null) {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyEntertainmentItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyEntertainmentItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    };
                }
                return null;
            case 632562545:
                if (type.equals("private_account")) {
                    return new PrivacyPrivateAccountItemAction(fragmentActivity, commonItemView);
                }
                return null;
            case 736333549:
                if (type.equals("key_chat_block_duration")) {
                    return new ChatBlockDurationItemAction(fragmentActivity, commonItemView);
                }
                return null;
            case 820127522:
                if (type.equals("find_my_way")) {
                    return new C0W06(fragmentActivity) { // from class: X.0Vzg
                        @Override // X.C0W08
                        public final boolean isVisible() {
                            return true;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(fragmentActivity);
                            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C820170Vzg.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(C820170Vzg c820170Vzg, View view) {
                            String simpleName;
                            c820170Vzg.getClass();
                            if (!NoDoubleClickUtils.isDoubleClick(view)) {
                                C820250Vzo c820250Vzo = new C820250Vzo();
                                c820250Vzo.LIZ = c820170Vzg.b.d;
                                C820240Vzn.LIZLLL("click_find_me_method_tips", c820250Vzo.LIZ());
                                Intent intent = new Intent(c820170Vzg.a, (Class<?>) PrivacyManagerFindMyWayActivity.class);
                                intent.putExtra("enter_from", c820170Vzg.b.d);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(c820170Vzg.a, intent);
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c820170Vzg.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyFindMyWayItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyFindMyWayItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    };
                }
                return null;
            case 845374634:
                if (type.equals("key_phone_number_protect")) {
                    return new PhoneProtectItemAction(fragmentActivity, commonItemView);
                }
                return null;
            case 950345194:
                if (type.equals("mention")) {
                    return new C0W06(fragmentActivity) { // from class: X.0VzI
                        @Override // X.C0W08
                        public final boolean isVisible() {
                            return C8285035k.LIZ();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(fragmentActivity);
                            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C819930VzI.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(C819930VzI c819930VzI, View view) {
                            c819930VzI.getClass();
                            String simpleName = null;
                            if (!ClickUtils.LIZ.isDoubleClick(view, 500L)) {
                                Intent intent = c819930VzI.a.getIntent();
                                if (intent != null) {
                                    intent.getStringExtra("enter_from");
                                }
                                Intent intent2 = c819930VzI.a.getIntent();
                                if (intent2 != null) {
                                    intent2.getStringExtra("previous_page");
                                }
                                C19270310Kk.LIZIZ.LJIJJLI().LIZ();
                                MentionPrivacyManageFragment mentionPrivacyManageFragment = new MentionPrivacyManageFragment();
                                FragmentTransaction fragmentTransactionBeginTransaction = c819930VzI.a.getSupportFragmentManager().beginTransaction();
                                fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
                                fragmentTransactionBeginTransaction.replace(R.id.un6, mentionPrivacyManageFragment, (String) null);
                                fragmentTransactionBeginTransaction.addToBackStack(null);
                                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c819930VzI.toString());
                                    sb.append(',');
                                    if (view != null) {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyProfileMentionTabAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyProfileMentionTabAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    };
                }
                return null;
            case 989204668:
                if (type.equals("recommend")) {
                    return new C0W21(fragmentActivity, commonItemView);
                }
                return null;
            case 1115078005:
                if (type.equals("e_commerce")) {
                    return new C820290Vzs(fragmentActivity, false);
                }
                return null;
            case 1286305040:
                if (type.equals("block_list")) {
                    return new C820120Vzb(fragmentActivity, commonItemView);
                }
                return null;
            case 1388172821:
                if (type.equals("show_iron_fans")) {
                    return new C0W19(fragmentActivity, commonItemView);
                }
                return null;
            case 1596380268:
                if (type.equals("follow_list")) {
                    return new C820400W0d(fragmentActivity, commonItemView);
                }
                return null;
            case 1727888077:
                if (type.equals("key_chat_block_switch")) {
                    return new C820550W0s(fragmentActivity, commonItemView);
                }
                return null;
            case 1890472107:
                if (type.equals("not_friend_see_some_story")) {
                    return new PrivacyNotFriendShowStoryItemAction(fragmentActivity, commonItemView);
                }
                return null;
            case 1929423695:
                if (type.equals("like_and_comment")) {
                    return new C820660W1d(fragmentActivity, commonItemView);
                }
                return null;
            case 1938737833:
                if (type.equals("recently_removed_friend_list")) {
                    return new C820130Vzc(fragmentActivity, commonItemView);
                }
                return null;
            case 1956334693:
                if (type.equals("mention_to_me_control")) {
                    return new MentionToMeControlItemAction(fragmentActivity, commonItemView);
                }
                return null;
            case 1966425148:
                if (type.equals("game_permission")) {
                    return new C0W0P(fragmentActivity, commonItemView);
                }
                return null;
            case 1978657258:
                if (type.equals("key_appear_in_others_list")) {
                    return new C0W18(fragmentActivity, commonItemView);
                }
                return null;
            case 2008539971:
                if (type.equals("not_show_daily")) {
                    return new C820030VzS(fragmentActivity, commonItemView);
                }
                return null;
            default:
                return null;
        }
    }
}
