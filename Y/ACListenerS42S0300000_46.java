package Y;

import X.C039R;
import X.C0LKR;
import X.C0XNL;
import X.C1231810i3E;
import X.C1754620veT;
import X.C1AU7;
import X.C1AU8;
import X.C1AXP;
import X.C1BB9;
import X.C1BBI;
import X.C1BBJ;
import X.C1BBL;
import X.C1BBN;
import X.C1BBQ;
import X.C1BBR;
import X.C1BBZ;
import X.C1BCK;
import X.C1BCM;
import X.C21292918Ei;
import X.C2181371AIq;
import X.C2181391AIs;
import X.C2204901BBd;
import X.InterfaceC2201071AyU;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.FeedDislikeParam;
import com.bytedance.ies.ugc.aweme.hangout.feed.panel.ui.ActionPanel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.c2page.common.model.FeedDislikeParam;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.dislike.C2ActionPanel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.IDspHelper;
import com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragment;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.fund.transfer.TransferReceiveActivity;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferReceiveParams;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferReceiveNotifyPanel;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.service.IImConversationService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class ACListenerS42S0300000_46 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
        }
    }

    public static final void onClick$0(ACListenerS42S0300000_46 aCListenerS42S0300000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS42S0300000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0300000_46.class.getName());
            LIZ$0(aCListenerS42S0300000_46, view);
        }
    }

    public static final void onClick$1(ACListenerS42S0300000_46 aCListenerS42S0300000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS42S0300000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0300000_46.class.getName());
            LIZ$1(aCListenerS42S0300000_46, view);
        }
    }

    public static final void onClick$2(ACListenerS42S0300000_46 aCListenerS42S0300000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS42S0300000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0300000_46.class.getName());
            LIZ$2(aCListenerS42S0300000_46, view);
        }
    }

    public static final void onClick$3(ACListenerS42S0300000_46 aCListenerS42S0300000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS42S0300000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0300000_46.class.getName());
            LIZ$3(aCListenerS42S0300000_46, view);
        }
    }

    public static final void onClick$4(ACListenerS42S0300000_46 aCListenerS42S0300000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS42S0300000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0300000_46.class.getName());
            LIZ$4(aCListenerS42S0300000_46, view);
        }
    }

    public static final void onClick$5(ACListenerS42S0300000_46 aCListenerS42S0300000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS42S0300000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0300000_46.class.getName());
            LIZ$5(aCListenerS42S0300000_46, view);
        }
    }

    public static final void onClick$6(ACListenerS42S0300000_46 aCListenerS42S0300000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS42S0300000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0300000_46.class.getName());
            LIZ$6(aCListenerS42S0300000_46, view);
        }
    }

    public static void LIZ$0(ACListenerS42S0300000_46 aCListenerS42S0300000_46, View view) {
        String simpleName;
        Aweme aweme;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS42S0300000_46.l0)) {
            C2181371AIq c2181371AIq = (C2181371AIq) aCListenerS42S0300000_46.l1;
            C2181391AIs c2181391AIs = c2181371AIq.b;
            if (c2181391AIs != null && (aweme = c2181371AIq.c.s) != null) {
                FeedDislikeParam feedDislikeParam = new FeedDislikeParam(c2181371AIq.c.b, aweme, c2181391AIs.LIZ);
                String enterMethod = c2181371AIq.c.x.LIZ;
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                feedDislikeParam.LJ = enterMethod;
                c2181371AIq.c.getActionVM().al1(c2181371AIq.c.getContext(), feedDislikeParam);
            }
            ((ActionPanel) aCListenerS42S0300000_46.l2).LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS42S0300000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.f.pa.ui.ActionPanel$ActionItemVH$special$$inlined$setDebounceClickListener$1", "com_bytedance_ies_ugc_aweme_hangout_feed_panel_ui_ActionPanel$ActionItemVH$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS42S0300000_46 aCListenerS42S0300000_46, View view) {
        String simpleName;
        MutableLiveData mutableLiveData;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS42S0300000_46.l0)) {
            C21292918Ei c21292918Ei = ((FeedMusicPlaylistDetailFragment) aCListenerS42S0300000_46.l1).uploadVideoVM;
            if (c21292918Ei != null && (mutableLiveData = c21292918Ei.d) != null && !(!Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE))) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((DuxTextView) aCListenerS42S0300000_46.l2).getContext(), "//music_streaming/playlist");
                smartRouteBuildRoute.withParam("enter_from", "playlist_author_anchor");
                smartRouteBuildRoute.withParam("anchor_title", "歌单");
                smartRouteBuildRoute.withParam("publish_shoot_guide", ((FeedMusicPlaylistDetailFragment) aCListenerS42S0300000_46.l1).getPublishShootGuide());
                smartRouteBuildRoute.open();
            } else {
                ((FeedMusicPlaylistDetailFragment) aCListenerS42S0300000_46.l1).onCreatePlaylistEntranceClick();
                IDspHelper iDspHelperLJIIJ = DspHelper.LJIIJ();
                Context context = ((DuxTextView) aCListenerS42S0300000_46.l2).getContext();
                FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment = (FeedMusicPlaylistDetailFragment) aCListenerS42S0300000_46.l1;
                iDspHelperLJIIJ.LJII(context, feedMusicPlaylistDetailFragment.mGroupId, feedMusicPlaylistDetailFragment.mPlaylistId, feedMusicPlaylistDetailFragment.getPublishShootGuide(), ((FeedMusicPlaylistDetailFragment) aCListenerS42S0300000_46.l1).getFeedPlaylistAnchorReportData());
            }
            FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment2 = (FeedMusicPlaylistDetailFragment) aCListenerS42S0300000_46.l1;
            MusicLoggerUtil.LJJJJIZL(feedMusicPlaylistDetailFragment2.mEnterFrom, feedMusicPlaylistDetailFragment2.mEnterMethod, feedMusicPlaylistDetailFragment2.mGroupId, feedMusicPlaylistDetailFragment2.mPlaylistId, DirectToLunaType.PLAYLIST_VIDEO, feedMusicPlaylistDetailFragment2.isFromShootGuide, 1, "", null, "create_playlist", feedMusicPlaylistDetailFragment2.mShowSource, 256);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS42S0300000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.FeedMusicPlaylistDetailFragment$showUploadVideoButton$lambda$22$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_dsp_anchor_FeedMusicPlaylistDetailFragment$showUploadVideoButton$lambda$22$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS42S0300000_46 aCListenerS42S0300000_46, View view) {
        String simpleName;
        com.ss.android.ugc.aweme.ml.video.channel.dislike.ui.ActionPanel actionPanel;
        Aweme aweme;
        Integer num;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS42S0300000_46.l0)) {
            C1AU7 c1au7 = (C1AU7) aCListenerS42S0300000_46.l1;
            C1AU8 c1au8 = c1au7.b;
            if (c1au8 != null && (aweme = (actionPanel = c1au7.c).c) != null && (num = actionPanel.d) != null) {
                num.intValue();
                com.ss.android.ugc.aweme.ml.video.channel.dislike.model.FeedDislikeParam feedDislikeParam = new com.ss.android.ugc.aweme.ml.video.channel.dislike.model.FeedDislikeParam(aweme, c1au8.LIZ);
                String enterMethod = c1au7.c.y.LIZ;
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                feedDislikeParam.LIZLLL = "homepage_mediumvideo";
                c1au7.c.getDislikeVM().Yk1(c1au7.c.getContext(), feedDislikeParam, c1au7.c.getFeedContext().LIZIZ());
            }
            ((com.ss.android.ugc.aweme.ml.video.channel.dislike.ui.ActionPanel) aCListenerS42S0300000_46.l2).LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS42S0300000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.dis1.ui.ActionPanel$ActionItemVH$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_ml_video_channel_dislike_ui_ActionPanel$ActionItemVH$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS42S0300000_46 aCListenerS42S0300000_46, View view) {
        String conversationId;
        int intValue;
        String strValueOf;
        String conversationId2;
        TransferReceiveParams transferReceiveParams;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS42S0300000_46.l0)) {
            C1AXP.LJII(((TransferReceiveNotifyPanel) aCListenerS42S0300000_46.l1).LJJII, "查看转账信息", (TransferReceiveParams) aCListenerS42S0300000_46.l2);
            TransferReceiveNotifyPanel transferReceiveNotifyPanel = (TransferReceiveNotifyPanel) aCListenerS42S0300000_46.l1;
            transferReceiveNotifyPanel.getClass();
            TransferReceiveParams transferReceiveParams2 = transferReceiveNotifyPanel.LJIIL().a;
            if (transferReceiveParams2 != null) {
                conversationId = transferReceiveParams2.getConversationId();
            } else {
                conversationId = null;
            }
            long jLJ = C1754620veT.LJ(conversationId);
            IIMInternalService iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin = IMInternalService.createIIMInternalServicebyMonsterPlugin(false);
            AFLambdaS403S0000000_44 aFLambdaS403S0000000_44 = AFLambdaS403S0000000_44.get$arr$(162);
            IImConversationService conversationService = iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin.getConversationService();
            TransferReceiveActivity transferReceiveActivity = transferReceiveNotifyPanel.LJJIIJ;
            TransferReceiveParams transferReceiveParams3 = transferReceiveNotifyPanel.LJIIL().a;
            if (transferReceiveParams3 != null && transferReceiveParams3.isGroupChat()) {
                intValue = ChatRoomEnterType.TypeGroup.getIntValue();
            } else {
                intValue = ChatRoomEnterType.TypeFriend.getIntValue();
            }
            C0LKR c0lkr = new C0LKR(intValue);
            TransferReceiveParams transferReceiveParams4 = transferReceiveNotifyPanel.LJIIL().a;
            if (transferReceiveParams4 != null && transferReceiveParams4.isGroupChat()) {
                strValueOf = null;
            } else {
                strValueOf = String.valueOf(jLJ);
            }
            c0lkr.LIZIZ = strValueOf;
            TransferReceiveParams transferReceiveParams5 = transferReceiveNotifyPanel.LJIIL().a;
            if (transferReceiveParams5 != null && transferReceiveParams5.isGroupChat() && (transferReceiveParams = transferReceiveNotifyPanel.LJIIL().a) != null) {
                conversationId2 = transferReceiveParams.getConversationId();
            } else {
                conversationId2 = null;
            }
            c0lkr.LIZLLL = conversationId2;
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra.setNeedHalfScreen(true);
            c0lkr.LJIIIIZZ = businessExtra;
            conversationService.LJIILL(transferReceiveActivity, c0lkr.LIZ(), aFLambdaS403S0000000_44);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS42S0300000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.pa.TransferReceiveNotifyPanel$initPanel$$inlined$setDebounceClickListener$4", "com_ss_android_ugc_aweme_fund_transfer_panel_TransferReceiveNotifyPanel$initPanel$$inlined$setDebounceClickListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$6(Y.ACListenerS42S0300000_46 r8, android.view.View r9) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS42S0300000_46.LIZ$6(Y.ACListenerS42S0300000_46, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x025c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS42S0300000_46 r20, android.view.View r21) {
        /*
            Method dump skipped, instructions count: 705
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS42S0300000_46.LIZ$1(Y.ACListenerS42S0300000_46, android.view.View):void");
    }

    public static void LIZ$2(ACListenerS42S0300000_46 aCListenerS42S0300000_46, View view) {
        C2ActionPanel c2ActionPanel;
        Aweme aweme;
        Integer num;
        Boolean boolInvoke;
        C2MobEventName c2MobEventName;
        String str;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS42S0300000_46.l0)) {
            C2204901BBd c2204901BBd = (C2204901BBd) aCListenerS42S0300000_46.l1;
            C1BBZ c1bbz = c2204901BBd.LIZJ;
            if (c1bbz != null && (aweme = (c2ActionPanel = c2204901BBd.LIZLLL).s) != null && (num = c2ActionPanel.f8815t) != null) {
                com.ss.android.ugc.aweme.c2page.common.model.FeedDislikeParam feedDislikeParam = new com.ss.android.ugc.aweme.c2page.common.model.FeedDislikeParam(aweme, c1bbz.LIZIZ(), num.intValue());
                String enterMethod = c2204901BBd.LIZLLL.x.LIZ;
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                feedDislikeParam.LJI = enterMethod;
                String enterFrom = c2204901BBd.LIZLLL.getFeedContext().getEventType();
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                feedDislikeParam.LJII = enterFrom;
                feedDislikeParam.LJ = aweme.isLive();
                if (c2204901BBd.LIZLLL.getFeedContext().getFragment().getContext() != null && Intrinsics.areEqual(c2204901BBd.LIZLLL.b, Boolean.TRUE)) {
                    C1BBI ctx = c2204901BBd.LIZLLL.getFeedContext().LJIIJ();
                    Intrinsics.checkNotNullParameter(ctx, "ctx");
                    InterfaceC2201071AyU interfaceC2201071AyU = feedDislikeParam.LIZIZ;
                    if (interfaceC2201071AyU != FeedDislikeParam.DislikeType.DISLIKE_ITEM && interfaceC2201071AyU != FeedDislikeParam.DislikeType.DISLIKE_AUTHOR) {
                        if (interfaceC2201071AyU == FeedDislikeParam.FeedbackType.AD || interfaceC2201071AyU == FeedDislikeParam.FeedbackType.SEX || interfaceC2201071AyU == FeedDislikeParam.FeedbackType.SIMILAR || interfaceC2201071AyU == FeedDislikeParam.FeedbackType.UNCOMFORTABLE) {
                            c2MobEventName = C2MobEventName.LIVE_SDK_COMPLAIN;
                            str = "livesdk_complain";
                        }
                    } else {
                        c2MobEventName = C2MobEventName.LIVE_SDK_DISLIKE;
                        str = "livesdk_dislike";
                    }
                    Aweme aweme2 = ctx.LIZ;
                    EventMapBuilder eventMapBuilderLJFF = C1BCK.LJFF(aweme2, interfaceC2201071AyU, C1BB9.LIZ(ctx, C1BCM.LJIILLIIL(aweme2)), ctx, 16);
                    C1BBR.LIZJ(eventMapBuilderLJFF, ctx);
                    eventMapBuilderLJFF.appendParam(ctx.LJI.LIZ().LIZ(c2MobEventName, null));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderLJFF.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobDislikeLive", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Lcom/ss/android/ugc/aweme/c2page/common/model/FeedDislikeParam;)V", ProfileManager.VERSION);
                }
                Function2<Aweme, InterfaceC2201071AyU, Boolean> function2 = c2204901BBd.LIZLLL.getFeedContext().LJIIIZ().LJI;
                if (function2 != null) {
                    boolInvoke = function2.invoke(aweme, c1bbz.LIZIZ());
                } else {
                    boolInvoke = null;
                }
                if (!Intrinsics.areEqual(boolInvoke, Boolean.TRUE)) {
                    if (c2204901BBd.LIZLLL.getFeedContext().getFragment().getContext() != null) {
                        C1BBI ctx2 = c2204901BBd.LIZLLL.getFeedContext().LJIIJ();
                        Intrinsics.checkNotNullParameter(ctx2, "ctx");
                        if (!ctx2.LJI.LIZ().LIZ.LIZLLL("dislike", ctx2)) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                            C1BBR.LIZ(eventMapBuilderNewBuilder, ctx2);
                            eventMapBuilderNewBuilder.appendParam("dislike_type", feedDislikeParam.LIZIZ.getLabel());
                            eventMapBuilderNewBuilder.appendParam("enter_method", feedDislikeParam.LJI);
                            eventMapBuilderNewBuilder.appendParam("is_outer", 1);
                            eventMapBuilderNewBuilder.appendParam("client_rank", feedDislikeParam.LIZJ);
                            C1BBR.LIZLLL(eventMapBuilderNewBuilder, ctx2.LJI);
                            C1BBR.LIZJ(eventMapBuilderNewBuilder, ctx2);
                            eventMapBuilderNewBuilder.appendParam(ctx2.LJI.LIZ().LIZ(C2MobEventName.DISLIKE, feedDislikeParam));
                            C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                            String eventType = ctx2.LJI.getEventType();
                            c2VariableStore.getClass();
                            eventMapBuilderNewBuilder.appendParam("dual_scene_enter_method", C2VariableStore.LJIIJJI(eventType));
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobDislike", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Lcom/ss/android/ugc/aweme/c2page/common/model/FeedDislikeParam;)V", ProfileManager.VERSION);
                        }
                    }
                    c2204901BBd.LIZLLL.getFeedContext().LIZJ().M70(new C1BBL(feedDislikeParam), IDispatcher.EventType.NONE);
                    C1BBN c1bbn = (C1BBN) new C1231810i3E(C1BBJ.LIZ).LIZ(C1BBN.class, c2204901BBd.LIZLLL.getFeedContext().getEventType());
                    if (c1bbn == null) {
                        c1bbn = C1BBQ.LIZ;
                    }
                    c1bbn.enable();
                    EventBusWrapper.post(new C039R(aweme));
                }
            }
            ((C2ActionPanel) aCListenerS42S0300000_46.l2).LIZLLL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS42S0300000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.dis1.C2ActionPanel$ActionItemVH$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_c2page_impl_newarchitecture_dislike_C2ActionPanel$ActionItemVH$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS42S0300000_46(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
