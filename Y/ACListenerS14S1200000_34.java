package Y;

import X.AbstractC1751480vZP;
import X.C0XNL;
import X.C1708590uSE;
import X.C1726050uuO;
import X.C1731290v2q;
import X.C1736770vBg;
import X.C1745020vOz;
import X.C1751270vZ4;
import X.C1751500vZR;
import X.C1751510vZS;
import X.C1832970xgq;
import X.C1833610xhs;
import X.C1848800y6N;
import X.C397450FbQ;
import X.C399500Fej;
import X.C399510Fek;
import X.C679380Qe5;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.apm.util.NetUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.ActionType;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.TopMsgConfirmDialog;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.AudioConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.service.model.SwitchType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.exview.ExView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.File;
import kotlin.Pair;

/* loaded from: classes29.dex */
public class ACListenerS14S1200000_34 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NumberFormatException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS14S1200000_34 aCListenerS14S1200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS14S1200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S1200000_34.class.getName());
            LIZ$0(aCListenerS14S1200000_34, view);
        }
    }

    public static final void onClick$1(ACListenerS14S1200000_34 aCListenerS14S1200000_34, View view) throws NumberFormatException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS14S1200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S1200000_34.class.getName());
            LIZ$1(aCListenerS14S1200000_34, view);
        }
    }

    public static final void onClick$2(ACListenerS14S1200000_34 aCListenerS14S1200000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS14S1200000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S1200000_34.class.getName());
            LIZ$2(aCListenerS14S1200000_34, view);
        }
    }

    public static void LIZ$1(ACListenerS14S1200000_34 aCListenerS14S1200000_34, View view) throws NumberFormatException {
        int i;
        String simpleName;
        SwitchType switchType = ((C1832970xgq) ((C397450FbQ) aCListenerS14S1200000_34.l1)).LJI;
        if (switchType == null) {
            i = -1;
        } else {
            i = C1708590uSE.LIZ[switchType.ordinal()];
        }
        String str = "0";
        if (i != 1) {
            if (i == 2) {
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                if (GroupConfigsManager.LJJJLZIJ(aCListenerS14S1200000_34.s0)) {
                    C399500Fej c399500FejLIZ = C399510Fek.LIZ();
                    long j = Long.parseLong(aCListenerS14S1200000_34.s0);
                    if (((C679380Qe5) aCListenerS14S1200000_34.l2).D1()) {
                        str = ProfileManager.VERSION;
                    }
                    final C679380Qe5 c679380Qe5 = (C679380Qe5) aCListenerS14S1200000_34.l2;
                    final String str2 = aCListenerS14S1200000_34.s0;
                    c399500FejLIZ.LIZ(j, 8, str, new IRequestListener<Object>() { // from class: X.0vWV
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            CrashlyticsWrapper.log("setDisableHufenJoin fail");
                            C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Object obj) {
                            String str3;
                            c679380Qe5.setSwitchCheck(!r1.D1());
                            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                            int i2 = !c679380Qe5.D1() ? 1 : 0;
                            String str4 = str2;
                            Keva keva = c1754050vdYLJ.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("key_disable_hufen_join");
                            sb.append(str4);
                            keva.storeInt(StringBuilderCache.release(sb), i2);
                            if (c679380Qe5.D1()) {
                                str3 = "on";
                            } else {
                                str3 = "off";
                            }
                            C1854550yFe.LJJLIIIJILLIZJL("forbid_spread_video_enter_group", str3);
                        }
                    });
                }
            }
        } else {
            GroupConfigsManager groupConfigsManager2 = GroupConfigsManager.LIZ;
            if (GroupConfigsManager.LJJJLL(aCListenerS14S1200000_34.s0)) {
                C399500Fej c399500FejLIZ2 = C399510Fek.LIZ();
                long j2 = Long.parseLong(aCListenerS14S1200000_34.s0);
                if (((C679380Qe5) aCListenerS14S1200000_34.l2).D1()) {
                    str = ProfileManager.VERSION;
                }
                final C679380Qe5 c679380Qe52 = (C679380Qe5) aCListenerS14S1200000_34.l2;
                final String str3 = aCListenerS14S1200000_34.s0;
                c399500FejLIZ2.LIZ(j2, 7, str, new IRequestListener<Object>() { // from class: X.0vWU
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        CrashlyticsWrapper.log("setDisableAdvJoin fail");
                        C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Object obj) {
                        String str4;
                        c679380Qe52.setSwitchCheck(!r1.D1());
                        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                        int i2 = !c679380Qe52.D1() ? 1 : 0;
                        String str5 = str3;
                        Keva keva = c1754050vdYLJ.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("key_disable_adv_join");
                        sb.append(str5);
                        keva.storeInt(StringBuilderCache.release(sb), i2);
                        if (c679380Qe52.D1()) {
                            str4 = "on";
                        } else {
                            str4 = "off";
                        }
                        C1854550yFe.LJJLIIIJILLIZJL("forbid_ad_user_enter_group", str4);
                    }
                });
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S1200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.entrylimit.GroupSettingSwitchGroup$bindData$2$2", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_entrylimit_GroupSettingSwitchGroup$bindData$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS14S1200000_34 aCListenerS14S1200000_34, View view) {
        String strLIZIZ;
        Long lLIZ;
        AudioConfig audioConfigLIZ;
        AudioConfig audioConfigLIZ2;
        float fLJII;
        ExView exView = ((C1751510vZS) aCListenerS14S1200000_34.l1).LJI;
        if (exView != null) {
            exView.setVisibility(8);
        }
        C1751510vZS c1751510vZS = (C1751510vZS) aCListenerS14S1200000_34.l1;
        boolean z = false;
        if (c1751510vZS.LJII == null) {
            c1751510vZS.LJII = new C1833610xhs(c1751510vZS, false);
        }
        C1833610xhs c1833610xhs = ((C1751510vZS) aCListenerS14S1200000_34.l1).LJII;
        if (c1833610xhs != null && c1833610xhs.LIZLLL()) {
            z = true;
        }
        String simpleName = null;
        if (z) {
            C1751510vZS c1751510vZS2 = (C1751510vZS) aCListenerS14S1200000_34.l1;
            C1833610xhs c1833610xhs2 = c1751510vZS2.LJII;
            if (c1833610xhs2 != null) {
                fLJII = c1833610xhs2.LJII("");
            } else {
                fLJII = 0.0f;
            }
            c1751510vZS2.LJIIIIZZ = fLJII;
        } else {
            C1833610xhs c1833610xhs3 = ((C1751510vZS) aCListenerS14S1200000_34.l1).LJII;
            if (c1833610xhs3 != null) {
                C1751500vZR c1751500vZR = new AbstractC1751480vZP() { // from class: X.0vZR
                };
                ImSecurityInterventionConfig imSecurityInterventionConfig = (ImSecurityInterventionConfig) aCListenerS14S1200000_34.l2;
                if (imSecurityInterventionConfig != null && (audioConfigLIZ2 = imSecurityInterventionConfig.LIZ()) != null) {
                    strLIZIZ = audioConfigLIZ2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                C1751270vZ4 c1751270vZ4 = new C1751270vZ4(c1751500vZR, strLIZIZ);
                c1751270vZ4.LIZJ().LIZ = new File(aCListenerS14S1200000_34.s0);
                ImSecurityInterventionConfig imSecurityInterventionConfig2 = (ImSecurityInterventionConfig) aCListenerS14S1200000_34.l2;
                if (imSecurityInterventionConfig2 != null && (audioConfigLIZ = imSecurityInterventionConfig2.LIZ()) != null) {
                    lLIZ = audioConfigLIZ.LIZ();
                } else {
                    lLIZ = null;
                }
                c1751270vZ4.LIZJ().LIZIZ = lLIZ;
                c1751270vZ4.LIZJ().LIZLLL = ((C1751510vZS) aCListenerS14S1200000_34.l1).LJIIIIZZ;
                c1751270vZ4.LIZIZ("");
                c1833610xhs3.LJIIIIZZ(c1751270vZ4.LIZ());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S1200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sec.det3.sky1.dia14.pa.w.SecurityAudioDelegate$bindAudioInfo$1", "com_ss_android_ugc_aweme_im_security_detectors_skyeye_dialogs_panel_widget_SecurityAudioDelegate$bindAudioInfo$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS14S1200000_34 aCListenerS14S1200000_34, View view) {
        Integer numValueOf;
        String str;
        String str2;
        String str3;
        Member member;
        String simpleName = null;
        if (!NetUtils.isNetworkAvailable(((TopMsgConfirmDialog) aCListenerS14S1200000_34.l1).getContext())) {
            C1745020vOz.LJII(((TopMsgConfirmDialog) aCListenerS14S1200000_34.l1).getContext(), R.string.__res_0x7f114b7c, 0, 12);
        } else {
            TopMsgConfirmDialog topMsgConfirmDialog = (TopMsgConfirmDialog) aCListenerS14S1200000_34.l1;
            if (!topMsgConfirmDialog.isUnTop) {
                topMsgConfirmDialog.mayUnmarkTheOneReplaced(topMsgConfirmDialog.getMsgReplaceOldOnePair());
            }
            final TopMsgConfirmDialog topMsgConfirmDialog2 = (TopMsgConfirmDialog) aCListenerS14S1200000_34.l1;
            C1736770vBg.LJIILJJIL(topMsgConfirmDialog2.message, !topMsgConfirmDialog2.isUnTop, ActionType.CONV_TOP_MSG, new IRequestListener<Long>() { // from class: X.0vRd
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    IMModuleTag iMModuleTag = IMModuleTag.TopMsg;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("markMessage onFail, ");
                    sb.append(topMsgConfirmDialog2.isUnTop);
                    sb.append(",msgId:");
                    sb.append(topMsgConfirmDialog2.message.getMsgId());
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    C1745020vOz.LJII(topMsgConfirmDialog2.getContext(), R.string.__res_0x7f112c3b, 0, 12);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Long l) {
                    IMModuleTag iMModuleTag = IMModuleTag.TopMsg;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("markMessage onSuccess, ");
                    sb.append(topMsgConfirmDialog2.isUnTop);
                    sb.append(",msgId:");
                    sb.append(topMsgConfirmDialog2.message.getMsgId());
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                }
            });
            String str4 = C1848800y6N.LIZ;
            String conversationId = ((TopMsgConfirmDialog) aCListenerS14S1200000_34.l1).message.getConversationId();
            String str5 = "";
            if (conversationId == null) {
                conversationId = "";
            }
            String str6 = aCListenerS14S1200000_34.s0;
            String conversationId2 = ((TopMsgConfirmDialog) aCListenerS14S1200000_34.l1).message.getConversationId();
            if (conversationId2 != null) {
                str5 = conversationId2;
            }
            Conversation conversation = (Conversation) aCListenerS14S1200000_34.l2;
            if (conversation != null && (member = conversation.getMember()) != null) {
                numValueOf = Integer.valueOf(member.getRole());
            } else {
                numValueOf = null;
            }
            int value = GroupRole.OWNER.getValue();
            if (numValueOf != null && numValueOf.intValue() == value) {
                str = "owner";
            } else {
                int value2 = GroupRole.MANAGER.getValue();
                if (numValueOf != null && numValueOf.intValue() == value2) {
                    str = "manager";
                } else {
                    str = "member";
                }
            }
            int iLIZJ = C1731290v2q.LIZJ(((TopMsgConfirmDialog) aCListenerS14S1200000_34.l1).message);
            Pair pairLIZJ = C1726050uuO.LIZJ(((TopMsgConfirmDialog) aCListenerS14S1200000_34.l1).message);
            if (pairLIZJ != null) {
                str2 = (String) pairLIZJ.getFirst();
            } else {
                str2 = null;
            }
            Pair pairLIZJ2 = C1726050uuO.LIZJ(((TopMsgConfirmDialog) aCListenerS14S1200000_34.l1).message);
            if (pairLIZJ2 != null) {
                str3 = (String) pairLIZJ2.getSecond();
            } else {
                str3 = null;
            }
            C1848800y6N.LLILII(iLIZJ, conversationId, "popup", str6, str5, str, str2, str3);
            ((TopMsgConfirmDialog) aCListenerS14S1200000_34.l1).dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S1200000_34.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.topmsg.TopMsgConfirmDialog$initView$2", "com_ss_android_ugc_aweme_im_business_chat_feature_topmsg_TopMsgConfirmDialog$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS14S1200000_34(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
