package X;

import Y.ACallableS434S0100000_48;
import Y.AContinuationS692S0100000_48;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteRoundImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.service.ILightInteractionService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.InteractiveGeneralActionStyleType;
import com.ss.android.ugc.aweme.socialnotice.bean.InteractiveGeneralActionType;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticePageStableMixBtnOptExperiment;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticePageStableOptExperiment;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeVHDeserializeFromUserOptExperiment;
import com.ss.android.ugc.aweme.socialnotice.expriment.NotificationDetailAdaptLargeFontExp;
import com.ss.android.ugc.aweme.socialnotice.expriment.SocialNoticeLargeFontOptExp;
import com.ss.android.ugc.aweme.socialnotice.view.lightinteractive.LightInteractionStableHelper;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.LightInteractionType;
import com.ss.android.ugc.aweme.views.RelationLabelTextView;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cjq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242951Cjq {
    public final Activity LIZ;
    public final RemoteRoundImageView LIZIZ;
    public final ImageView LIZJ;
    public final View LIZLLL;
    public final DmtTextView LJ;
    public final RelationLabelTextView LJFF;
    public final View LJI;
    public BaseNotice LJII;
    public EntryLightInteractionConf LJIIIIZZ;
    public InterfaceC1082820eAv LJIIIZ;
    public String LJIIJ;
    public InterfaceC2243071Ck2 LJIIJJI;
    public Drawable LJIIL;
    public Drawable LJIILIIL;
    public Drawable LJIILJJIL;
    public Drawable LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public final Boolean LJIJ;
    public final View LJIJI;
    public final DuxTextView LJIJJ;
    public final View LJIJJLI;
    public final DuxTextView LJIL;
    public DuxBasicPanel LJJ;

    public final void LJIILJJIL() {
        this.LIZIZ.setBackgroundResource(R.drawable.__res_0x7f0808ea);
        this.LIZJ.setBackgroundResource(R.drawable.__res_0x7f0808ea);
        if (this.LJIILIIL == null) {
            this.LJIILIIL = C831790WdK.LIZ(this.LIZJ.getContext(), R.drawable.__res_0x7f082aac, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZJ.getContext(), R.color.TextSecondary));
        }
        Drawable drawable = this.LJIILIIL;
        if (drawable != null) {
            this.LIZJ.setImageDrawable(drawable);
        } else {
            this.LIZJ.setImageResource(R.drawable.__res_0x7f082aac);
        }
    }

    public static void LIZIZ(RemoteImageView remoteImageView) {
        if (!NotificationDetailAdaptLargeFontExp.LIZ()) {
            ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
            layoutParams.width = UnitUtils.dp2px(48.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
        }
        remoteImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    public final boolean LJFF(Aweme aweme) {
        if (aweme == null || aweme.getAid() == null || aweme.isDelete() || !ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService().isAwemeValidInIM(aweme)) {
            return true;
        }
        if (PrivacyPermissionService.LIZIZ.LIZ(aweme) && !AccountProxyService.userService().getCurUserId().equals(aweme.getAuthorUid())) {
            return true;
        }
        return false;
    }

    public final String LJII(User user) {
        String configName;
        ILightInteractionService interactionService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getInteractionService();
        InterfaceC2243071Ck2 interfaceC2243071Ck2 = this.LJIIJJI;
        if (interfaceC2243071Ck2 != null) {
            configName = interfaceC2243071Ck2.getConfigName();
        } else {
            configName = "notice_box";
        }
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = interactionService.LJIIIIZZ(configName, user.getSecUid());
        this.LJIIIIZZ = entryLightInteractionConfLJIIIIZZ;
        return interactionService.LIZIZ(entryLightInteractionConfLJIIIIZZ);
    }

    public final void LJIILIIL(FrameLayout frameLayout) {
        frameLayout.setVisibility(8);
        this.LIZIZ.setVisibility(8);
        this.LIZJ.setVisibility(8);
        this.LJIIJ = null;
        LJIILJJIL();
        if (this.LJIILLIIL > 0) {
            this.LJIJJ.setTag(null);
            this.LJIJI.setVisibility(8);
            this.LJIJJLI.setVisibility(8);
            this.LJIL.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIJJ, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIL, null);
        }
    }

    public final void LIZJ(User user) {
        if (user != null && user.getSecUid() != null && this.LJIIIZ != null) {
            if (this.LJ.getVisibility() == 0) {
                this.LJIIJ = this.LJ.getText().toString();
            }
            Lazy lazy = NoticeVHDeserializeFromUserOptExperiment.LIZ;
            if (((Boolean) NoticeVHDeserializeFromUserOptExperiment.LIZ.getValue()).booleanValue()) {
                Task.callInBackground(new ACallableS434S0100000_48(user, 17)).continueWith(new AContinuationS692S0100000_48(this, 8), Task.UI_THREAD_EXECUTOR);
            } else {
                this.LJIIIZ.LIZ(IMUser.fromUser(user), new C2242741CjV(this));
            }
        }
    }

    public final void LJIJI(String str) {
        this.LJIJJ.setTag("chat_tag");
        String string = this.LJIJJ.getContext().getString(R.string.__res_0x7f110afe);
        this.LJIJJ.setText(string);
        DuxTextView duxTextView = this.LJIJJ;
        duxTextView.setContentDescription(duxTextView.getContext().getString(R.string.__res_0x7f11639b, string));
        if (this.LJIILJJIL == null) {
            this.LJIILJJIL = C831790WdK.LIZ(this.LJIJJ.getContext(), R.drawable.__res_0x7f082aac, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LJIJJ.getContext(), R.color.__res_0x7f060198));
        }
        if (this.LJIILJJIL == null) {
            return;
        }
        int iLIZJ = C1621630sBy.LIZJ(16.0f);
        if (NotificationDetailAdaptLargeFontExp.LIZ()) {
            int iLJFF = C19448610wD.LJFF(iLIZJ);
            this.LJIILJJIL.setBounds(0, 0, iLJFF, iLJFF);
        } else {
            this.LJIILJJIL.setBounds(0, 0, iLIZJ, iLIZJ);
        }
        this.LJIJJ.setCompoundDrawables(this.LJIILJJIL, null, null, null);
        LightInteractionStableHelper.LIZJ(this.LJIJJ, 8.0d);
        this.LJIJJLI.setVisibility(8);
        this.LJIL.setVisibility(8);
        LJIIIZ(this.LJII.loadMethod, "send_message", str);
    }

    public final void LIZLLL(String str) {
        int i;
        RelationLabelTextView relationLabelTextView;
        if (SocialNoticeLargeFontOptExp.LIZ()) {
            i = R.color.__res_0x7f060198;
        } else {
            i = R.color.__res_0x7f06028d;
        }
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            C19426410sd c19426410sdLIZIZ = C19426510se.LIZ().LIZIZ();
            C19426410sd c19426410sdLIZ = C19426510se.LIZ().LIZ();
            if (c19426410sdLIZ != null && TextUtils.equals(str, c19426410sdLIZ.LIZLLL())) {
                c19426410sdLIZIZ = c19426410sdLIZ;
            } else if (c19426410sdLIZIZ == null || !TextUtils.equals(str, c19426410sdLIZIZ.LIZLLL())) {
                DmtTextView dmtTextView = this.LJ;
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), i));
                this.LJ.setBackgroundResource(R.drawable.__res_0x7f0841ef);
                this.LJ.setPadding(UnitUtils.dp2px(4.0d), 0, UnitUtils.dp2px(4.0d), 0);
            }
            try {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c19426410sdLIZIZ.LIZ()));
                gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, c19426410sdLIZIZ.LIZJ(), this.LJ.getContext().getResources().getDisplayMetrics()));
                this.LJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c19426410sdLIZIZ.LJ()));
                this.LJ.setBackgroundDrawable(gradientDrawable);
                this.LJ.setPadding(UnitUtils.dp2px(c19426410sdLIZIZ.LIZIZ()), UnitUtils.dp2px(c19426410sdLIZIZ.LJI()), UnitUtils.dp2px(c19426410sdLIZIZ.LIZIZ()), UnitUtils.dp2px(c19426410sdLIZIZ.LJI()));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.lig17.lig18", "bilabte", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            this.LJ.setPadding(UnitUtils.dp2px(4.0d), 0, UnitUtils.dp2px(4.0d), 0);
            Pair<Integer, Integer> pairLJJIJIL = MomentService.INSTANCE.LJJIJIL(str);
            if (pairLJJIJIL != null) {
                DmtTextView dmtTextView2 = this.LJ;
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), pairLJJIJIL.getFirst().intValue()));
                this.LJ.setBackgroundResource(pairLJJIJIL.getSecond().intValue());
            } else {
                DmtTextView dmtTextView3 = this.LJ;
                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), i));
                this.LJ.setBackgroundResource(R.drawable.__res_0x7f0841ef);
            }
        }
        if (!TextUtils.isEmpty(str) && ((relationLabelTextView = this.LJFF) == null || relationLabelTextView.getVisibility() == 8)) {
            this.LJ.setVisibility(0);
            this.LJIIJ = str;
            this.LJ.setText(str);
        } else {
            this.LJIIJ = null;
            this.LJ.setVisibility(8);
        }
    }

    public static void LJIIIIZZ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("button_name", str);
        eventMapBuilderNewBuilder.appendParam("account_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_message_btn_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.lightinteractive.LightInteractionHelper", "com.ss.android.ugc.aweme.socialnotice.view.lightinteractive.LightInteractionHelper", "mobButtonClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIJJI(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("account_type", str);
        eventMapBuilderNewBuilder.appendParam("show_type", str2);
        eventMapBuilderNewBuilder.appendParam("panel_level", 1);
        eventMapBuilderNewBuilder.appendParam("action_type", "show");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_message_reply_im", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.lightinteractive.LightInteractionHelper", "com.ss.android.ugc.aweme.socialnotice.view.lightinteractive.LightInteractionHelper", "mobFastReplyShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void LJIIL(String str, String str2) {
        User userLIZIZ = C2240821CgP.LIZIZ(this.LJII);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("to_user_id", userLIZIZ.getUid());
        if (str2 != null) {
            eventMapBuilderNewBuilder.appendParam("button_name", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.lightinteractive.LightInteractionHelper", "com.ss.android.ugc.aweme.socialnotice.view.lightinteractive.LightInteractionHelper", "mobInteractiveDialogShowOrClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void LJIJ(String str, String str2) {
        if (this.LJIIZILJ == 1) {
            IMLog.i("showMixButton", "divided btn");
            this.LJIJJ.setTag("light_interaction_tag");
            String strLJFF = this.LJIIIIZZ.LJFF();
            this.LJIJJ.setText(strLJFF);
            DuxTextView duxTextView = this.LJIJJ;
            duxTextView.setContentDescription(duxTextView.getContext().getString(R.string.__res_0x7f11639b, strLJFF));
            LightInteractionStableHelper.LIZJ(this.LJIJJ, 6.0d);
            this.LJIJJ.setPadding(UnitUtils.dp2px(6.0d), UnitUtils.dp2px(4.0d), UnitUtils.dp2px(6.0d), UnitUtils.dp2px(4.0d));
            LightInteractionStableHelper.LIZIZ(this.LJIJJ, str2);
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(this.LJIJJ);
            c1317904z0LIZ.LIZJ.setCornerRadius(UnitUtils.dp2px(6.0d));
            c1317904z0LIZ.LIZ(R.color.__res_0x7f06001d);
            c1317904z0LIZ.LIZJ();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.LJIJJ.getLayoutParams();
            layoutParams.rightMargin = UnitUtils.dp2px(4.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIJJ, layoutParams);
            this.LJIL.setTextSize(1, 12.0f);
            this.LJIL.setLineSpacing(UnitUtils.dp2px(2.0d), 1.0f);
            this.LJIL.setTag("chat_tag");
            if (this.LJIILL == null) {
                this.LJIILL = C831790WdK.LIZ(this.LJIL.getContext(), R.drawable.__res_0x7f082aac, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LJIJJ.getContext(), R.color.__res_0x7f060198));
            }
            if (this.LJIILL != null) {
                LightInteractionStableHelper.LIZJ(this.LJIL, 6.0d);
                this.LJIL.setPadding(UnitUtils.dp2px(6.0d), UnitUtils.dp2px(4.0d), UnitUtils.dp2px(6.0d), UnitUtils.dp2px(4.0d));
                int iLIZJ = C1621630sBy.LIZJ(16.0f);
                if (NotificationDetailAdaptLargeFontExp.LIZ()) {
                    int iLIZ = LightInteractionStableHelper.LIZ();
                    this.LJIILL.setBounds(0, 0, iLIZ, iLIZ);
                } else {
                    this.LJIILL.setBounds(0, 0, iLIZJ, iLIZJ);
                }
                this.LJIL.setCompoundDrawables(this.LJIILL, null, null, null);
                C1317904z0 c1317904z0LIZ2 = C1317804yz.LIZ(this.LJIL);
                c1317904z0LIZ2.LIZJ.setCornerRadius(UnitUtils.dp2px(6.0d));
                c1317904z0LIZ2.LIZ(R.color.__res_0x7f06001d);
                c1317904z0LIZ2.LIZJ();
                this.LJIJJLI.setVisibility(8);
                this.LJIL.setVisibility(0);
                LJIIIZ(this.LJII.loadMethod, "send_message", str);
                LJIIIZ(this.LJII.loadMethod, "heart", str);
                return;
            }
            return;
        }
        C1317904z0 c1317904z0LIZ3 = C1317804yz.LIZ(this.LJIJI);
        c1317904z0LIZ3.LIZJ.setCornerRadius(UnitUtils.dp2px(6.0d));
        c1317904z0LIZ3.LIZ(R.color.__res_0x7f06001d);
        c1317904z0LIZ3.LIZJ();
        this.LJIJJ.setTag("chat_tag");
        String string = this.LJIJJ.getContext().getString(R.string.__res_0x7f110afe);
        this.LJIJJ.setText(string);
        DuxTextView duxTextView2 = this.LJIJJ;
        duxTextView2.setContentDescription(duxTextView2.getContext().getString(R.string.__res_0x7f11639b, string));
        if (this.LJIILJJIL == null) {
            this.LJIILJJIL = C831790WdK.LIZ(this.LJIJJ.getContext(), R.drawable.__res_0x7f082aac, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LJIJJ.getContext(), R.color.__res_0x7f060198));
        }
        if (this.LJIILJJIL == null) {
            return;
        }
        int iLIZJ2 = C1621630sBy.LIZJ(16.0f);
        if (NotificationDetailAdaptLargeFontExp.LIZ()) {
            int iLJFF = C19448610wD.LJFF(iLIZJ2);
            this.LJIILJJIL.setBounds(0, 0, iLJFF, iLJFF);
        } else {
            this.LJIILJJIL.setBounds(0, 0, iLIZJ2, iLIZJ2);
        }
        this.LJIJJ.setCompoundDrawables(this.LJIILJJIL, null, null, null);
        DuxTextView duxTextView3 = this.LJIJJ;
        DuxTextView duxTextView4 = this.LJIL;
        if (duxTextView4 == null) {
            Bitmap bitmap = LightInteractionStableHelper.LIZ;
        } else {
            C1065250dia.LIZLLL(((Number) LightInteractionStableHelper.LJ.getValue()).intValue(), duxTextView4);
            LightInteractionStableHelper.LIZJ(duxTextView3, 6.0d);
        }
        this.LJIJJLI.setVisibility(0);
        this.LJIL.setTag("light_interaction_tag");
        this.LJIL.setVisibility(0);
        LightInteractionStableHelper.LIZIZ(this.LJIL, str2);
        LJIIIZ(this.LJII.loadMethod, "send_message", str);
        LJIIIZ(this.LJII.loadMethod, "heart", str);
    }

    public static void LJIIJ(String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("account_type", str);
        eventMapBuilderNewBuilder.appendParam("action_type", str2);
        eventMapBuilderNewBuilder.appendParam("panel_level", 1);
        if (!TextUtils.equals(str2, "send")) {
            eventMapBuilderNewBuilder.appendParam("click_type", str3);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_message_reply_im", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.lightinteractive.LightInteractionHelper", "com.ss.android.ugc.aweme.socialnotice.view.lightinteractive.LightInteractionHelper", "mobFastReplyClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }

    public final void LJIIIZ(String str, String buttonName, String str2) {
        if ("cache".equals(str)) {
            return;
        }
        String nid = this.LJII.getNid();
        if (nid == null) {
            nid = "";
        }
        Bitmap bitmap = LightInteractionStableHelper.LIZ;
        Intrinsics.checkNotNullParameter(buttonName, "buttonName");
        Set<String> set = LightInteractionStableHelper.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(nid);
        sb.append(buttonName);
        if (set.contains(StringBuilderCache.release(sb))) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(nid);
        sb2.append(buttonName);
        set.add(StringBuilderCache.release(sb2));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("button_name", buttonName);
        eventMapBuilderNewBuilder.appendParam("account_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_message_btn_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.lightinteractive.LightInteractionHelper", "com.ss.android.ugc.aweme.socialnotice.view.lightinteractive.LightInteractionHelper", "mobButtonShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(int r19, X.C2243081Ck3 r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2242951Cjq.LJI(int, X.1Ck3, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x022d A[PHI: r0
      0x022d: PHI (r0v63 com.ss.android.ugc.aweme.feed.model.Aweme) = 
      (r0v20 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r0v27 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r0v64 com.ss.android.ugc.aweme.feed.model.Aweme)
     binds: [B:88:0x0367, B:56:0x022b, B:44:0x0203] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(int r23, X.C2243081Ck3 r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 930
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2242951Cjq.LJIILL(int, X.1Ck3, boolean):void");
    }

    public final boolean LJ(int i, InterfaceC2243071Ck2 interfaceC2243071Ck2, C2243081Ck3 c2243081Ck3, LightInteractionType lightInteractionType) {
        if (interfaceC2243071Ck2.LJ(this.LJII, c2243081Ck3)) {
            if (i == 0 || i == 2) {
                if (lightInteractionType == LightInteractionType.REPLY) {
                    LJI(5, c2243081Ck3, null);
                } else if (lightInteractionType == LightInteractionType.LIGHT) {
                    LJIILL(5, c2243081Ck3, false);
                    return false;
                }
            }
            return false;
        }
        return interfaceC2243071Ck2.LJFF(this.LJII, c2243081Ck3);
    }

    public static void LIZ(ConstraintLayout constraintLayout, RemoteImageView remoteImageView, RemoteImageView remoteImageView2, FrameLayout frameLayout) {
        if (!NotificationDetailAdaptLargeFontExp.LIZ()) {
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.width = UnitUtils.dp2px(48.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams);
            ViewGroup.LayoutParams layoutParams2 = remoteImageView.getLayoutParams();
            layoutParams2.width = UnitUtils.dp2px(40.0d);
            remoteImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams2);
            ViewGroup.LayoutParams layoutParams3 = remoteImageView2.getLayoutParams();
            layoutParams3.width = UnitUtils.dp2px(40.0d);
            remoteImageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView2, layoutParams3);
            ViewGroup.LayoutParams layoutParams4 = frameLayout.getLayoutParams();
            layoutParams4.width = UnitUtils.dp2px(43.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams4);
        }
        remoteImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        remoteImageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    public final void LJIILLIIL(boolean z, User user, String str, FrameLayout frameLayout) {
        String configName;
        if (user == null) {
            return;
        }
        if (IMProxy.get().getExperimentService().LIZIZ(user.getSecUid())) {
            IMLog.i("无按钮 - 对方命中反转实验");
            return;
        }
        if (user.getUid() != null && !user.getUid().isEmpty() && C19315810an.LIZJ(user)) {
            if (z) {
                if (this.LJII.readTime != null && (System.currentTimeMillis() / 1000) - this.LJII.readTime.longValue() < 86400) {
                    frameLayout.setVisibility(0);
                    this.LIZIZ.setVisibility(8);
                    this.LIZJ.setVisibility(0);
                    LJIIJJI(str, "text_reply");
                    LJIIIZ(this.LJII.loadMethod, "send_message", str);
                    IMLog.i("显示回复按钮，已读但在12h内");
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("无按钮 - 超过频控时间或未下发数据， readTime = ");
                sb.append(this.LJII.readTime);
                sb.append("当前时间： ");
                sb.append(System.currentTimeMillis() / 1000);
                IMLog.i(StringBuilderCache.release(sb));
                return;
            }
            String str2 = C778440UYt.LIZ;
            if (C778440UYt.LIZIZ(this.LJII.getNid())) {
                frameLayout.setVisibility(0);
                this.LIZIZ.setVisibility(8);
                this.LIZJ.setVisibility(0);
                LJIIJJI(str, "text_reply");
                LJIIIZ(this.LJII.loadMethod, "send_message", str);
                IMLog.i("显示回复按钮，已读并且已点击");
                return;
            }
            this.LIZJ.setVisibility(8);
            ILightInteractionService interactionService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getInteractionService();
            InterfaceC2243071Ck2 interfaceC2243071Ck2 = this.LJIIJJI;
            if (interfaceC2243071Ck2 != null) {
                configName = interfaceC2243071Ck2.getConfigName();
            } else {
                configName = "notice_box";
            }
            User curUser = AccountProxyService.userService().getCurUser();
            if (IMProxy.get().getExperimentService().LLIIIILZ() && curUser != null && curUser.isBusinessAccount()) {
                frameLayout.setVisibility(0);
                this.LIZIZ.setVisibility(8);
                this.LIZJ.setVisibility(0);
                LJIIJJI(str, "text_reply");
                LJIIIZ(this.LJII.loadMethod, "send_message", str);
                IMLog.i("B类账号显示回复按钮");
                return;
            }
            EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = interactionService.LJIIIIZZ(configName, user.getSecUid());
            this.LJIIIIZZ = entryLightInteractionConfLJIIIIZZ;
            String strLIZIZ = interactionService.LIZIZ(entryLightInteractionConfLJIIIIZZ);
            if (!strLIZIZ.isEmpty()) {
                FrescoHelper.bindImage((RemoteImageView) this.LIZIZ, strLIZIZ);
                this.LIZIZ.setVisibility(0);
                frameLayout.setVisibility(0);
                IMLog.i("显示戳一戳");
                LJIIJJI(str, "emoji_reply");
                LJIIIZ(this.LJII.loadMethod, "heart", str);
                return;
            }
            IMLog.i("不显示戳一戳， 配置平台未下发数据");
            this.LIZIZ.setVisibility(8);
            frameLayout.setVisibility(8);
            return;
        }
        IMLog.i("无按钮 - 用户不符合-非双关");
    }

    public final void LJIIZILJ(boolean z, User user, String str, C2242301Cin c2242301Cin, boolean z2) {
        int type;
        EntryLightInteractionConf entryLightInteractionConf;
        C815420Vs1 c815420Vs1;
        if (user == null) {
            return;
        }
        if (IMProxy.get().getExperimentService().LIZIZ(user.getSecUid())) {
            IMLog.i("LightInteractionHelper", "无按钮 - 对方命中反转实验");
            return;
        }
        if (user.getUid() != null && !user.getUid().isEmpty() && C19315810an.LIZJ(user)) {
            if (c2242301Cin != null && c2242301Cin.LJJII() != null) {
                type = c2242301Cin.LJJII().LIZ();
            } else {
                type = InteractiveGeneralActionStyleType.TYPE_DEFAULT.getType();
            }
            if (type != InteractiveGeneralActionStyleType.TYPE_DEFAULT.getType()) {
                return;
            }
            if (z2) {
                List<C815420Vs1> listLIZ = null;
                if (c2242301Cin != null && c2242301Cin.LIZIZ() != null) {
                    listLIZ = c2242301Cin.LIZIZ().LIZ();
                }
                if (CollectionUtils.isEmpty(listLIZ) || listLIZ.size() <= 0 || (c815420Vs1 = listLIZ.get(0)) == null || c815420Vs1.LIZ() != InteractiveGeneralActionType.TYPE_LIGHT_INTERACTION.getType()) {
                    return;
                }
            }
            this.LJIJI.setVisibility(0);
            int i = this.LJIILLIIL;
            if (i == 1) {
                C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(this.LJIJI);
                c1317904z0LIZ.LIZJ.setCornerRadius(UnitUtils.dp2px(6.0d));
                c1317904z0LIZ.LIZ(R.color.__res_0x7f06001d);
                c1317904z0LIZ.LIZJ();
                if (!z) {
                    String str2 = C778440UYt.LIZ;
                    if (!C778440UYt.LIZIZ(this.LJII.getNid())) {
                        User curUser = AccountProxyService.userService().getCurUser();
                        if (IMProxy.get().getExperimentService().LLIIIILZ() && curUser != null && curUser.isBusinessAccount()) {
                            LJIJI(str);
                            IMLog.i("LightInteractionHelper", "B类账号显示回复按钮");
                            return;
                        }
                        String strLJII = LJII(user);
                        if (!strLJII.isEmpty() && (entryLightInteractionConf = this.LJIIIIZZ) != null) {
                            String strLJFF = entryLightInteractionConf.LJFF();
                            this.LJIJJ.setTag("light_interaction_tag");
                            this.LJIJJ.setText(strLJFF);
                            DuxTextView duxTextView = this.LJIJJ;
                            duxTextView.setContentDescription(duxTextView.getContext().getString(R.string.__res_0x7f11639b, strLJFF));
                            LightInteractionStableHelper.LIZIZ(this.LJIJJ, strLJII);
                            LightInteractionStableHelper.LIZJ(this.LJIJJ, 8.0d);
                            this.LJIJJLI.setVisibility(8);
                            this.LJIL.setVisibility(8);
                            LJIIIZ(this.LJII.loadMethod, "heart", str);
                            IMLog.i("LightInteractionHelper", "显示戳一戳");
                            return;
                        }
                        IMLog.i("LightInteractionHelper", "不显示戳一戳， 配置平台未下发数据");
                        this.LJIJI.setVisibility(8);
                        return;
                    }
                }
                LJIJI(str);
                IMLog.i("LightInteractionHelper", "显示回复按钮，已读或者已点击");
                return;
            }
            if (i != 2) {
                return;
            }
            User curUser2 = AccountProxyService.userService().getCurUser();
            if (IMProxy.get().getExperimentService().LLIIIILZ() && curUser2 != null && curUser2.isBusinessAccount()) {
                LJIJI(str);
                IMLog.i("LightInteractionHelper", "B类账号显示回复按钮");
                return;
            }
            String strLJII2 = LJII(user);
            if (!z) {
                String str3 = C778440UYt.LIZ;
                if (!C778440UYt.LIZIZ(this.LJII.getNid())) {
                    if (!strLJII2.isEmpty()) {
                        LJIJ(str, strLJII2);
                        IMLog.i("LightInteractionHelper", "显示融合Button");
                        return;
                    } else {
                        IMLog.i("LightInteractionHelper", "不显示戳一戳， 配置平台未下发数据");
                        this.LJIJI.setVisibility(8);
                        return;
                    }
                }
            }
            if (!strLJII2.isEmpty()) {
                LJIJ(str, strLJII2);
                IMLog.i("LightInteractionHelper", "显示融合Button，已读或者已点击");
                return;
            } else {
                LJIJI(str);
                IMLog.i("LightInteractionHelper", "btnUrl为空，显示回复按钮");
                return;
            }
        }
        IMLog.i("LightInteractionHelper", "无按钮 - 用户不符合-非双关");
    }

    public C2242951Cjq(Activity activity, RemoteRoundImageView remoteRoundImageView, ImageView imageView, View view, View view2, DmtTextView dmtTextView, RelationLabelTextView relationLabelTextView) {
        this.LJIILLIIL = NoticePageStableOptExperiment.LIZ();
        Lazy lazy = NoticePageStableMixBtnOptExperiment.LIZIZ;
        this.LJIIZILJ = ((C20464214vd) lazy.getValue()).LIZIZ();
        this.LJIJ = Boolean.valueOf(((C20464214vd) lazy.getValue()).LIZ() == 1);
        this.LIZ = activity;
        this.LIZIZ = remoteRoundImageView;
        this.LIZJ = imageView;
        this.LJI = view;
        this.LIZLLL = view2;
        this.LJ = dmtTextView;
        this.LJFF = relationLabelTextView;
        this.LJIIIZ = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getUserActiveStatusService().LJIIJ(dmtTextView, UserActiveFetchScene.SOCIAL_HEARTBEAT, activity);
    }

    public C2242951Cjq(Activity activity, RemoteRoundImageView remoteRoundImageView, ImageView imageView, View view, View view2, DmtTextView dmtTextView, RelationLabelTextView relationLabelTextView, View view3, DuxTextView duxTextView, View view4, DuxTextView duxTextView2) {
        this(activity, remoteRoundImageView, imageView, view, view2, dmtTextView, relationLabelTextView);
        this.LJIJI = view3;
        this.LJIJJ = duxTextView;
        this.LJIJJLI = view4;
        this.LJIL = duxTextView2;
    }
}
