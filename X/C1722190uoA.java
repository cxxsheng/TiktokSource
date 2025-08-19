package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.MultiTypeInputPanelWith2Row;
import com.ss.android.ugc.aweme.im.business.chat.platform.pluspanel.PlatformPlusPanelChannel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uoA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1722190uoA {
    public final View LIZ;
    public final InputPanelParams LIZIZ;
    public final RemoteImageView LIZJ;
    public final DmtTextView LIZLLL;
    public final View LJ;
    public final View LJFF;
    public final DmtTextView LJI;
    public final View LJII;
    public AbstractC1722200uoB LJIIIIZZ;
    public Boolean LJIIIZ;
    public Integer LJIIJ;
    public final /* synthetic */ MultiTypeInputPanelWith2Row LJIIJJI;

    public final void LIZ() {
        String strLIZJ;
        boolean zLIZ;
        AbstractC1722200uoB abstractC1722200uoB = this.LJIIIIZZ;
        if (abstractC1722200uoB != null) {
            strLIZJ = abstractC1722200uoB.LIZJ();
        } else {
            strLIZJ = null;
        }
        AbstractC1722200uoB abstractC1722200uoB2 = this.LJIIIIZZ;
        if (abstractC1722200uoB2 != null) {
            zLIZ = abstractC1722200uoB2.LIZ();
        } else {
            zLIZ = false;
        }
        if (zLIZ) {
            if (strLIZJ != null && strLIZJ.length() != 0) {
                this.LJI.setText(strLIZJ);
                this.LJI.setVisibility(0);
                this.LJII.setVisibility(8);
                return;
            } else {
                this.LJI.setVisibility(8);
                this.LJII.setVisibility(0);
                return;
            }
        }
        this.LJI.setVisibility(8);
        this.LJII.setVisibility(8);
    }

    public C1722190uoA(MultiTypeInputPanelWith2Row multiTypeInputPanelWith2Row, View itemView, InputPanelParams params) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJJI = multiTypeInputPanelWith2Row;
        this.LIZ = itemView;
        this.LIZIZ = params;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m7p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2ij_res_0x7f0ab963);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZLLL = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pet);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4mz_res_0x7f0ac6b2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2f9_res_0x7f0ab902);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJI = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3_a_res_0x7f0ac415);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.LJIIIZ = Boolean.FALSE;
        new C0MXZ().LJIIJ(itemView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new View.OnClickListener() { // from class: X.0uo9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1722180uo9.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1722180uo9 viewOnClickListenerC1722180uo9, View view) {
                String string;
                String str;
                String conversationId;
                int iIntValue;
                String singleChatFromUserId;
                String str2;
                String str3;
                String enterFromForMob;
                String enterFromForMob2;
                String singleChatFromUserId2;
                String string2;
                InputPanelParams inputPanelParams;
                SessionInfo sessionInfo;
                List<Long> singleChatFromRoleIds;
                InputPanelParams inputPanelParams2;
                SessionInfo sessionInfo2;
                InputPanelParams inputPanelParams3;
                SessionInfo sessionInfo3;
                InputPanelParams inputPanelParams4;
                SessionInfo sessionInfo4;
                InputPanelParams inputPanelParams5;
                SessionInfo sessionInfo5;
                IMUser singleChatFromUser;
                List<Long> roleIds;
                InputPanelParams inputPanelParams6;
                SessionInfo sessionInfo6;
                InputPanelParams inputPanelParams7;
                SessionInfo sessionInfo7;
                InputPanelParams inputPanelParams8;
                SessionInfo sessionInfo8;
                viewOnClickListenerC1722180uo9.getClass();
                String simpleName = null;
                if (!C1373505Ja.LIZIZ(view, 1200)) {
                    AbstractC1722200uoB abstractC1722200uoB = viewOnClickListenerC1722180uo9.a.LJIIIIZZ;
                    if (abstractC1722200uoB != null && PlatformAbility.LIZIZ.getFeedLiveShare().LJIIIIZZ(abstractC1722200uoB)) {
                        IMLog.i("onPanelClick");
                        C1726890uvk.LIZLLL(abstractC1722200uoB, abstractC1722200uoB.LIZ.LIZ);
                    }
                    Activity activity = ViewUtils.getActivity(viewOnClickListenerC1722180uo9.a.LIZ);
                    if (activity != null) {
                        Fragment fragmentLIZ = C1728220uxt.LIZ(8, view);
                        AbstractC1722200uoB abstractC1722200uoB2 = viewOnClickListenerC1722180uo9.a.LJIIIIZZ;
                        if (abstractC1722200uoB2 != null) {
                            abstractC1722200uoB2.LJII(activity, fragmentLIZ);
                        }
                        AbstractC1722200uoB abstractC1722200uoB3 = viewOnClickListenerC1722180uo9.a.LJIIIIZZ;
                        if (abstractC1722200uoB3 != null) {
                            abstractC1722200uoB3.LJI("click_btn");
                        }
                        viewOnClickListenerC1722180uo9.a.LIZ();
                        C1722190uoA c1722190uoA = viewOnClickListenerC1722180uo9.a;
                        AbstractC1722200uoB abstractC1722200uoB4 = c1722190uoA.LJIIIIZZ;
                        CharSequence text = c1722190uoA.LIZLLL.getText();
                        if (text != null) {
                            string = text.toString();
                        } else {
                            string = null;
                        }
                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                        if (platformAbility.getFeedLiveShare().LJIIIIZZ(abstractC1722200uoB4) || ((abstractC1722200uoB4 instanceof PlatformPlusPanelChannel) && platformAbility.getFeedLiveShare().LJIIIIZZ(((PlatformPlusPanelChannel) abstractC1722200uoB4).LIZLLL))) {
                            C1854550yFe.LJLJL(C0FQE.LIZIZ().getUid(), "co_play_watch", null);
                        }
                        if (platformAbility.getEnterprise().LJJIIJ(abstractC1722200uoB4)) {
                            Intrinsics.checkNotNull(abstractC1722200uoB4);
                            C571090MLg.LJFF(abstractC1722200uoB4.LIZ.LIZ, "click_chat_compontent_button");
                        }
                        HashMap map = new HashMap();
                        if (abstractC1722200uoB4 != null && (inputPanelParams8 = abstractC1722200uoB4.LIZ) != null && (sessionInfo8 = inputPanelParams8.LIZ) != null && sessionInfo8.isSingleChat()) {
                            str = "private";
                        } else {
                            str = "group";
                        }
                        map.put("chat_type", str);
                        map.put("enter_from", "chat");
                        if (abstractC1722200uoB4 != null && (inputPanelParams7 = abstractC1722200uoB4.LIZ) != null && (sessionInfo7 = inputPanelParams7.LIZ) != null) {
                            conversationId = sessionInfo7.getConversationId();
                        } else {
                            conversationId = null;
                        }
                        map.put("conversation_id", conversationId);
                        Integer num = c1722190uoA.LJIIJ;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        map.put("page_order", String.valueOf(iIntValue + 1));
                        if (abstractC1722200uoB4 != null && (inputPanelParams6 = abstractC1722200uoB4.LIZ) != null && (sessionInfo6 = inputPanelParams6.LIZ) != null) {
                            singleChatFromUserId = sessionInfo6.getSingleChatFromUserId();
                        } else {
                            singleChatFromUserId = null;
                        }
                        for (Map.Entry entry : ((LinkedHashMap) C1717280ugF.LJFF(singleChatFromUserId)).entrySet()) {
                            map.put(entry.getKey(), entry.getValue());
                        }
                        map.put("click_position", string);
                        Map<String, String> logExtras = c1722190uoA.LIZIZ.LIZ.getLogExtras();
                        if (logExtras != null) {
                            str2 = logExtras.get(MiPushMessage.KEY_EXTRA);
                        } else {
                            str2 = null;
                        }
                        map.put("extra_data", str2);
                        if (abstractC1722200uoB4 != null && (inputPanelParams5 = abstractC1722200uoB4.LIZ) != null && (sessionInfo5 = inputPanelParams5.LIZ) != null && (singleChatFromUser = sessionInfo5.getSingleChatFromUser()) != null && (roleIds = singleChatFromUser.getRoleIds()) != null && roleIds.contains(5L)) {
                            str3 = ProfileManager.VERSION;
                        } else {
                            str3 = "0";
                        }
                        map.put("is_life_account_chat", str3);
                        if (abstractC1722200uoB4 != null && (inputPanelParams4 = abstractC1722200uoB4.LIZ) != null && (sessionInfo4 = inputPanelParams4.LIZ) != null) {
                            enterFromForMob = sessionInfo4.getEnterFromForMob();
                        } else {
                            enterFromForMob = null;
                        }
                        map.put("chat_enter_page", enterFromForMob);
                        if (abstractC1722200uoB4 != null && (inputPanelParams3 = abstractC1722200uoB4.LIZ) != null && (sessionInfo3 = inputPanelParams3.LIZ) != null) {
                            enterFromForMob2 = sessionInfo3.getEnterFromForMob();
                        } else {
                            enterFromForMob2 = null;
                        }
                        map.put("chat_enter_method", enterFromForMob2);
                        if (abstractC1722200uoB4 != null && (inputPanelParams2 = abstractC1722200uoB4.LIZ) != null && (sessionInfo2 = inputPanelParams2.LIZ) != null) {
                            singleChatFromUserId2 = sessionInfo2.getSingleChatFromUserId();
                        } else {
                            singleChatFromUserId2 = null;
                        }
                        map.put("to_user_id", singleChatFromUserId2);
                        if (abstractC1722200uoB4 != null && (inputPanelParams = abstractC1722200uoB4.LIZ) != null && (sessionInfo = inputPanelParams.LIZ) != null && (singleChatFromRoleIds = sessionInfo.getSingleChatFromRoleIds()) != null) {
                            string2 = singleChatFromRoleIds.toString();
                        } else {
                            string2 = null;
                        }
                        map.put("peer_role_ids", string2);
                        C1866710yZG.LJFF("chat_menu_click", map);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1722180uo9.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.inp.pa.MultiTypeInputPanelWith2Row$MultiTypeInputPanelItem$1", "com_ss_android_ugc_aweme_im_business_chat_feature_input_panel_MultiTypeInputPanelWith2Row$MultiTypeInputPanelItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
