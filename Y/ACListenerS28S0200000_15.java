package Y;

import X.C0C3I;
import X.C0PR0;
import X.C0PR1;
import X.C0PSC;
import X.C0PSE;
import X.C0PWP;
import X.C0QIO;
import X.C0XNL;
import X.C1944807cp;
import X.C270760AcZ;
import X.C295550BbS;
import X.C649480PSt;
import X.C651400Pa3;
import X.C651420Pa5;
import X.C658560Plb;
import X.C826790WOs;
import X.C826800WOt;
import X.C828200WUd;
import X.InterfaceC658570Plc;
import android.content.Context;
import android.view.View;
import com.bytedance.android.gamecp.business.comment.edit.CommentEditViewModel;
import com.bytedance.android.gamecp.business.comment.edit.CommentEditorImageAdapter;
import com.bytedance.android.gamecp.business.comment.edit.upload.CommentImgUploadCenter;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.adjust.view.ToneProcessView;
import com.bytedance.android.live.ktv.common.model.bean.ChallengeChangeType;
import com.bytedance.android.live.ktv.common.model.bean.SwitchStatus;
import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningVolumeType;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.FloatingBottomView;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.midi.KtvOpusMicLabelAnim;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvInteractElementWidget;
import com.bytedance.android.livesdk.ktvimpl.mv.opus.MVPreViewDialog;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMicLabelAnimData;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class ACListenerS28S0200000_15 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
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
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS28S0200000_15 aCListenerS28S0200000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS28S0200000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS28S0200000_15.class.getName());
            LIZ$0(aCListenerS28S0200000_15, view);
        }
    }

    public static final void onClick$1(ACListenerS28S0200000_15 aCListenerS28S0200000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS28S0200000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS28S0200000_15.class.getName());
            LIZ$1(aCListenerS28S0200000_15, view);
        }
    }

    public static final void onClick$2(ACListenerS28S0200000_15 aCListenerS28S0200000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS28S0200000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS28S0200000_15.class.getName());
            LIZ$2(aCListenerS28S0200000_15, view);
        }
    }

    public static final void onClick$3(ACListenerS28S0200000_15 aCListenerS28S0200000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS28S0200000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS28S0200000_15.class.getName());
            LIZ$3(aCListenerS28S0200000_15, view);
        }
    }

    public static final void onClick$4(ACListenerS28S0200000_15 aCListenerS28S0200000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS28S0200000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS28S0200000_15.class.getName());
            LIZ$4(aCListenerS28S0200000_15, view);
        }
    }

    public static final void onClick$5(ACListenerS28S0200000_15 aCListenerS28S0200000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS28S0200000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS28S0200000_15.class.getName());
            LIZ$5(aCListenerS28S0200000_15, view);
        }
    }

    public static final void onClick$6(ACListenerS28S0200000_15 aCListenerS28S0200000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS28S0200000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS28S0200000_15.class.getName());
            LIZ$6(aCListenerS28S0200000_15, view);
        }
    }

    public static final void onClick$7(ACListenerS28S0200000_15 aCListenerS28S0200000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS28S0200000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS28S0200000_15.class.getName());
            LIZ$7(aCListenerS28S0200000_15, view);
        }
    }

    public static void LIZ$0(ACListenerS28S0200000_15 aCListenerS28S0200000_15, View view) {
        String simpleName;
        ((CommentEditorImageAdapter) aCListenerS28S0200000_15.l0).h.remove((C828200WUd) aCListenerS28S0200000_15.l1);
        CommentEditViewModel commentEditViewModel = ((CommentEditorImageAdapter) aCListenerS28S0200000_15.l0).b;
        if (commentEditViewModel != null) {
            C828200WUd removeMediaModel = (C828200WUd) aCListenerS28S0200000_15.l1;
            Intrinsics.checkNotNullParameter(removeMediaModel, "removeMediaModel");
            ArrayList<C828200WUd> value = commentEditViewModel.d.getValue();
            if (value != null) {
                int i = removeMediaModel.d;
                Iterator<C828200WUd> it = value.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C828200WUd next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    C828200WUd c828200WUd = next;
                    int i2 = c828200WUd.d;
                    if (i2 > i) {
                        c828200WUd.d = i2 - 1;
                    }
                }
                value.remove(removeMediaModel);
                String str = removeMediaModel.f;
                if (str != null) {
                    CommentImgUploadCenter commentImgUploadCenter = (CommentImgUploadCenter) commentEditViewModel.c.getValue();
                    synchronized (commentImgUploadCenter) {
                        commentImgUploadCenter.LIZ.remove(str);
                    }
                }
            }
        }
        ((CommentEditorImageAdapter) aCListenerS28S0200000_15.l0).LLLLIL();
        ((CommentEditorImageAdapter) aCListenerS28S0200000_15.l0).notifyDataSetChanged();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS28S0200000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.edi.CommentEditorImageAdapter$onBindViewHolder$3", "com_bytedance_android_gamecp_business_comment_edit_CommentEditorImageAdapter$onBindViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS28S0200000_15 aCListenerS28S0200000_15, View view) {
        String simpleName;
        ToneProcessView toneProcess;
        int i;
        if (((InterfaceC658570Plc) aCListenerS28S0200000_15.l0).LJIIIIZZ(TuningVolumeType.TONE_VOLUME) && (toneProcess = ((C658560Plb) aCListenerS28S0200000_15.l1).getToneProcess()) != null && (i = toneProcess.j) > 1) {
            toneProcess.j = i - 1;
            toneProcess.invalidate();
            ((InterfaceC658570Plc) aCListenerS28S0200000_15.l0).LIZJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS28S0200000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.tun.tuningvolume.v.TuningToneItemView$1", "com_bytedance_android_live_ktv_common_tuningpanel_tuningvolume_view_TuningToneItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS28S0200000_15 aCListenerS28S0200000_15, View view) {
        String simpleName;
        ToneProcessView toneProcess;
        int i;
        if (((InterfaceC658570Plc) aCListenerS28S0200000_15.l0).LJIIIIZZ(TuningVolumeType.TONE_VOLUME) && (toneProcess = ((C658560Plb) aCListenerS28S0200000_15.l1).getToneProcess()) != null && (i = toneProcess.j) < toneProcess.f) {
            toneProcess.j = i + 1;
            toneProcess.invalidate();
            ((InterfaceC658570Plc) aCListenerS28S0200000_15.l0).LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS28S0200000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.tun.tuningvolume.v.TuningToneItemView$2", "com_bytedance_android_live_ktv_common_tuningpanel_tuningvolume_view_TuningToneItemView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS28S0200000_15 aCListenerS28S0200000_15, View view) {
        C0PSC c0pscLIZIZ;
        String str;
        String simpleName;
        aCListenerS28S0200000_15.getClass();
        if (C0PR0.d != null) {
            c0pscLIZIZ = C0PR1.LIZIZ();
        } else {
            c0pscLIZIZ = null;
        }
        if (c0pscLIZIZ != null && c0pscLIZIZ.ZV0()) {
            C651420Pa5 c651420Pa5Yc0 = c0pscLIZIZ.Yc0();
            if (c651420Pa5Yc0 != null) {
                KtvContext.L1.getClass();
                C0PWP.LJI().Bl1().LIZ(new C651400Pa3(c651420Pa5Yc0.LIZJ, c651420Pa5Yc0.LIZLLL, ChallengeChangeType.SWITCH_TURN_OFF, SwitchStatus.CLOSE.getValue(), "challenge_icon", null, 0, 352));
            }
        } else {
            ActivityUtil.LIZ.getClass();
            Context contextLIZLLL = ActivityUtil.LIZLLL();
            if (contextLIZLLL == null) {
                contextLIZLLL = (Context) aCListenerS28S0200000_15.l0;
            }
            C0PSE.LJ(contextLIZLLL, "challenge_icon");
        }
        C649480PSt c649480PSt = (C649480PSt) aCListenerS28S0200000_15.l1;
        if (c0pscLIZIZ != null && c0pscLIZIZ.ZV0()) {
            str = "演唱挑战开";
        } else {
            str = "演唱挑战关";
        }
        LiveAccessibilityHelper.LIZ(c649480PSt, str);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS28S0200000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.w.KtvControlArea$challengeItem$1", "com_bytedance_android_livesdk_ktvimpl_ktvroom_widget_KtvControlArea$challengeItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS28S0200000_15 aCListenerS28S0200000_15, View view) {
        String idString;
        String toUserIdString;
        String str;
        String str2;
        aCListenerS28S0200000_15.getClass();
        Context context = ((KtvOpusMicLabelAnim) aCListenerS28S0200000_15.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strEl1 = KtvRoomViewModel.el1(((KtvInteractElementWidget) aCListenerS28S0200000_15.l1).Jg());
        InteractiveSongUserInfo interactiveSongUserInfoBl1 = ((KtvInteractElementWidget) aCListenerS28S0200000_15.l1).Jg().bl1();
        String simpleName = null;
        if (interactiveSongUserInfoBl1 != null) {
            idString = interactiveSongUserInfoBl1.getIdString();
        } else {
            idString = null;
        }
        C1944807cp.LIZ(context, strEl1, idString, "ktv_stage", ProfileManager.VERSION);
        KtvInteractElementWidget ktvInteractElementWidget = (KtvInteractElementWidget) aCListenerS28S0200000_15.l1;
        KtvOpusMicLabelAnim ktvOpusMicLabelAnim = ktvInteractElementWidget.z;
        if (ktvOpusMicLabelAnim != null) {
            KtvMicLabelAnimData value = ktvInteractElementWidget.Jg().g.getValue();
            if (value != null) {
                toUserIdString = value.getToUserIdString();
            } else {
                toUserIdString = null;
            }
            String strLJFF = "";
            if (toUserIdString == null) {
                str = "";
            } else {
                str = toUserIdString;
            }
            if (Intrinsics.areEqual(ktvOpusMicLabelAnim.e.getIdString(), toUserIdString)) {
                str2 = "oneself";
            } else {
                str2 = "others";
            }
            IRoom iRoom = ktvOpusMicLabelAnim.d;
            if (iRoom != null) {
                strLJFF = C270760AcZ.LJFF(iRoom);
            }
            KtvLoggerHelper.LJJIJIL("ktv_stage", str, str2, strLJFF);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS28S0200000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.w.KtvInteractElementWidget$dealHighScoreSongLabel$1$1", "com_bytedance_android_livesdk_ktvimpl_ktvroom_widget_KtvInteractElementWidget$dealHighScoreSongLabel$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS28S0200000_15 aCListenerS28S0200000_15, View view) {
        String simpleName;
        if (((MVPreViewDialog) aCListenerS28S0200000_15.l0).getPlayerClient().isPlaying()) {
            ((View) aCListenerS28S0200000_15.l1).setVisibility(0);
            ((MVPreViewDialog) aCListenerS28S0200000_15.l0).getPlayerClient().pause();
            Function1<Boolean, Unit> playClickListener = ((MVPreViewDialog) aCListenerS28S0200000_15.l0).getPlayClickListener();
            if (playClickListener != null) {
                playClickListener.invoke(Boolean.TRUE);
            }
        } else {
            Function1<Boolean, Unit> playClickListener2 = ((MVPreViewDialog) aCListenerS28S0200000_15.l0).getPlayClickListener();
            if (playClickListener2 != null) {
                playClickListener2.invoke(Boolean.FALSE);
            }
            ((MVPreViewDialog) aCListenerS28S0200000_15.l0).getPlayerClient().start();
            ((View) aCListenerS28S0200000_15.l1).setVisibility(8);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS28S0200000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.mv.opu.MVPreViewDialog$onViewCreated$2", "com_bytedance_android_livesdk_ktvimpl_mv_opus_MVPreViewDialog$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS28S0200000_15 aCListenerS28S0200000_15, View view) {
        String simpleName;
        aCListenerS28S0200000_15.getClass();
        LLog.LIZIZ("btnDelete", "click btnDelete", new Object[0]);
        if (((C826790WOs) aCListenerS28S0200000_15.l0).c != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Delete item ");
            sb.append(((C826800WOt) aCListenerS28S0200000_15.l1).getLayoutPosition());
            LLog.LIZIZ("btnDelete", StringBuilderCache.release(sb), new Object[0]);
            C0QIO c0qio = ((C826790WOs) aCListenerS28S0200000_15.l0).c;
            if (c0qio == null) {
                Intrinsics.throwNpe();
            }
            c0qio.LIZ(((C826800WOt) aCListenerS28S0200000_15.l1).getLayoutPosition());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS28S0200000_15.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.os.com.v.ui.case_.CaseAdapter$onBindViewHolder$1", "com_bytedance_oscar_common_view_ui_case__CaseAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS28S0200000_15 aCListenerS28S0200000_15, View view) {
        InteractiveSongUserInfo interactiveSongUserInfo;
        String idString;
        String idString2;
        String simpleName;
        InteractiveSongUserInfo interactiveSongUserInfo2;
        if (((FloatingBottomView) aCListenerS28S0200000_15.l0).getOnlineLinkMicCount() >= 9) {
            ToastUtil.centerToast(R.string.__res_0x7f119eca);
        } else {
            OrderInfo orderInfoLJJ = ((MusicPanel) aCListenerS28S0200000_15.l1).getMusic().LJJ();
            if (orderInfoLJJ != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null && (idString = interactiveSongUserInfo.getIdString()) != null) {
                FloatingBottomView floatingBottomView = (FloatingBottomView) aCListenerS28S0200000_15.l0;
                if (KtvUtilsKt.LJII()) {
                    Lazy lazy = KtvSettingHelper.LIZ;
                    floatingBottomView.getClass();
                    C295550BbS.LIZ(idString, FloatingBottomView.LIZJ());
                } else {
                    C0C3I audioTalkService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService();
                    floatingBottomView.getClass();
                    audioTalkService.LIZJ(idString, FloatingBottomView.LIZJ());
                }
            }
        }
        ((FloatingBottomView) aCListenerS28S0200000_15.l0).getClass();
        String strLJ = FloatingBottomView.LJ(FloatingBottomView.LIZJ());
        String strLJIJJ = ((MusicPanel) aCListenerS28S0200000_15.l1).getMusic().LJIJJ();
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        long jLJIILIIL = ((MusicPanel) aCListenerS28S0200000_15.l1).getMusic().LJIILIIL();
        OrderInfo orderInfoLJJ2 = ((MusicPanel) aCListenerS28S0200000_15.l1).getMusic().LJJ();
        if (orderInfoLJJ2 == null || (interactiveSongUserInfo2 = orderInfoLJJ2.topUser) == null || (idString2 = interactiveSongUserInfo2.getIdString()) == null) {
            idString2 = "";
        }
        String fromRequestType = ((MusicPanel) aCListenerS28S0200000_15.l1).getFromRequestType();
        String artistIdsString = ((MusicPanel) aCListenerS28S0200000_15.l1).getArtistIdsString();
        String strLJIIJ = ((MusicPanel) aCListenerS28S0200000_15.l1).getMusic().LJIIJ();
        if (strLJIIJ == null) {
            strLJIIJ = "";
        }
        KtvLoggerHelper.LJJJJLL("up_link", strLJIJJ, jLJIILIIL, idString2, strLJ, fromRequestType, artistIdsString, strLJIIJ, Intrinsics.areEqual(((MusicPanel) aCListenerS28S0200000_15.l1).isFromPlayAll(), Boolean.TRUE), null, (MusicPanel) aCListenerS28S0200000_15.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS28S0200000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.ka.ktvmode.v.secondleveltab.FloatingBottomView$showPullAudienceLinkMicButton$1", "com_bytedance_android_livesdk_ktvimpl_base_karaokestation_ktvmode_view_secondleveltab_FloatingBottomView$showPullAudienceLinkMicButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS28S0200000_15(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
