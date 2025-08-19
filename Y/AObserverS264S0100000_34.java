package Y;

import X.C0MPA;
import X.C1720390ulG;
import X.C1723450uqC;
import X.C1725410utM;
import X.C1736770vBg;
import X.C1747500vSz;
import X.C1748100vTx;
import X.C1750190vXK;
import X.C1755000vf5;
import X.C1855830yHi;
import X.C20437114rG;
import X.C573420MUf;
import X.C817760Vvn;
import X.C970260bFN;
import X.InterfaceC557060LmH;
import androidx.lifecycle.Observer;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.ai.GroupAIServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.importantmsg.ImportantMsgTipsLogicNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadMsgAnchorLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.unread.UnreadTipsLogicNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.exp.IMTickleExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.settings.IMTickleColdStartGuide;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.settings.IMTickleSafeSwitch;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.urgemerged.UrgeMergedCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.urge.UrgeLeaveContent;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.UrgeInfoViewModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupMemberTagFragment;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatPrivateInviteCellLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatPrivateInviteCellUI;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatPrivateReceiveCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextNoticePiece;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.IMNoticeLocalInsertUtil;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.pet.space.GroupPetSpaceWindowLogic;
import com.ss.android.ugc.aweme.im.streak.pet.util.track.GroupPetSpaceMobUtils;
import com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfWidgetMobUtils;
import com.ss.android.ugc.aweme.im.streak.pet.widget.FloatingViewState;
import com.ss.android.ugc.aweme.im.streak.pet.widget.SinglePetElfLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class AObserverS264S0100000_34 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
        }
    }

    public AObserverS264S0100000_34(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$12(AObserverS264S0100000_34 aObserverS264S0100000_34, Object obj) {
        ((IncentiveChatPrivateReceiveCellUI) aObserverS264S0100000_34.l0).updateByRelationData((C1855830yHi) obj);
    }

    public static final void onChanged$15(AObserverS264S0100000_34 aObserverS264S0100000_34, Object obj) {
        ((RipsUI) aObserverS264S0100000_34.l0).internalState.setValue(obj);
    }

    public static final void onChanged$0(AObserverS264S0100000_34 aObserverS264S0100000_34, Object obj) {
        GroupAIServiceLogic groupAIServiceLogic = (GroupAIServiceLogic) aObserverS264S0100000_34.l0;
        groupAIServiceLogic.LJIIZILJ(groupAIServiceLogic.LJIILLIIL().getMessageList(), "refreshLiveData");
    }

    public static final void onChanged$10(AObserverS264S0100000_34 aObserverS264S0100000_34, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((GroupMemberTagFragment) aObserverS264S0100000_34.l0).getStatusView().showLoading();
        } else {
            ((GroupMemberTagFragment) aObserverS264S0100000_34.l0).getStatusView().reset();
        }
    }

    public static final void onChanged$3(AObserverS264S0100000_34 aObserverS264S0100000_34, Object obj) {
        IMLog2.LJIIJ(IMModuleTag.MESSAGE_ANCHOR, "refreshLiveData", null);
        UnreadTipsLogicNew unreadTipsLogicNew = (UnreadTipsLogicNew) aObserverS264S0100000_34.l0;
        if (unreadTipsLogicNew.isLoadingMore) {
            unreadTipsLogicNew.smoothToUnreadMessageTipsOpt("refreshCallback");
        } else {
            unreadTipsLogicNew.checkShowUnreadMessageTips();
        }
    }

    public static final void onChanged$4(AObserverS264S0100000_34 aObserverS264S0100000_34, Object obj) {
        ((NewMsgTipLogic) aObserverS264S0100000_34.l0).calNotInScreenUISizeAndAction(false);
        IMLog2.LJIIJ(IMModuleTag.NewMsgTip, "refresh ok ", null);
    }

    public static final void onChanged$1(AObserverS264S0100000_34 aObserverS264S0100000_34, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshCallback: ");
        sb.append(((ImportantMsgTipsLogicNew) aObserverS264S0100000_34.l0).pullDataCount + 1);
        sb.append(", isLoadMore: ");
        sb.append(((ImportantMsgTipsLogicNew) aObserverS264S0100000_34.l0).isLoadingMore);
        IMLog.i(StringBuilderCache.release(sb));
        ImportantMsgTipsLogicNew importantMsgTipsLogicNew = (ImportantMsgTipsLogicNew) aObserverS264S0100000_34.l0;
        if (importantMsgTipsLogicNew.isLoadingMore) {
            importantMsgTipsLogicNew.smoothToFirstUnreadSkipMuteMessageTips("refreshCallback");
        } else {
            importantMsgTipsLogicNew.checkShowUnreadSkipMuteMessageTips(false);
        }
    }

    public static final void onChanged$11(AObserverS264S0100000_34 aObserverS264S0100000_34, Object obj) {
        CellInteract cellInteractLIZ;
        AbsCellLogic absCellLogic;
        if (((IncentiveChatPrivateInviteCellUI) aObserverS264S0100000_34.l0).refreshAndCheckValidChange((C1855830yHi) obj)) {
            IncentiveChatPrivateInviteCellUI incentiveChatPrivateInviteCellUI = (IncentiveChatPrivateInviteCellUI) aObserverS264S0100000_34.l0;
            if (incentiveChatPrivateInviteCellUI.itemData != null && (cellInteractLIZ = incentiveChatPrivateInviteCellUI.getMHolderContext().LIZ()) != null && (absCellLogic = (AbsCellLogic) cellInteractLIZ.LJIJI(IncentiveChatPrivateInviteCellLogic.class)) != null) {
                absCellLogic.asyncUpdateState();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$2(AObserverS264S0100000_34 aObserverS264S0100000_34, Object obj) {
        IMLog2.LJIIJ(IMModuleTag.MESSAGE_ANCHOR, "refreshLiveData", null);
        C1720390ulG c1720390ulG = (C1720390ulG) ((ThreadMsgAnchorLogic) aObserverS264S0100000_34.l0).getState();
        if (c1720390ulG != null && c1720390ulG.a) {
            ThreadMsgAnchorLogic threadMsgAnchorLogic = (ThreadMsgAnchorLogic) aObserverS264S0100000_34.l0;
            threadMsgAnchorLogic.isLoadingMsg = false;
            threadMsgAnchorLogic.highLightMsgAndUpdateData(true);
            return;
        }
        ((ThreadMsgAnchorLogic) aObserverS264S0100000_34.l0).fetchUnreadThreadInfo();
    }

    public static final void onChanged$7(AObserverS264S0100000_34 aObserverS264S0100000_34, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C573420MUf c573420MUf = ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).itemData;
        if (c573420MUf != null && c573420MUf.LIZIZ()) {
            ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).hideActionTv();
        } else if (zBooleanValue) {
            ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).hideActionTv();
        } else {
            ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).setActionTvStatus();
        }
    }

    public static final void onChanged$9(AObserverS264S0100000_34 aObserverS264S0100000_34, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C573420MUf c573420MUf = ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).itemData;
        if (c573420MUf != null && c573420MUf.LIZIZ()) {
            ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).hideActionTv();
            return;
        }
        UrgeLeaveContent urgeLeaveContent = ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).content;
        String urgeCycleId = null;
        if ((urgeLeaveContent instanceof UrgeLeaveContent) && urgeLeaveContent != null) {
            urgeCycleId = urgeLeaveContent.getUrgeCycleId();
        }
        if (Intrinsics.areEqual(urgeCycleId, it)) {
            return;
        }
        ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).hideActionTv();
    }

    public static final void onChanged$8(AObserverS264S0100000_34 aObserverS264S0100000_34, Object obj) {
        ((Number) obj).intValue();
        C573420MUf c573420MUf = ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).itemData;
        if (c573420MUf != null && c573420MUf.LIZIZ()) {
            ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).hideActionTv();
            return;
        }
        UrgeInfoViewModel viewModel = ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).getViewModel();
        if (viewModel != null) {
            UrgeLeaveContent urgeLeaveContent = ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).content;
            String urgeCycleId = null;
            if ((urgeLeaveContent instanceof UrgeLeaveContent) && urgeLeaveContent != null) {
                urgeCycleId = urgeLeaveContent.getUrgeCycleId();
            }
            if (viewModel.cl1(urgeCycleId)) {
                ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).setActionTvStatus();
                return;
            }
        }
        ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).hideActionTv();
    }

    public static final void onChanged$13(AObserverS264S0100000_34 aObserverS264S0100000_34, Object obj) {
        Conversation conversation;
        Long lValueOf;
        FloatingViewState it = (FloatingViewState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FloatingViewState.State state = it.LIZ;
        if (state == FloatingViewState.State.CHECK_INIT) {
            GroupPetSpaceWindowLogic groupPetSpaceWindowLogic = (GroupPetSpaceWindowLogic) aObserverS264S0100000_34.l0;
            C970260bFN c970260bFN = it.LIZIZ;
            groupPetSpaceWindowLogic.getClass();
            if (c970260bFN != null) {
                conversation = c970260bFN.LIZ;
            } else {
                conversation = null;
            }
            IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET_SPACE;
            if (conversation != null) {
                lValueOf = Long.valueOf(conversation.getConversationShortId());
            } else {
                lValueOf = null;
            }
            IMLog2.LJIIJ(iMModuleTag, C1748100vTx.LIZ("火花挂件-展示展示挂件", "pet_widegt", String.valueOf(lValueOf), null, "SinglePetElfLogic.kt", "ShowStart", "尝试展示挂件视图", 18), null);
            if (conversation == null) {
                groupPetSpaceWindowLogic.e.LJFF(FloatingViewState.State.INITIALIZED_FAILED, null, "会话为空");
                return;
            }
            if (!C1755000vf5.LIZ(conversation)) {
                groupPetSpaceWindowLogic.e.LJFF(FloatingViewState.State.INITIALIZED_FAILED, null, "火花开关关闭");
                return;
            }
            if (!C1747500vSz.LJ(conversation)) {
                groupPetSpaceWindowLogic.e.LJFF(FloatingViewState.State.INITIALIZED_FAILED, null, "群聊类型错误or没命中实验");
                return;
            }
            if (!C1747500vSz.LIZLLL(conversation)) {
                groupPetSpaceWindowLogic.e.LJFF(FloatingViewState.State.INITIALIZED_FAILED, null, "没有达成");
                return;
            }
            if (C1747500vSz.LIZIZ(conversation) == 0) {
                groupPetSpaceWindowLogic.e.LJFF(FloatingViewState.State.INITIALIZED_FAILED, null, "隐藏状态");
                if (groupPetSpaceWindowLogic.g) {
                    return;
                }
                GroupPetSpaceMobUtils.LIZ(c970260bFN, true);
                groupPetSpaceWindowLogic.g = true;
                return;
            }
            groupPetSpaceWindowLogic.e.LJFF(FloatingViewState.State.INITIALIZING, null, null);
            return;
        }
        if (state == FloatingViewState.State.CHECK_SHOW) {
            GroupPetSpaceWindowLogic groupPetSpaceWindowLogic2 = (GroupPetSpaceWindowLogic) aObserverS264S0100000_34.l0;
            groupPetSpaceWindowLogic2.getClass();
            StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
            String conversationId = groupPetSpaceWindowLogic2.b.getConversationId();
            ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(groupPetSpaceWindowLogic2, 872);
            streakDataFinder.getClass();
            StreakDataFinder.LIZJ(conversationId, aLambdaS918S0100000_34, false);
            return;
        }
        if (state != FloatingViewState.State.SHOW || ((GroupPetSpaceWindowLogic) aObserverS264S0100000_34.l0).g) {
            return;
        }
        GroupPetSpaceMobUtils.LIZ(it.LIZIZ, false);
        ((GroupPetSpaceWindowLogic) aObserverS264S0100000_34.l0).g = true;
    }

    public static final void onChanged$14(AObserverS264S0100000_34 aObserverS264S0100000_34, Object obj) {
        Long lValueOf;
        FloatingViewState it = (FloatingViewState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FloatingViewState.State state = it.LIZ;
        if (state == FloatingViewState.State.CHECK_INIT) {
            SinglePetElfLogic singlePetElfLogic = (SinglePetElfLogic) aObserverS264S0100000_34.l0;
            C970260bFN c970260bFN = it.LIZIZ;
            singlePetElfLogic.getClass();
            IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET;
            Conversation conversation = singlePetElfLogic.i;
            if (conversation != null) {
                lValueOf = Long.valueOf(conversation.getConversationShortId());
            } else {
                lValueOf = null;
            }
            IMLog2.LJIIJ(iMModuleTag, C1748100vTx.LIZ("火花挂件-展示展示挂件", "pet_widegt", String.valueOf(lValueOf), null, "SinglePetElfLogic.kt", "ShowStart", "尝试展示挂件视图", 18), null);
            if (c970260bFN != null) {
                singlePetElfLogic.LJ(c970260bFN);
                return;
            }
            StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
            String conversationId = singlePetElfLogic.c.getConversationId();
            ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(singlePetElfLogic, 886);
            streakDataFinder.getClass();
            StreakDataFinder.LIZJ(conversationId, aLambdaS918S0100000_34, false);
            return;
        }
        if (state == FloatingViewState.State.CHECK_SHOW) {
            SinglePetElfLogic singlePetElfLogic2 = (SinglePetElfLogic) aObserverS264S0100000_34.l0;
            singlePetElfLogic2.getClass();
            StreakDataFinder streakDataFinder2 = StreakDataFinder.LIZ;
            String conversationId2 = singlePetElfLogic2.c.getConversationId();
            ALambdaS918S0100000_34 aLambdaS918S0100000_342 = new ALambdaS918S0100000_34(singlePetElfLogic2, 887);
            streakDataFinder2.getClass();
            StreakDataFinder.LIZJ(conversationId2, aLambdaS918S0100000_342, false);
            return;
        }
        if (state != FloatingViewState.State.SHOW) {
            return;
        }
        SinglePetElfLogic singlePetElfLogic3 = (SinglePetElfLogic) aObserverS264S0100000_34.l0;
        C970260bFN c970260bFN2 = it.LIZIZ;
        if (singlePetElfLogic3.q) {
            return;
        }
        PetElfWidgetMobUtils.LIZ(c970260bFN2, false);
        singlePetElfLogic3.q = true;
    }

    public static final void onChanged$5(AObserverS264S0100000_34 aObserverS264S0100000_34, Object obj) {
        TickleServiceLogic tickleServiceLogic = (TickleServiceLogic) aObserverS264S0100000_34.l0;
        if (!tickleServiceLogic.k) {
            tickleServiceLogic.k = true;
            C1725410utM c1725410utM = C1725410utM.LIZ;
            String str = tickleServiceLogic.g;
            c1725410utM.getClass();
            if (IMTickleSafeSwitch.LIZ() && ((Boolean) IMTickleColdStartGuide.LIZ.getValue()).booleanValue() && IMTickleExp.LIZ()) {
                IMKevaConfig.Companion.getClass();
                if (!C1750190vXK.LIZ().getTickleColdLaunchGuideShow() && C1725410utM.LIZ(str, true) && C1725410utM.LJIIIZ(str, ConversationExtKt.LJIJ(C1723450uqC.LIZ().LJII(str)), true) && C1725410utM.LIZJ(str, true)) {
                    C1750190vXK.LIZ().setTickleColdLaunchGuideShow(true);
                    String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114bbf);
                    IMNoticeLocalInsertUtil iMNoticeLocalInsertUtil = IMNoticeLocalInsertUtil.LIZ;
                    ArrayList arrayList = new ArrayList();
                    Intrinsics.checkNotNull(strLJFF);
                    arrayList.add(new TextNoticePiece(strLJFF, true));
                    SystemContent systemContentClientSetTipsSystemContent = iMNoticeLocalInsertUtil.clientSetTipsSystemContent(10004, null, arrayList);
                    InterfaceC557060LmH.LIZ.getClass();
                    C0MPA.LIZ();
                    Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                    builderLIZ.conversation(C1723450uqC.LIZ().LJII(tickleServiceLogic.d.getConversationId()));
                    builderLIZ.msgType(1);
                    builderLIZ.content(GsonUtil.LJIIJJI(systemContentClientSetTipsSystemContent));
                    Message messageBuild = builderLIZ.build();
                    messageBuild.setMsgStatus(2);
                    messageBuild.putLocalCache(-1, Boolean.TRUE);
                    C1736770vBg.LIZ(messageBuild, null, null, null);
                }
            }
        }
    }

    public static final void onChanged$6(AObserverS264S0100000_34 aObserverS264S0100000_34, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        C573420MUf c573420MUf = ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).itemData;
        if (c573420MUf != null && c573420MUf.LIZIZ()) {
            ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).hideActionTv();
            return;
        }
        if (((UrgeMergedCellUI) aObserverS264S0100000_34.l0).getCurrentMessage().getCreatedAt() < jLongValue) {
            ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).hideActionTv();
            return;
        }
        if (((UrgeMergedCellUI) aObserverS264S0100000_34.l0).getCurrentMessage().getCreatedAt() <= jLongValue && jLongValue != 0) {
            return;
        }
        String str = ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the currentTime is ");
        sb.append(((UrgeMergedCellUI) aObserverS264S0100000_34.l0).getCurrentMessage().getCreatedAt());
        sb.append("  it ");
        sb.append(jLongValue);
        sb.append(' ');
        IMLog.i(str, StringBuilderCache.release(sb));
        ((UrgeMergedCellUI) aObserverS264S0100000_34.l0).setActionTvStatus();
    }
}
