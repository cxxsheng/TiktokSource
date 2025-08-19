package X;

import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.adreport.AdReportLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.adreport.AdReportUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.ContinuesChatLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.ContinuesChatUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.messagereport.ReportConfirmLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.messagereport.ReportConfirmUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.ChooseCancelUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.HalfChooseCancelUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.redpackincentive.IncentiveIconLogical2;
import com.ss.android.ugc.aweme.im.business.chat.feature.redpackincentive.IncentiveIconUI2;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupAgreementUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatAvatarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatCallUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatHintUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupChatTitleUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupPublicTagUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupShareUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.ShareGroupLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatHintLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatProfileLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatProfileUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatTitleLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.DefaultPlaceholderUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ExpandChatUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.LeaveChatUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.LeaveHalfUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.LeaveReportUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.LegacyVerifiedTagLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.LegacyVerifiedTagUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.UnreadCountLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.UnreadCountUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.container.FunctionContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.container.LeftContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.container.RightContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.container.TitleContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.NothingNestedLogical;
import com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea.DynamicAreaLogical;
import com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea.DynamicAreaUI;
import com.ss.android.ugc.aweme.im.group.api.exp.IMPublicGroupAgreementEntryExp;
import com.ss.android.ugc.aweme.im.group.api.exp.IMShowPublicGroupTagExp;
import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0umK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721050umK {
    public static C1721260umf LIZ(InterfaceC1728110uxi ripsContext, boolean z) {
        boolean z2;
        String conversationId;
        List listListOf;
        boolean z3;
        InterfaceC1721300umj c1721260umf;
        boolean z4;
        InterfaceC1721300umj c1721260umf2;
        char c;
        C1721260umf c1721260umf3;
        InterfaceC1721300umj c1721260umf4;
        InterfaceC1721300umj c1721260umf5;
        int i;
        C1721260umf c1721260umf6;
        char c2;
        List listListOfNotNull;
        IMUser fromUser;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) ripsContext.LJI().LIZ(SessionInfo.class, null);
        if ((sessionInfo instanceof SingleSessionInfo) && (fromUser = ((SingleSessionInfo) sessionInfo).getFromUser()) != null && fromUser.isOverSeaUser() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!PlatformAbility.LIZIZ.getAccount().getCurUser().isOverseaNewUser() && !z2) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            if (sessionInfo != null) {
                conversationId = sessionInfo.getConversationId();
            } else {
                conversationId = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
            ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(ripsContext, 361);
            InterfaceC1721300umj[] interfaceC1721300umjArr = new InterfaceC1721300umj[4];
            ALambdaS865S0100000_34 aLambdaS865S0100000_342 = new ALambdaS865S0100000_34(ripsContext, 372);
            if (z) {
                ALambdaS865S0100000_34 aLambdaS865S0100000_343 = new ALambdaS865S0100000_34(ripsContext, 373);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_343, 0);
                RipsNode ripsNode = new RipsNode(aLambdaS865S0100000_343, LeaveReportUI.class, NothingLogic.class, C1708080uRP.class, R.id.opi);
                ripsNode.LJI = true;
                ALambdaS865S0100000_34 aLambdaS865S0100000_344 = new ALambdaS865S0100000_34(ripsContext, 374);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_344, 0);
                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1721300umj[]{new C1721260umf(ripsNode, (List<? extends InterfaceC1721300umj>) null), new C1721260umf(new RipsNode(aLambdaS865S0100000_344, UnreadCountUI.class, UnreadCountLogical.class, C0UU4.class, R.id._3uc_res_0x7f0ac194), (List<? extends InterfaceC1721300umj>) null)});
            } else {
                ALambdaS865S0100000_34 aLambdaS865S0100000_345 = new ALambdaS865S0100000_34(ripsContext, 375);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_345, 0);
                RipsNode ripsNode2 = new RipsNode(aLambdaS865S0100000_345, LeaveHalfUI.class, NothingLogic.class, C1708080uRP.class, R.id.opi);
                ripsNode2.LJI = true;
                ALambdaS865S0100000_34 aLambdaS865S0100000_346 = new ALambdaS865S0100000_34(ripsContext, 376);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_346, 0);
                RipsNode ripsNode3 = new RipsNode(aLambdaS865S0100000_346, LeaveChatUI.class, NothingLogic.class, C1708080uRP.class, R.id.opi);
                ripsNode3.LJI = true;
                ALambdaS865S0100000_34 aLambdaS865S0100000_347 = new ALambdaS865S0100000_34(ripsContext, 377);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_347, 0);
                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1721300umj[]{new C1721260umf(ripsNode2, (List<? extends InterfaceC1721300umj>) null), new C1721260umf(ripsNode3, (List<? extends InterfaceC1721300umj>) null), new C1721260umf(new RipsNode(aLambdaS865S0100000_347, UnreadCountUI.class, UnreadCountLogical.class, C0UU4.class, R.id._3uc_res_0x7f0ac194), (List<? extends InterfaceC1721300umj>) null)});
            }
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_342, 0);
            interfaceC1721300umjArr[0] = new C1721260umf(new RipsNode(aLambdaS865S0100000_342, LeftContainerUI.class, NothingNestedLogical.class, C1708080uRP.class, R.id.lnf), (List<? extends InterfaceC1721300umj>) listListOf);
            ALambdaS865S0100000_34 aLambdaS865S0100000_348 = new ALambdaS865S0100000_34(ripsContext, 378);
            InterfaceC1721300umj[] interfaceC1721300umjArr2 = new InterfaceC1721300umj[6];
            ALambdaS865S0100000_34 aLambdaS865S0100000_349 = new ALambdaS865S0100000_34(ripsContext, 379);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_349, 0);
            interfaceC1721300umjArr2[0] = new C1721260umf(new RipsNode(aLambdaS865S0100000_349, GroupChatAvatarUI.class, ChatAvatarLogical.class, C1721370umq.class, R.id.avatar), (List<? extends InterfaceC1721300umj>) null);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3410 = new ALambdaS865S0100000_34(ripsContext, 351);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3410, 0);
            interfaceC1721300umjArr2[1] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3410, LegacyVerifiedTagUI.class, LegacyVerifiedTagLogical.class, C0UUR.class, R.id.op2), (List<? extends InterfaceC1721300umj>) null);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3411 = new ALambdaS865S0100000_34(ripsContext, 352);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3411, 0);
            interfaceC1721300umjArr2[2] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3411, GroupChatHintUI.class, ChatHintLogical.class, C1721420umv.class, R.id.dfr), (List<? extends InterfaceC1721300umj>) null);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3412 = new ALambdaS865S0100000_34(ripsContext, 353);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3412, 0);
            RipsNode ripsNode4 = new RipsNode(aLambdaS865S0100000_3412, GroupChatTitleUI.class, ChatTitleLogical.class, C1720970umC.class, R.id.dgy);
            ripsNode4.LJI = true;
            interfaceC1721300umjArr2[3] = new C1721260umf(ripsNode4, (List<? extends InterfaceC1721300umj>) null);
            if (ConversationExtKt.LLILZ(conversationLJII) && ((Boolean) IMShowPublicGroupTagExp.LIZ.getValue()).booleanValue()) {
                z3 = true;
            } else {
                z3 = false;
            }
            ALambdaS865S0100000_34 aLambdaS865S0100000_3413 = new ALambdaS865S0100000_34(ripsContext, 354);
            if (z3) {
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3413, 0);
                c1721260umf = new C1721260umf(new RipsNode(aLambdaS865S0100000_3413, GroupPublicTagUI.class, NothingLogic.class, C1708080uRP.class, R.id.u49), (List<? extends InterfaceC1721300umj>) null);
            } else {
                c1721260umf = C1721290umi.d;
            }
            interfaceC1721300umjArr2[4] = c1721260umf;
            ALambdaS865S0100000_34 aLambdaS865S0100000_3414 = new ALambdaS865S0100000_34(ripsContext, 355);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3414, 0);
            interfaceC1721300umjArr2[5] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3414, ContinuesChatUI.class, ContinuesChatLogic.class, C0UU3.class, R.id.e6w), (List<? extends InterfaceC1721300umj>) null);
            List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) interfaceC1721300umjArr2);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_348, 0);
            interfaceC1721300umjArr[1] = new C1721260umf(new RipsNode(aLambdaS865S0100000_348, TitleContainerUI.class, NothingNestedLogical.class, C1708080uRP.class, R.id.vx1), (List<? extends InterfaceC1721300umj>) listListOf2);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3415 = new ALambdaS865S0100000_34(ripsContext, 356);
            InterfaceC1721300umj[] interfaceC1721300umjArr3 = new InterfaceC1721300umj[6];
            if (!ConversationExtKt.LLILZ(conversationLJII) || ((IMPublicGroupAgreementEntryExp.LIZ() != 3 && IMPublicGroupAgreementEntryExp.LIZ() != 4) || (sessionInfo != null && sessionInfo.getSelectMsgType() == 1))) {
                z4 = false;
            } else {
                z4 = true;
            }
            ALambdaS865S0100000_34 aLambdaS865S0100000_3416 = new ALambdaS865S0100000_34(ripsContext, 357);
            if (z4) {
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3416, 0);
                c1721260umf2 = new C1721260umf(new RipsNode(aLambdaS865S0100000_3416, GroupAgreementUI.class, NothingLogic.class, C1708080uRP.class, R.id.j9p), (List<? extends InterfaceC1721300umj>) null);
            } else {
                c1721260umf2 = C1721290umi.d;
            }
            interfaceC1721300umjArr3[0] = c1721260umf2;
            ALambdaS865S0100000_34 aLambdaS865S0100000_3417 = new ALambdaS865S0100000_34(ripsContext, 358);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3417, 0);
            interfaceC1721300umjArr3[1] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3417, GroupShareUI.class, ShareGroupLogical.class, C969940bEr.class, R.id.j_r_res_0x7f0a45e4), (List<? extends InterfaceC1721300umj>) null);
            if (C1754270vdu.LJI().LJIIIIZZ()) {
                ALambdaS865S0100000_34 aLambdaS865S0100000_3418 = new ALambdaS865S0100000_34(ripsContext, 359);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3418, 0);
                RipsNode ripsNode5 = new RipsNode(aLambdaS865S0100000_3418, HighIntentionUI.class, HighIntentionLogic.class, C1722680uox.class, R.id.jpg);
                ripsNode5.LJI = true;
                c1721260umf3 = new C1721260umf(ripsNode5, (List<? extends InterfaceC1721300umj>) null);
                c = 2;
            } else {
                c = 2;
                c1721260umf3 = null;
            }
            interfaceC1721300umjArr3[c] = c1721260umf3;
            ALambdaS865S0100000_34 aLambdaS865S0100000_3419 = new ALambdaS865S0100000_34(ripsContext, 360);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3419, 0);
            RipsNode ripsNode6 = new RipsNode(aLambdaS865S0100000_3419, DynamicAreaUI.class, DynamicAreaLogical.class, C1722640uot.class, R.id.jpg);
            ripsNode6.LJI = true;
            interfaceC1721300umjArr3[3] = new C1721260umf(ripsNode6, (List<? extends InterfaceC1721300umj>) null);
            boolean z5 = !z;
            ALambdaS865S0100000_34 aLambdaS865S0100000_3420 = new ALambdaS865S0100000_34(ripsContext, 362);
            if (z5) {
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3420, 0);
                RipsNode ripsNode7 = new RipsNode(aLambdaS865S0100000_3420, GroupChatCallUI.class, ChatCallLogical.class, C1708080uRP.class, R.id.jpg);
                ripsNode7.LJI = true;
                c1721260umf4 = new C1721260umf(ripsNode7, (List<? extends InterfaceC1721300umj>) null);
            } else {
                c1721260umf4 = C1721290umi.d;
            }
            interfaceC1721300umjArr3[4] = c1721260umf4;
            ALambdaS865S0100000_34 aLambdaS865S0100000_3421 = new ALambdaS865S0100000_34(ripsContext, 363);
            if (z5) {
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3421, 0);
                c1721260umf5 = new C1721260umf(new RipsNode(aLambdaS865S0100000_3421, IncentiveIconUI2.class, IncentiveIconLogical2.class, C1855720yHX.class, R.id.lo__res_0x7f0a4f38), (List<? extends InterfaceC1721300umj>) null);
            } else {
                c1721260umf5 = C1721290umi.d;
            }
            interfaceC1721300umjArr3[5] = c1721260umf5;
            List listListOfNotNull2 = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) interfaceC1721300umjArr3);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3415, 0);
            interfaceC1721300umjArr[2] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3415, FunctionContainerUI.class, NothingNestedLogical.class, C1708080uRP.class, R.id.function_container), (List<? extends InterfaceC1721300umj>) listListOfNotNull2);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3422 = new ALambdaS865S0100000_34(ripsContext, 364);
            if (z) {
                ALambdaS865S0100000_34 aLambdaS865S0100000_3423 = new ALambdaS865S0100000_34(ripsContext, 365);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3423, 0);
                RipsNode ripsNode8 = new RipsNode(aLambdaS865S0100000_3423, ReportConfirmUI.class, ReportConfirmLogical.class, C0UUQ.class, R.id.v_o_res_0x7f0a91e9);
                ripsNode8.LJI = true;
                listListOfNotNull = CollectionsKt__CollectionsJVMKt.listOf(new C1721260umf(ripsNode8, (List<? extends InterfaceC1721300umj>) null));
            } else {
                InterfaceC1721300umj[] interfaceC1721300umjArr4 = new InterfaceC1721300umj[7];
                if (sessionInfo != null && sessionInfo.getNeedShowAdReportBtn()) {
                    ALambdaS865S0100000_34 aLambdaS865S0100000_3424 = new ALambdaS865S0100000_34(ripsContext, 366);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3424, 0);
                    c1721260umf6 = new C1721260umf(new RipsNode(aLambdaS865S0100000_3424, AdReportUI.class, AdReportLogic.class, C970080bF5.class, R.id._2d_res_0x7f0a04c4), (List<? extends InterfaceC1721300umj>) null);
                    i = 0;
                } else {
                    i = 0;
                    c1721260umf6 = null;
                }
                interfaceC1721300umjArr4[i] = c1721260umf6;
                ALambdaS865S0100000_34 aLambdaS865S0100000_3425 = new ALambdaS865S0100000_34(ripsContext, 367);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3425, i);
                RipsNode ripsNode9 = new RipsNode(aLambdaS865S0100000_3425, ChooseCancelUI.class, NothingLogic.class, C1708080uRP.class, R.id.v_o_res_0x7f0a91e9);
                ripsNode9.LJI = true;
                C1721260umf c1721260umf7 = null;
                interfaceC1721300umjArr4[1] = new C1721260umf(ripsNode9, (List<? extends InterfaceC1721300umj>) null);
                if (sessionInfo != null && sessionInfo.getFromHalfScreen()) {
                    ALambdaS865S0100000_34 aLambdaS865S0100000_3426 = new ALambdaS865S0100000_34(ripsContext, 368);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3426, 0);
                    c1721260umf7 = new C1721260umf(new RipsNode(aLambdaS865S0100000_3426, HalfChooseCancelUI.class, NothingLogic.class, C1708080uRP.class, R.id.kg7), (List<? extends InterfaceC1721300umj>) null);
                    c2 = 2;
                } else {
                    c2 = 2;
                }
                interfaceC1721300umjArr4[c2] = c1721260umf7;
                ALambdaS865S0100000_34 aLambdaS865S0100000_3427 = new ALambdaS865S0100000_34(ripsContext, 369);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3427, 0);
                RipsNode ripsNode10 = new RipsNode(aLambdaS865S0100000_3427, ExpandChatUI.class, NothingLogic.class, C1708080uRP.class, R.id.v_o_res_0x7f0a91e9);
                ripsNode10.LJI = true;
                interfaceC1721300umjArr4[3] = new C1721260umf(ripsNode10, (List<? extends InterfaceC1721300umj>) null);
                interfaceC1721300umjArr4[4] = null;
                ALambdaS865S0100000_34 aLambdaS865S0100000_3428 = new ALambdaS865S0100000_34(ripsContext, 370);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3428, 0);
                RipsNode ripsNode11 = new RipsNode(aLambdaS865S0100000_3428, ChatProfileUI.class, ChatProfileLogical.class, C1721120umR.class, R.id.v_o_res_0x7f0a91e9);
                ripsNode11.LJI = true;
                interfaceC1721300umjArr4[5] = new C1721260umf(ripsNode11, (List<? extends InterfaceC1721300umj>) null);
                ALambdaS865S0100000_34 aLambdaS865S0100000_3429 = new ALambdaS865S0100000_34(ripsContext, 371);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3429, 0);
                RipsNode ripsNode12 = new RipsNode(aLambdaS865S0100000_3429, DefaultPlaceholderUI.class, NothingNestedLogical.class, C1708080uRP.class, R.id.v_o_res_0x7f0a91e9);
                ripsNode12.LJI = true;
                interfaceC1721300umjArr4[6] = new C1721260umf(ripsNode12, (List<? extends InterfaceC1721300umj>) null);
                listListOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) interfaceC1721300umjArr4);
            }
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3422, 0);
            interfaceC1721300umjArr[3] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3422, RightContainerUI.class, NothingNestedLogical.class, C1708080uRP.class, R.id.r5__res_0x7f0a77b1), (List<? extends InterfaceC1721300umj>) listListOfNotNull);
            List listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) interfaceC1721300umjArr);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_34, 0);
            return new C1721260umf(new RipsNode(aLambdaS865S0100000_34, TitleUI2.class, TitleLogical.class, C0UUS.class, R.id.dgz), (List<? extends InterfaceC1721300umj>) listListOf3);
        }
        ALambdaS865S0100000_34 aLambdaS865S0100000_3430 = new ALambdaS865S0100000_34(ripsContext, 345);
        ALambdaS865S0100000_34 aLambdaS865S0100000_3431 = new ALambdaS865S0100000_34(ripsContext, 346);
        ALambdaS865S0100000_34 aLambdaS865S0100000_3432 = new ALambdaS865S0100000_34(ripsContext, 347);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3432, 0);
        RipsNode ripsNode13 = new RipsNode(aLambdaS865S0100000_3432, LeaveChatUI.class, NothingLogic.class, C1708080uRP.class, R.id.opi);
        ripsNode13.LJI = true;
        List listListOf4 = CollectionsKt__CollectionsJVMKt.listOf(new C1721260umf(ripsNode13, (List<? extends InterfaceC1721300umj>) null));
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3431, 0);
        ALambdaS865S0100000_34 aLambdaS865S0100000_3433 = new ALambdaS865S0100000_34(ripsContext, 348);
        ALambdaS865S0100000_34 aLambdaS865S0100000_3434 = new ALambdaS865S0100000_34(ripsContext, 349);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3434, 0);
        ALambdaS865S0100000_34 aLambdaS865S0100000_3435 = new ALambdaS865S0100000_34(ripsContext, 350);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3435, 0);
        RipsNode ripsNode14 = new RipsNode(aLambdaS865S0100000_3435, GroupChatTitleUI.class, ChatTitleLogical.class, C1720970umC.class, R.id.dgy);
        ripsNode14.LJI = true;
        List listListOf5 = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1721300umj[]{new C1721260umf(new RipsNode(aLambdaS865S0100000_3434, GroupChatAvatarUI.class, ChatAvatarLogical.class, C1721370umq.class, R.id.avatar), (List<? extends InterfaceC1721300umj>) null), new C1721260umf(ripsNode14, (List<? extends InterfaceC1721300umj>) null)});
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3433, 0);
        List listListOf6 = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1721300umj[]{new C1721260umf(new RipsNode(aLambdaS865S0100000_3431, LeftContainerUI.class, NothingNestedLogical.class, C1708080uRP.class, R.id.lnf), (List<? extends InterfaceC1721300umj>) listListOf4), new C1721260umf(new RipsNode(aLambdaS865S0100000_3433, TitleContainerUI.class, NothingNestedLogical.class, C1708080uRP.class, R.id.vx1), (List<? extends InterfaceC1721300umj>) listListOf5)});
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3430, 0);
        return new C1721260umf(new RipsNode(aLambdaS865S0100000_3430, TitleUI2.class, TitleLogical.class, C0UUS.class, R.id.dgz), (List<? extends InterfaceC1721300umj>) listListOf6);
    }
}
