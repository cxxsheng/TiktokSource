package X;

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
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatAvatarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatCallUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatTitleUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTypingLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTypingUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatHintLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatProfileLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatProfileUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatTitleLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatVerifiedLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatVerifiedUI;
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
import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0umL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721060umL {
    public static C1721260umf LIZ(InterfaceC1728110uxi ripsContext, boolean z) {
        boolean z2;
        List listListOf;
        C1721260umf c1721260umf;
        InterfaceC1721300umj c1721260umf2;
        InterfaceC1721300umj c1721260umf3;
        C1721260umf c1721260umf4;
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
            ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(ripsContext, 657);
            InterfaceC1721300umj[] interfaceC1721300umjArr = new InterfaceC1721300umj[4];
            ALambdaS865S0100000_34 aLambdaS865S0100000_342 = new ALambdaS865S0100000_34(ripsContext, 667);
            if (z) {
                ALambdaS865S0100000_34 aLambdaS865S0100000_343 = new ALambdaS865S0100000_34(ripsContext, 668);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_343, 0);
                RipsNode ripsNode = new RipsNode(aLambdaS865S0100000_343, LeaveReportUI.class, NothingLogic.class, C1708080uRP.class, R.id.opi);
                ripsNode.LJI = true;
                ALambdaS865S0100000_34 aLambdaS865S0100000_344 = new ALambdaS865S0100000_34(ripsContext, 669);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_344, 0);
                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1721300umj[]{new C1721260umf(ripsNode, (List<? extends InterfaceC1721300umj>) null), new C1721260umf(new RipsNode(aLambdaS865S0100000_344, UnreadCountUI.class, UnreadCountLogical.class, C0UU4.class, R.id._3uc_res_0x7f0ac194), (List<? extends InterfaceC1721300umj>) null)});
            } else {
                ALambdaS865S0100000_34 aLambdaS865S0100000_345 = new ALambdaS865S0100000_34(ripsContext, 670);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_345, 0);
                RipsNode ripsNode2 = new RipsNode(aLambdaS865S0100000_345, LeaveHalfUI.class, NothingLogic.class, C1708080uRP.class, R.id.opi);
                ripsNode2.LJI = true;
                ALambdaS865S0100000_34 aLambdaS865S0100000_346 = new ALambdaS865S0100000_34(ripsContext, 671);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_346, 0);
                RipsNode ripsNode3 = new RipsNode(aLambdaS865S0100000_346, LeaveChatUI.class, NothingLogic.class, C1708080uRP.class, R.id.opi);
                ripsNode3.LJI = true;
                ALambdaS865S0100000_34 aLambdaS865S0100000_347 = new ALambdaS865S0100000_34(ripsContext, 672);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_347, 0);
                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1721300umj[]{new C1721260umf(ripsNode2, (List<? extends InterfaceC1721300umj>) null), new C1721260umf(ripsNode3, (List<? extends InterfaceC1721300umj>) null), new C1721260umf(new RipsNode(aLambdaS865S0100000_347, UnreadCountUI.class, UnreadCountLogical.class, C0UU4.class, R.id._3uc_res_0x7f0ac194), (List<? extends InterfaceC1721300umj>) null)});
            }
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_342, 0);
            interfaceC1721300umjArr[0] = new C1721260umf(new RipsNode(aLambdaS865S0100000_342, LeftContainerUI.class, NothingNestedLogical.class, C1708080uRP.class, R.id.lnf), (List<? extends InterfaceC1721300umj>) listListOf);
            ALambdaS865S0100000_34 aLambdaS865S0100000_348 = new ALambdaS865S0100000_34(ripsContext, 673);
            ALambdaS865S0100000_34 aLambdaS865S0100000_349 = new ALambdaS865S0100000_34(ripsContext, 674);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_349, 0);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3410 = new ALambdaS865S0100000_34(ripsContext, 647);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3410, 0);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3411 = new ALambdaS865S0100000_34(ripsContext, 648);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3411, 0);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3412 = new ALambdaS865S0100000_34(ripsContext, 649);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3412, 0);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3413 = new ALambdaS865S0100000_34(ripsContext, 650);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3413, 0);
            RipsNode ripsNode4 = new RipsNode(aLambdaS865S0100000_3413, SingleTypingUI.class, SingleTypingLogic.class, C1720090ukm.class, R.id.dgy);
            ripsNode4.LJI = true;
            ALambdaS865S0100000_34 aLambdaS865S0100000_3414 = new ALambdaS865S0100000_34(ripsContext, 651);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3414, 0);
            RipsNode ripsNode5 = new RipsNode(aLambdaS865S0100000_3414, SingleChatTitleUI.class, ChatTitleLogical.class, C1720970umC.class, R.id.dgy);
            ripsNode5.LJI = true;
            ALambdaS865S0100000_34 aLambdaS865S0100000_3415 = new ALambdaS865S0100000_34(ripsContext, 652);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3415, 0);
            List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1721300umj[]{new C1721260umf(new RipsNode(aLambdaS865S0100000_349, SingleChatAvatarUI.class, ChatAvatarLogical.class, C1721370umq.class, R.id.avatar), (List<? extends InterfaceC1721300umj>) null), new C1721260umf(new RipsNode(aLambdaS865S0100000_3410, LegacyVerifiedTagUI.class, LegacyVerifiedTagLogical.class, C0UUR.class, R.id.op2), (List<? extends InterfaceC1721300umj>) null), new C1721260umf(new RipsNode(aLambdaS865S0100000_3411, ChatVerifiedUI.class, ChatVerifiedLogical.class, C1721570unA.class, R.id.dg3), (List<? extends InterfaceC1721300umj>) null), new C1721260umf(new RipsNode(aLambdaS865S0100000_3412, SingleChatHintUI.class, ChatHintLogical.class, C1721420umv.class, R.id.dfr), (List<? extends InterfaceC1721300umj>) null), new C1721260umf(ripsNode4, (List<? extends InterfaceC1721300umj>) null), new C1721260umf(ripsNode5, (List<? extends InterfaceC1721300umj>) null), new C1721260umf(new RipsNode(aLambdaS865S0100000_3415, ContinuesChatUI.class, ContinuesChatLogic.class, C0UU3.class, R.id.e6w), (List<? extends InterfaceC1721300umj>) null)});
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_348, 0);
            interfaceC1721300umjArr[1] = new C1721260umf(new RipsNode(aLambdaS865S0100000_348, TitleContainerUI.class, NothingNestedLogical.class, C1708080uRP.class, R.id.vx1), (List<? extends InterfaceC1721300umj>) listListOf2);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3416 = new ALambdaS865S0100000_34(ripsContext, 653);
            InterfaceC1721300umj[] interfaceC1721300umjArr2 = new InterfaceC1721300umj[4];
            if (C1754270vdu.LJI().LJIIIIZZ()) {
                ALambdaS865S0100000_34 aLambdaS865S0100000_3417 = new ALambdaS865S0100000_34(ripsContext, 654);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3417, 0);
                RipsNode ripsNode6 = new RipsNode(aLambdaS865S0100000_3417, HighIntentionUI.class, HighIntentionLogic.class, C1722680uox.class, R.id.jpg);
                ripsNode6.LJI = true;
                c1721260umf = new C1721260umf(ripsNode6, (List<? extends InterfaceC1721300umj>) null);
            } else {
                c1721260umf = null;
            }
            interfaceC1721300umjArr2[0] = c1721260umf;
            ALambdaS865S0100000_34 aLambdaS865S0100000_3418 = new ALambdaS865S0100000_34(ripsContext, 655);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3418, 0);
            RipsNode ripsNode7 = new RipsNode(aLambdaS865S0100000_3418, DynamicAreaUI.class, DynamicAreaLogical.class, C1722640uot.class, R.id.jpg);
            ripsNode7.LJI = true;
            interfaceC1721300umjArr2[1] = new C1721260umf(ripsNode7, (List<? extends InterfaceC1721300umj>) null);
            boolean z3 = !z;
            ALambdaS865S0100000_34 aLambdaS865S0100000_3419 = new ALambdaS865S0100000_34(ripsContext, 656);
            if (z3) {
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3419, 0);
                RipsNode ripsNode8 = new RipsNode(aLambdaS865S0100000_3419, SingleChatCallUI.class, ChatCallLogical.class, C1708080uRP.class, R.id.jpg);
                ripsNode8.LJI = true;
                c1721260umf2 = new C1721260umf(ripsNode8, (List<? extends InterfaceC1721300umj>) null);
            } else {
                c1721260umf2 = C1721290umi.d;
            }
            interfaceC1721300umjArr2[2] = c1721260umf2;
            ALambdaS865S0100000_34 aLambdaS865S0100000_3420 = new ALambdaS865S0100000_34(ripsContext, 658);
            if (z3) {
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3420, 0);
                c1721260umf3 = new C1721260umf(new RipsNode(aLambdaS865S0100000_3420, IncentiveIconUI2.class, IncentiveIconLogical2.class, C1855720yHX.class, R.id.lo__res_0x7f0a4f38), (List<? extends InterfaceC1721300umj>) null);
            } else {
                c1721260umf3 = C1721290umi.d;
            }
            interfaceC1721300umjArr2[3] = c1721260umf3;
            List listListOfNotNull2 = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) interfaceC1721300umjArr2);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3416, 0);
            interfaceC1721300umjArr[2] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3416, FunctionContainerUI.class, NothingNestedLogical.class, C1708080uRP.class, R.id.function_container), (List<? extends InterfaceC1721300umj>) listListOfNotNull2);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3421 = new ALambdaS865S0100000_34(ripsContext, 659);
            if (z) {
                ALambdaS865S0100000_34 aLambdaS865S0100000_3422 = new ALambdaS865S0100000_34(ripsContext, 660);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3422, 0);
                RipsNode ripsNode9 = new RipsNode(aLambdaS865S0100000_3422, ReportConfirmUI.class, ReportConfirmLogical.class, C0UUQ.class, R.id.v_o_res_0x7f0a91e9);
                ripsNode9.LJI = true;
                listListOfNotNull = CollectionsKt__CollectionsJVMKt.listOf(new C1721260umf(ripsNode9, (List<? extends InterfaceC1721300umj>) null));
            } else {
                InterfaceC1721300umj[] interfaceC1721300umjArr3 = new InterfaceC1721300umj[6];
                if (sessionInfo != null && sessionInfo.getNeedShowAdReportBtn()) {
                    ALambdaS865S0100000_34 aLambdaS865S0100000_3423 = new ALambdaS865S0100000_34(ripsContext, 661);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3423, 0);
                    c1721260umf4 = new C1721260umf(new RipsNode(aLambdaS865S0100000_3423, AdReportUI.class, AdReportLogic.class, C970080bF5.class, R.id._2d_res_0x7f0a04c4), (List<? extends InterfaceC1721300umj>) null);
                } else {
                    c1721260umf4 = null;
                }
                interfaceC1721300umjArr3[0] = c1721260umf4;
                ALambdaS865S0100000_34 aLambdaS865S0100000_3424 = new ALambdaS865S0100000_34(ripsContext, 662);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3424, 0);
                RipsNode ripsNode10 = new RipsNode(aLambdaS865S0100000_3424, ChooseCancelUI.class, NothingLogic.class, C1708080uRP.class, R.id.v_o_res_0x7f0a91e9);
                ripsNode10.LJI = true;
                C1721260umf c1721260umf5 = null;
                interfaceC1721300umjArr3[1] = new C1721260umf(ripsNode10, (List<? extends InterfaceC1721300umj>) null);
                if (sessionInfo != null && sessionInfo.getFromHalfScreen()) {
                    ALambdaS865S0100000_34 aLambdaS865S0100000_3425 = new ALambdaS865S0100000_34(ripsContext, 663);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3425, 0);
                    c1721260umf5 = new C1721260umf(new RipsNode(aLambdaS865S0100000_3425, HalfChooseCancelUI.class, NothingLogic.class, C1708080uRP.class, R.id.kg7), (List<? extends InterfaceC1721300umj>) null);
                }
                interfaceC1721300umjArr3[2] = c1721260umf5;
                ALambdaS865S0100000_34 aLambdaS865S0100000_3426 = new ALambdaS865S0100000_34(ripsContext, 664);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3426, 0);
                RipsNode ripsNode11 = new RipsNode(aLambdaS865S0100000_3426, ExpandChatUI.class, NothingLogic.class, C1708080uRP.class, R.id.v_o_res_0x7f0a91e9);
                ripsNode11.LJI = true;
                interfaceC1721300umjArr3[3] = new C1721260umf(ripsNode11, (List<? extends InterfaceC1721300umj>) null);
                ALambdaS865S0100000_34 aLambdaS865S0100000_3427 = new ALambdaS865S0100000_34(ripsContext, 665);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3427, 0);
                RipsNode ripsNode12 = new RipsNode(aLambdaS865S0100000_3427, ChatProfileUI.class, ChatProfileLogical.class, C1721120umR.class, R.id.v_o_res_0x7f0a91e9);
                ripsNode12.LJI = true;
                interfaceC1721300umjArr3[4] = new C1721260umf(ripsNode12, (List<? extends InterfaceC1721300umj>) null);
                ALambdaS865S0100000_34 aLambdaS865S0100000_3428 = new ALambdaS865S0100000_34(ripsContext, 666);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3428, 0);
                RipsNode ripsNode13 = new RipsNode(aLambdaS865S0100000_3428, DefaultPlaceholderUI.class, NothingNestedLogical.class, C1708080uRP.class, R.id.v_o_res_0x7f0a91e9);
                ripsNode13.LJI = true;
                interfaceC1721300umjArr3[5] = new C1721260umf(ripsNode13, (List<? extends InterfaceC1721300umj>) null);
                listListOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) interfaceC1721300umjArr3);
            }
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3421, 0);
            interfaceC1721300umjArr[3] = new C1721260umf(new RipsNode(aLambdaS865S0100000_3421, RightContainerUI.class, NothingNestedLogical.class, C1708080uRP.class, R.id.r5__res_0x7f0a77b1), (List<? extends InterfaceC1721300umj>) listListOfNotNull);
            List listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) interfaceC1721300umjArr);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_34, 0);
            return new C1721260umf(new RipsNode(aLambdaS865S0100000_34, TitleUI2.class, TitleLogical.class, C0UUS.class, R.id.dgz), (List<? extends InterfaceC1721300umj>) listListOf3);
        }
        ALambdaS865S0100000_34 aLambdaS865S0100000_3429 = new ALambdaS865S0100000_34(ripsContext, 640);
        ALambdaS865S0100000_34 aLambdaS865S0100000_3430 = new ALambdaS865S0100000_34(ripsContext, 641);
        ALambdaS865S0100000_34 aLambdaS865S0100000_3431 = new ALambdaS865S0100000_34(ripsContext, 642);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3431, 0);
        RipsNode ripsNode14 = new RipsNode(aLambdaS865S0100000_3431, LeaveChatUI.class, NothingLogic.class, C1708080uRP.class, R.id.opi);
        ripsNode14.LJI = true;
        List listListOf4 = CollectionsKt__CollectionsJVMKt.listOf(new C1721260umf(ripsNode14, (List<? extends InterfaceC1721300umj>) null));
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3430, 0);
        ALambdaS865S0100000_34 aLambdaS865S0100000_3432 = new ALambdaS865S0100000_34(ripsContext, 643);
        ALambdaS865S0100000_34 aLambdaS865S0100000_3433 = new ALambdaS865S0100000_34(ripsContext, 644);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3433, 0);
        ALambdaS865S0100000_34 aLambdaS865S0100000_3434 = new ALambdaS865S0100000_34(ripsContext, 645);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3434, 0);
        ALambdaS865S0100000_34 aLambdaS865S0100000_3435 = new ALambdaS865S0100000_34(ripsContext, 646);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3435, 0);
        RipsNode ripsNode15 = new RipsNode(aLambdaS865S0100000_3435, SingleChatTitleUI.class, ChatTitleLogical.class, C1720970umC.class, R.id.dgy);
        ripsNode15.LJI = true;
        List listListOf5 = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1721300umj[]{new C1721260umf(new RipsNode(aLambdaS865S0100000_3433, SingleChatAvatarUI.class, ChatAvatarLogical.class, C1721370umq.class, R.id.avatar), (List<? extends InterfaceC1721300umj>) null), new C1721260umf(new RipsNode(aLambdaS865S0100000_3434, ChatVerifiedUI.class, ChatVerifiedLogical.class, C1721570unA.class, R.id.dg3), (List<? extends InterfaceC1721300umj>) null), new C1721260umf(ripsNode15, (List<? extends InterfaceC1721300umj>) null)});
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3432, 0);
        List listListOf6 = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1721300umj[]{new C1721260umf(new RipsNode(aLambdaS865S0100000_3430, LeftContainerUI.class, NothingNestedLogical.class, C1708080uRP.class, R.id.lnf), (List<? extends InterfaceC1721300umj>) listListOf4), new C1721260umf(new RipsNode(aLambdaS865S0100000_3432, TitleContainerUI.class, NothingNestedLogical.class, C1708080uRP.class, R.id.vx1), (List<? extends InterfaceC1721300umj>) listListOf5)});
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3429, 0);
        return new C1721260umf(new RipsNode(aLambdaS865S0100000_3429, TitleUI2.class, TitleLogical.class, C0UUS.class, R.id.dgz), (List<? extends InterfaceC1721300umj>) listListOf6);
    }
}
