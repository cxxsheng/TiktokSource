package X;

import Y.ACListenerS0S1200000_2;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uJL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703080uJL {
    public View LIZ;
    public View LIZIZ;
    public DmtTextView LIZJ;
    public DmtTextView LIZLLL;
    public View LJ;

    public final void LIZJ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.content_layout);
    }

    public static int LIZIZ(SystemContent.ExamTemplete examTemplete) {
        if (examTemplete == null) {
            return 0;
        }
        if (examTemplete.getType() == 1) {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(examTemplete.getExamId());
            sb.append('_');
            sb.append(examTemplete.getExamSubId());
            return c1754050vdYLJ.LJJ(StringBuilderCache.release(sb));
        }
        return C1754050vdY.LJ().LJJ(String.valueOf(examTemplete.getExamId()));
    }

    public final void LIZ(View view, Message message, BaseContent baseContent, SessionInfo sessionInfo, boolean z) {
        SystemContent extContent;
        SystemContent.ExamTemplete[] examTemplete;
        SystemContent extContent2;
        SystemContent.ExamTemplete[] examTemplete2;
        SystemContent.ExamTemplete examTemplete3;
        SystemContent extContent3;
        SystemContent.ExamTemplete[] examTemplete4;
        SystemContent extContent4;
        SystemContent.ExamTemplete[] examTemplete5;
        SystemContent.ExamTemplete examTemplete6;
        int maxExamTryTimes;
        String examUrl;
        Integer numValueOf;
        SystemContent.ExamTemplete examTemplete7;
        Integer numValueOf2;
        SystemContent.ExamTemplete[] examTemplete8;
        SystemContent.ExamTemplete examTemplete9;
        SystemContent.ExamTemplete[] examTemplete10;
        SystemContent.ExamTemplete examTemplete11;
        SystemContent.ExamTemplete[] examTemplete12;
        SystemContent.ExamTemplete[] examTemplete13;
        SystemContent.ExamTemplete examTemplete14;
        SystemContent.ExamTemplete[] examTemplete15;
        SystemContent.ExamTemplete examTemplete16;
        SystemContent.ExamTemplete[] examTemplete17;
        SystemContent.ExamTemplete examTemplete18;
        SystemContent.ExamTemplete[] examTemplete19;
        SystemContent.ExamTemplete[] examTemplete20;
        SystemContent.ExamTemplete examTemplete21;
        SystemContent.ExamTemplete[] examTemplete22;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DmtTextView dmtTextView;
        View view2;
        if (message == null || view == null || sessionInfo == null) {
            return;
        }
        int examId = 0;
        if (C1712290uYC.LIZ(baseContent, Long.valueOf(message.getCreatedAt()))) {
            View view3 = this.LIZ;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            if (this.LIZIZ == null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k_d);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
                    return;
                }
                View viewInflate = ((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).inflate();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewInflate, new View.OnLongClickListener() { // from class: X.050v
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view4) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view4);
                        }
                        OperateMonitor.onLongClick(view4, ViewOnLongClickListenerC13262050v.class.getName());
                        return LIZ(this, view4);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC13262050v viewOnLongClickListenerC13262050v, View view4) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(viewOnLongClickListenerC13262050v.toString());
                                sb.append(',');
                                if (view4 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view4.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.ut.TextReceiveInvalidViewHolder$bind$1$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_utils_TextReceiveInvalidViewHolder$bind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        viewOnLongClickListenerC13262050v.getClass();
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
                if (this.LIZLLL == null) {
                    this.LIZLLL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2h7_res_0x7f0ab952);
                }
                DmtTextView dmtTextView2 = this.LIZLLL;
                if (dmtTextView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(dmtTextView2, new View.OnLongClickListener() { // from class: X.050w
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view4) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                return LIZ(this, view4);
                            }
                            OperateMonitor.onLongClick(view4, ViewOnLongClickListenerC13263050w.class.getName());
                            return LIZ(this, view4);
                        }

                        public static boolean LIZ(ViewOnLongClickListenerC13263050w viewOnLongClickListenerC13263050w, View view4) {
                            String simpleName;
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",3,");
                                    sb.append(viewOnLongClickListenerC13263050w.toString());
                                    sb.append(',');
                                    if (view4 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view4.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.ut.TextReceiveInvalidViewHolder$bind$1$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_utils_TextReceiveInvalidViewHolder$bind$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            viewOnLongClickListenerC13263050w.getClass();
                            if (Boolean.TRUE != null) {
                                return true;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    });
                }
                this.LIZIZ = viewInflate;
            }
            if (z && (view2 = this.LIZIZ) != null) {
                view2.setBackgroundResource(MessageCellStyleHelper.LIZ(false).LIZ);
            }
            if (baseContent != null && (extContent3 = baseContent.getExtContent()) != null && (examTemplete4 = extContent3.getExamTemplete()) != null && examTemplete4.length > 0 && baseContent != null && (extContent4 = baseContent.getExtContent()) != null && (examTemplete5 = extContent4.getExamTemplete()) != null && examTemplete5[0] != null) {
                Integer numValueOf3 = null;
                examTemplete = null;
                SystemContent.ExamTemplete examTemplete23 = null;
                numValueOf3 = null;
                numValueOf3 = null;
                if (this.LIZJ == null) {
                    View view4 = this.LIZIZ;
                    if (view4 != null) {
                        dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._1ou_res_0x7f0ab417);
                    } else {
                        dmtTextView = null;
                    }
                    this.LIZJ = dmtTextView;
                }
                if (this.LJ == null) {
                    View view5 = this.LIZIZ;
                    if (view5 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.divide_line);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }
                SystemContent extContent5 = baseContent.getExtContent();
                if (extContent5 != null && (examTemplete22 = extContent5.getExamTemplete()) != null) {
                    examTemplete6 = examTemplete22[0];
                } else {
                    examTemplete6 = null;
                }
                int iLIZIZ = LIZIZ(examTemplete6);
                SystemContent extContent6 = baseContent.getExtContent();
                int maxExamTryTimes2 = 3;
                if (extContent6 != null && (examTemplete20 = extContent6.getExamTemplete()) != null && (examTemplete21 = examTemplete20[0]) != null) {
                    maxExamTryTimes = examTemplete21.getMaxExamTryTimes();
                } else {
                    maxExamTryTimes = 3;
                }
                if (iLIZIZ > maxExamTryTimes) {
                    DmtTextView dmtTextView3 = this.LIZJ;
                    if (dmtTextView3 != null) {
                        dmtTextView3.setVisibility(8);
                    }
                    View view6 = this.LJ;
                    if (view6 != null) {
                        view6.setVisibility(8);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("answerCount:");
                    SystemContent extContent7 = baseContent.getExtContent();
                    if (extContent7 != null && (examTemplete19 = extContent7.getExamTemplete()) != null) {
                        examTemplete23 = examTemplete19[0];
                    }
                    sb.append(LIZIZ(examTemplete23));
                    sb.append(", maxCount:");
                    SystemContent extContent8 = baseContent.getExtContent();
                    if (extContent8 != null && (examTemplete17 = extContent8.getExamTemplete()) != null && (examTemplete18 = examTemplete17[0]) != null) {
                        maxExamTryTimes2 = examTemplete18.getMaxExamTryTimes();
                    }
                    sb.append(maxExamTryTimes2);
                    IMLog.i("TextReceiveInvalidViewHolder", StringBuilderCache.release(sb));
                } else {
                    DmtTextView dmtTextView4 = this.LIZJ;
                    if (dmtTextView4 != null) {
                        dmtTextView4.setVisibility(0);
                    }
                    View view7 = this.LJ;
                    if (view7 != null) {
                        view7.setVisibility(0);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    SystemContent extContent9 = baseContent.getExtContent();
                    if (extContent9 != null && (examTemplete15 = extContent9.getExamTemplete()) != null && (examTemplete16 = examTemplete15[0]) != null) {
                        examUrl = examTemplete16.getExamUrl();
                    } else {
                        examUrl = null;
                    }
                    sb2.append(examUrl);
                    sb2.append("&chat_type=1&cid=");
                    sb2.append(message.getConversationId());
                    sb2.append("&answer_type=");
                    SystemContent extContent10 = baseContent.getExtContent();
                    if (extContent10 != null && (examTemplete13 = extContent10.getExamTemplete()) != null && (examTemplete14 = examTemplete13[0]) != null) {
                        numValueOf = Integer.valueOf(examTemplete14.getExamId());
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    sb2.append("&answer_count=");
                    SystemContent extContent11 = baseContent.getExtContent();
                    if (extContent11 != null && (examTemplete12 = extContent11.getExamTemplete()) != null) {
                        examTemplete7 = examTemplete12[0];
                    } else {
                        examTemplete7 = null;
                    }
                    sb2.append(LIZIZ(examTemplete7));
                    sb2.append("&sub_id=");
                    SystemContent extContent12 = baseContent.getExtContent();
                    if (extContent12 != null && (examTemplete10 = extContent12.getExamTemplete()) != null && (examTemplete11 = examTemplete10[0]) != null) {
                        numValueOf2 = Integer.valueOf(examTemplete11.getExamSubId());
                    } else {
                        numValueOf2 = null;
                    }
                    sb2.append(numValueOf2);
                    sb2.append("&type=");
                    SystemContent extContent13 = baseContent.getExtContent();
                    if (extContent13 != null && (examTemplete8 = extContent13.getExamTemplete()) != null && (examTemplete9 = examTemplete8[0]) != null) {
                        numValueOf3 = Integer.valueOf(examTemplete9.getType());
                    }
                    sb2.append(numValueOf3);
                    String strRelease = StringBuilderCache.release(sb2);
                    DmtTextView dmtTextView5 = this.LIZJ;
                    if (dmtTextView5 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView5, new ACListenerS0S1200000_2(baseContent, message, strRelease, 19));
                    }
                }
            }
            View view8 = this.LIZIZ;
            if (view8 != null) {
                view8.setVisibility(0);
            }
            if (sessionInfo.isSingleChat()) {
                Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
                SingleSessionInfo singleSessionInfo = (SingleSessionInfo) sessionInfo;
                if (singleSessionInfo.getSingleLogSet() == null) {
                    singleSessionInfo.setSingleLogSet(new HashSet<>());
                }
                HashSet<Long> singleLogSet = singleSessionInfo.getSingleLogSet();
                if (singleLogSet != null && !singleLogSet.contains(Long.valueOf(message.getMsgId())) && baseContent != null && (extContent = baseContent.getExtContent()) != null && (examTemplete = extContent.getExamTemplete()) != null && examTemplete.length > 0) {
                    String conversationId = message.getConversationId();
                    if (baseContent != null && (extContent2 = baseContent.getExtContent()) != null && (examTemplete2 = extContent2.getExamTemplete()) != null && (examTemplete3 = examTemplete2[0]) != null) {
                        examId = examTemplete3.getExamId();
                    }
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("conversation_id", conversationId);
                    c1849320y7D.LJIL(examId, "hit_words");
                    C1866710yZG.LJFF("im_block_show", c1849320y7D.builder());
                    HashSet<Long> singleLogSet2 = singleSessionInfo.getSingleLogSet();
                    if (singleLogSet2 != null) {
                        singleLogSet2.add(Long.valueOf(message.getMsgId()));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        View view9 = this.LIZIZ;
        if (view9 != null) {
            view9.setVisibility(8);
        }
        View view10 = this.LIZ;
        if (view10 != null) {
            view10.setVisibility(0);
        }
    }
}
