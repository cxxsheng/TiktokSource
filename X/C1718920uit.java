package X;

import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.logic.AudioTouchLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioTouchUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.ban.BanUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.InteractiveLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.unread.UnreadTipsLogicNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.unread.UnreadTipsUINew;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipsUILazy;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.FormatLoadingLogical;
import com.ss.android.ugc.aweme.im.format.chatroom.single.FormatLoadingUI;
import com.ss.android.ugc.aweme.im.format.chatroom.single.FormatSingleChatListNewUI;
import com.ss.android.ugc.aweme.im.format.chatroom.single.FormatSingleChatRoomRootUI;
import com.ss.android.ugc.aweme.im.format.rips.audio.FormatAudioLogic;
import com.ss.android.ugc.aweme.im.format.rips.audio.FormatAudioUI;
import com.ss.android.ugc.aweme.im.format.rips.input.FormatInputPanelUI;
import com.ss.android.ugc.aweme.im.format.rips.input.FormatInputV2Logic;
import com.ss.android.ugc.aweme.im.format.rips.input.FormatInputV2UI;
import com.ss.android.ugc.aweme.im.format.rips.interactive.FormatInteractiveUI;
import com.ss.android.ugc.aweme.im.format.rips.multichoose.FormatMultiChooseUI;
import com.ss.android.ugc.aweme.im.format.rips.publish.FormatBottomMsgPublishLogic;
import com.ss.android.ugc.aweme.im.format.rips.publish.FormatBottomMsgPublishUI;
import com.ss.android.ugc.aweme.im.format.rips.title.FormatHalfTitleLogical;
import com.ss.android.ugc.aweme.im.format.rips.title.FormatHalfTitleUI;
import com.ss.android.ugc.aweme.im.format.rips.title.FormatTitleLogical;
import com.ss.android.ugc.aweme.im.format.rips.title.FormatTitleUI;
import com.ss.android.ugc.aweme.im.format.rips.topbar.FormatSingleChatTopbarLogic;
import com.ss.android.ugc.aweme.im.format.rips.topbar.FormatSingleChatTopbarUI;
import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0uit, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718920uit extends AbstractC1718970uiy {
    public SingleSessionInfo LIZ;
    public Conversation LIZIZ;
    public boolean LIZJ;

    @Override // X.AbstractC1718970uiy
    public final String LIZJ() {
        return "FormatChatComposer";
    }

    @Override // X.AbstractC1718970uiy
    public final boolean LIZLLL(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        return true;
    }

    @Override // X.AbstractC1718970uiy
    public final void LIZIZ(Context context, InterfaceC1721500un3 ripsJoin, InterfaceC1728110uxi ripsContext) {
        String conversationId;
        boolean zBooleanValue;
        C1721270umg c1721270umg;
        InterfaceC1721300umj c1721260umf;
        InterfaceC1721300umj c1721260umf2;
        boolean z;
        InterfaceC1721300umj c1721260umf3;
        boolean z2;
        InterfaceC1721300umj c1721260umf4;
        InterfaceC1721300umj c1721260umf5;
        Intrinsics.checkNotNullParameter(ripsJoin, "ripsJoin");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        IMModuleTag iMModuleTag = IMModuleTag.FORMAT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start create, conversation = ");
        sb.append(this.LIZIZ);
        IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb));
        Object objLIZ = ripsContext.LJI().LIZ(SessionInfo.class, null);
        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        this.LIZ = (SingleSessionInfo) objLIZ;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SingleSessionInfo singleSessionInfo = this.LIZ;
        if (singleSessionInfo != null) {
            conversationId = singleSessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        this.LIZIZ = c20433414qfLIZ.LJII(conversationId);
        Boolean bool = (Boolean) ripsContext.LJI().LIZ(Boolean.class, "halfMode");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.LIZJ = zBooleanValue;
        SingleSessionInfo singleSessionInfo2 = this.LIZ;
        if (singleSessionInfo2 != null) {
            singleSessionInfo2.getSelectMsgType();
        }
        if (PlatformAbility.LIZIZ.getAccount().getCurUser().isOverseaNewUser()) {
            ALambdaS559S0200000_34 aLambdaS559S0200000_34 = new ALambdaS559S0200000_34(this, ripsContext, 67);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS559S0200000_34, 0);
            RipsNode ripsNode = new RipsNode(aLambdaS559S0200000_34, FormatSingleChatRoomRootUI.class, FormatChatRoomRootLogic.class, C1708080uRP.class, R.id.v_k_res_0x7f0a920e);
            InterfaceC1721300umj[] interfaceC1721300umjArr = new InterfaceC1721300umj[4];
            boolean z3 = this.LIZJ;
            ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(ripsContext, 738);
            if (z3) {
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_34, 0);
                c1721260umf4 = new C1721260umf(new RipsNode(aLambdaS865S0100000_34, FormatHalfTitleUI.class, FormatHalfTitleLogical.class, C1708080uRP.class, R.id.dgz), (List<? extends InterfaceC1721300umj>) null);
            } else {
                c1721260umf4 = C1721290umi.d;
            }
            interfaceC1721300umjArr[0] = c1721260umf4;
            boolean z4 = !this.LIZJ;
            ALambdaS865S0100000_34 aLambdaS865S0100000_342 = new ALambdaS865S0100000_34(ripsContext, 739);
            if (z4) {
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_342, 0);
                c1721260umf5 = new C1721260umf(new RipsNode(aLambdaS865S0100000_342, FormatTitleUI.class, FormatTitleLogical.class, C1708080uRP.class, R.id.dgz), (List<? extends InterfaceC1721300umj>) null);
            } else {
                c1721260umf5 = C1721290umi.d;
            }
            interfaceC1721300umjArr[1] = c1721260umf5;
            ALambdaS865S0100000_34 aLambdaS865S0100000_343 = new ALambdaS865S0100000_34(ripsContext, 740);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_343, 0);
            interfaceC1721300umjArr[2] = new C1721260umf(new RipsNode(aLambdaS865S0100000_343, FormatSingleChatListNewUI.class, ChatListLogic.class, C1708080uRP.class, R.id.dfz), (List<? extends InterfaceC1721300umj>) null);
            ALambdaS865S0100000_34 aLambdaS865S0100000_344 = new ALambdaS865S0100000_34(ripsContext, 741);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_344, 0);
            interfaceC1721300umjArr[3] = new C1721260umf(new RipsNode(aLambdaS865S0100000_344, BanUI.class, NothingLogic.class, C1708080uRP.class, R.id.ss__res_0x7f0a7bfe), (List<? extends InterfaceC1721300umj>) null);
            c1721270umg = new C1721270umg(ripsNode, CollectionsKt__CollectionsKt.listOf((Object[]) interfaceC1721300umjArr));
        } else {
            ALambdaS559S0200000_34 aLambdaS559S0200000_342 = new ALambdaS559S0200000_34(this, ripsContext, 68);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS559S0200000_342, 0);
            RipsNode ripsNode2 = new RipsNode(aLambdaS559S0200000_342, FormatSingleChatRoomRootUI.class, FormatChatRoomRootLogic.class, C1708080uRP.class, R.id.v_k_res_0x7f0a920e);
            InterfaceC1721300umj[] interfaceC1721300umjArr2 = new InterfaceC1721300umj[16];
            ALambdaS865S0100000_34 aLambdaS865S0100000_345 = new ALambdaS865S0100000_34(ripsContext, 750);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_345, 0);
            interfaceC1721300umjArr2[0] = new C1721260umf(new RipsNode(aLambdaS865S0100000_345, FormatLoadingUI.class, FormatLoadingLogical.class, C1708080uRP.class, R.id.loading_view), (List<? extends InterfaceC1721300umj>) null);
            boolean z5 = this.LIZJ;
            ALambdaS865S0100000_34 aLambdaS865S0100000_346 = new ALambdaS865S0100000_34(ripsContext, 751);
            if (z5) {
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_346, 0);
                c1721260umf = new C1721260umf(new RipsNode(aLambdaS865S0100000_346, FormatHalfTitleUI.class, FormatHalfTitleLogical.class, C1708080uRP.class, R.id.dgz), (List<? extends InterfaceC1721300umj>) null);
            } else {
                c1721260umf = C1721290umi.d;
            }
            interfaceC1721300umjArr2[1] = c1721260umf;
            boolean z6 = !this.LIZJ;
            ALambdaS865S0100000_34 aLambdaS865S0100000_347 = new ALambdaS865S0100000_34(ripsContext, 752);
            if (z6) {
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_347, 0);
                c1721260umf2 = new C1721260umf(new RipsNode(aLambdaS865S0100000_347, FormatTitleUI.class, FormatTitleLogical.class, C1708080uRP.class, R.id.dgz), (List<? extends InterfaceC1721300umj>) null);
            } else {
                c1721260umf2 = C1721290umi.d;
            }
            interfaceC1721300umjArr2[2] = c1721260umf2;
            ALambdaS865S0100000_34 aLambdaS865S0100000_348 = new ALambdaS865S0100000_34(ripsContext, 753);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_348, 0);
            interfaceC1721300umjArr2[3] = new C1721260umf(new RipsNode(aLambdaS865S0100000_348, FormatInputV2UI.class, FormatInputV2Logic.class, C0UWX.class, R.id.jc__res_0x7f0a404f), (List<? extends InterfaceC1721300umj>) null);
            ALambdaS865S0100000_34 aLambdaS865S0100000_349 = new ALambdaS865S0100000_34(ripsContext, 754);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_349, 0);
            interfaceC1721300umjArr2[4] = new C1721260umf(new RipsNode(aLambdaS865S0100000_349, FormatMultiChooseUI.class, MultiChooseFuncLogic.class, C1709420uTZ.class, R.id.rnr), (List<? extends InterfaceC1721300umj>) null);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3410 = new ALambdaS865S0100000_34(ripsContext, 755);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3410, 0);
            interfaceC1721300umjArr2[5] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3410, FormatBottomMsgPublishUI.class, FormatBottomMsgPublishLogic.class, C1709410uTY.class, R.id.rmj), (List<? extends InterfaceC1721300umj>) null);
            Conversation conversation = this.LIZIZ;
            if (conversation != null && conversation.getUnreadCount() > 0) {
                z = !conversation.isMute();
            } else {
                z = false;
            }
            ALambdaS865S0100000_34 aLambdaS865S0100000_3411 = new ALambdaS865S0100000_34(ripsContext, 756);
            if (z) {
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3411, 0);
                c1721260umf3 = new C1721260umf(new RipsNode(aLambdaS865S0100000_3411, UnreadTipsUINew.class, UnreadTipsLogicNew.class, C1720360ulD.class, R.id._3un_res_0x7f0ac19f), (List<? extends InterfaceC1721300umj>) null);
            } else {
                c1721260umf3 = C1721290umi.d;
            }
            interfaceC1721300umjArr2[6] = c1721260umf3;
            ALambdaS865S0100000_34 aLambdaS865S0100000_3412 = new ALambdaS865S0100000_34(ripsContext, 757);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3412, 0);
            interfaceC1721300umjArr2[7] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3412, FormatInputPanelUI.class, InputPanelLogic.class, C1719050uj6.class, R.id.o2i), (List<? extends InterfaceC1721300umj>) null);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3413 = new ALambdaS865S0100000_34(ripsContext, 742);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3413, 0);
            interfaceC1721300umjArr2[8] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3413, NewMsgTipsUILazy.class, NewMsgTipLogic.class, C1716390ueo.class, R.id.r5t), (List<? extends InterfaceC1721300umj>) null);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3414 = new ALambdaS865S0100000_34(ripsContext, 743);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3414, 0);
            interfaceC1721300umjArr2[9] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3414, FormatInteractiveUI.class, InteractiveLogic.class, C1708080uRP.class, R.id.k_q_res_0x7f0a4c4f), (List<? extends InterfaceC1721300umj>) null);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3415 = new ALambdaS865S0100000_34(ripsContext, 744);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3415, 0);
            interfaceC1721300umjArr2[10] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3415, FormatAudioUI.class, FormatAudioLogic.class, C1746930vS4.class, R.id.a79), (List<? extends InterfaceC1721300umj>) null);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3416 = new ALambdaS865S0100000_34(ripsContext, 745);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3416, 0);
            interfaceC1721300umjArr2[11] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3416, FormatSingleChatTopbarUI.class, FormatSingleChatTopbarLogic.class, C969850bEi.class, R.id.xof), (List<? extends InterfaceC1721300umj>) null);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3417 = new ALambdaS865S0100000_34(ripsContext, 746);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3417, 0);
            interfaceC1721300umjArr2[12] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3417, FormatSingleChatListNewUI.class, ChatListLogic.class, C1708080uRP.class, R.id.dfz), (List<? extends InterfaceC1721300umj>) null);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3418 = new ALambdaS865S0100000_34(ripsContext, 747);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3418, 0);
            interfaceC1721300umjArr2[13] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3418, AudioTouchUI.class, AudioTouchLogic.class, C1708080uRP.class, R.id._03f_res_0x7f0ab01b), (List<? extends InterfaceC1721300umj>) null);
            new ALambdaS865S0100000_34(ripsContext, 748);
            InterfaceC1721300umj c1721260umf6 = C1721290umi.d;
            interfaceC1721300umjArr2[14] = c1721260umf6;
            if (ABIMDisableActionExp.LIZ() && ImBanInfoManager.LIZIZ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            ALambdaS865S0100000_34 aLambdaS865S0100000_3419 = new ALambdaS865S0100000_34(ripsContext, 749);
            if (z2) {
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3419, 0);
                c1721260umf6 = new C1721260umf(new RipsNode(aLambdaS865S0100000_3419, DisableInputActionUI.class, DisableInputActionLogic.class, C970100bF7.class, R.id.osp), (List<? extends InterfaceC1721300umj>) null);
            }
            interfaceC1721300umjArr2[15] = c1721260umf6;
            c1721270umg = new C1721270umg(ripsNode2, CollectionsKt__CollectionsKt.listOf((Object[]) interfaceC1721300umjArr2));
        }
        c1721270umg.LIZJ(ripsContext);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("end create, conversation = ");
        sb2.append(this.LIZIZ);
        IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb2));
    }
}
