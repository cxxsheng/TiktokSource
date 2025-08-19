package X;

import Y.ACListenerS42S0100000_4;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ProfileGeneralLargeFontModeOpt;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.experiment.ProfilePageSimplifySignatureFold;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaComponentKey;
import com.ss.android.ugc.aweme.profile.ui.EditSelfBriefActivity;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditActivity;
import com.ss.android.ugc.aweme.profile.ui.header.ProfileSignatureView;
import com.ss.android.ugc.aweme.profile.util.ProfileDynamicTextHelper;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10Qz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19287410Qz extends C10R0 {
    public final String j = "PandaSignatureMy";

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.j;
    }

    @Override // X.C10R0
    public final int LJJLJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (((Boolean) ProfilePageSimplifySignatureFold.LIZ.getValue()).booleanValue() && LJJJLL()) {
            return 1;
        }
        return super.LJJLJLI(user);
    }

    @Override // X.C10R0
    public final void LJJZZIII(View view) {
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI == null || NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "");
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_profile_introduction", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.signature.PandaSignatureMy", "com.ss.android.ugc.aweme.profile.panda.signature.PandaSignatureMy", "onSignatureViewClick", "(Landroid/view/View;)V", "0");
        if (C192374107t.LIZJ(this.f) && !C10M9.LIZ(null, this.f, true)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(fragmentActivityLJJIJIIJI, new Intent(fragmentActivityLJJIJIIJI, (Class<?>) EditSelfBriefActivity.class));
        } else {
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("enter_from", "personal_homepage");
            c0vss.LIZ.putString("enter_method", "click_status");
            c0vss.LIZ.putString("profile_edit_enter_method", "profile_edit_icon");
            c0vss.LIZ.putString("show_edit_flow", ProfileManager.VERSION);
            c0vss.LIZ.putBoolean("need_right_to_left_enter_anim", true);
            ProfileEditActivity.X3(fragmentActivityLJJIJIIJI, c0vss.LIZ);
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_method", "click_status");
            eventMapBuilderNewBuilder2.appendParam("enter_from", "personal_homepage");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_profile", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.panda.signature.PandaSignatureMy", "com.ss.android.ugc.aweme.profile.panda.signature.PandaSignatureMy", "onSignatureViewClick", "(Landroid/view/View;)V", "0");
        }
        fragmentActivityLJJIJIIJI.overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }

    @Override // X.C10R0, X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        float minHeight;
        ProfileSignatureView profileSignatureViewLJJZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.LJJJJZI(viewGroup, activity);
        float fDip2Px = UIUtils.dip2Px(activity, 15.0f);
        ProfileSignatureView profileSignatureViewLJJZ2 = LJJZ();
        if (profileSignatureViewLJJZ2 != null) {
            minHeight = profileSignatureViewLJJZ2.getMinHeight();
        } else {
            minHeight = 0.0f;
        }
        if (minHeight < fDip2Px && (profileSignatureViewLJJZ = LJJZ()) != null) {
            profileSignatureViewLJJZ.setMinHeight((int) fDip2Px);
        }
        ProfileSignatureView profileSignatureViewLJJZ3 = LJJZ();
        if (profileSignatureViewLJJZ3 != null) {
            profileSignatureViewLJJZ3.setSignatureClickable(true);
        }
        return viewGroup;
    }

    @Override // X.C10R0
    public final void LJJLJ(int i, String str, List<? extends TextExtraStruct> list, User user) {
        int iRoundToInt;
        List<String> profileDisabledComponents;
        List<String> profileDisabledComponents2;
        Intrinsics.checkNotNullParameter(user, "user");
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI == null) {
            return;
        }
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        super.LJJLJ(i, str, list, user);
        if (!C10W6.LJIIIZ() && ((!C928760aAR.LIZIZ(user) || ((profileDisabledComponents2 = user.getProfileDisabledComponents()) != null && profileDisabledComponents2.contains(PandaComponentKey.signature_vs.getValue()))) && (!C10W6.LJIIZILJ(user) || ((profileDisabledComponents = user.getProfileDisabledComponents()) != null && profileDisabledComponents.contains(PandaComponentKey.signature_lvideo.getValue()))))) {
            ProfileSignatureView profileSignatureViewLJJZ = LJJZ();
            if (profileSignatureViewLJJZ != null) {
                profileSignatureViewLJJZ.setVisible(true);
            }
        } else {
            ProfileSignatureView profileSignatureViewLJJZ2 = LJJZ();
            if (profileSignatureViewLJJZ2 != null) {
                profileSignatureViewLJJZ2.setVisible(false);
            }
        }
        if (!TextUtils.isEmpty(str)) {
            ProfileSignatureView profileSignatureViewLJJZ3 = LJJZ();
            if (profileSignatureViewLJJZ3 != null) {
                profileSignatureViewLJJZ3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI, R.color.TextPrimary));
                return;
            }
            return;
        }
        if (RelationService.INSTANCE.isShowProfileNameGuide()) {
            ProfileSignatureView profileSignatureViewLJJZ4 = LJJZ();
            if (profileSignatureViewLJJZ4 != null) {
                profileSignatureViewLJJZ4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI, R.color.__res_0x7f060198));
            }
            final ProfileSignatureView profileSignatureViewLJJZ5 = LJJZ();
            if (profileSignatureViewLJJZ5 == null) {
                return;
            }
            String strLIZ = ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.SELF_DEFAULT_SIGNATURE);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append(" T");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
            Drawable drawable = ContextCompat.getDrawable(profileSignatureViewLJJZ5.getContext(), R.drawable.__res_0x7f08507f);
            if (drawable != null) {
                if (ProfileGeneralLargeFontModeOpt.LIZ()) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    iRoundToInt = ProfileLargeFontModeUtil.LJIIZILJ(18);
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                drawable.setBounds(0, 0, iRoundToInt, iRoundToInt);
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), (spannableStringBuilder.length() - 2) + 1, spannableStringBuilder.length(), 17);
            }
            if (profileSignatureViewLJJZ5.u) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(profileSignatureViewLJJZ5, new ACListenerS42S0100000_4(profileSignatureViewLJJZ5, 484));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(profileSignatureViewLJJZ5, null);
            }
            if (profileSignatureViewLJJZ5.LJJI(Boolean.TRUE)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(profileSignatureViewLJJZ5, null);
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.08V5
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                    }

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        ProfileSignatureView profileSignatureView = profileSignatureViewLJJZ5;
                        C10R9 c10r9 = profileSignatureView.f;
                        if (c10r9 != null) {
                            c10r9.LIZLLL(profileSignatureView);
                        }
                    }
                }, 0, spannableStringBuilder.length(), 33);
                profileSignatureViewLJJZ5.LJIL(spannableStringBuilder, profileSignatureViewLJJZ5.n, ContextCompat.getDrawable(profileSignatureViewLJJZ5.getContext(), R.drawable.__res_0x7f08300d));
                profileSignatureViewLJJZ5.setMovementMethod(C1210970hVc.LIZIZ);
            }
            profileSignatureViewLJJZ5.setText(spannableStringBuilder);
            profileSignatureViewLJJZ5.e = null;
            return;
        }
        ProfileSignatureView profileSignatureViewLJJZ6 = LJJZ();
        if (profileSignatureViewLJJZ6 == null) {
            return;
        }
        profileSignatureViewLJJZ6.setSignature(R.string.__res_0x7f1166d5);
    }
}
