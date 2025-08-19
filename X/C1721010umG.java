package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.adreport.AdReportLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.adreport.AdReportUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.messagereport.ReportConfirmLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.messagereport.ReportConfirmUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.ChooseCancelUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.HalfChooseCancelUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleUI2;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatProfileLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatProfileUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.DefaultPlaceholderUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ExpandChatUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.LeaveChatUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.LeaveHalfUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.LeaveReportUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ThreadProfileLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ThreadProfileUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.container.LeftContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.container.RightContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.NothingNestedLogical;
import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.root.thread.ThreadTitleContainerUI;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.root.thread.ThreadTitleLogical;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0umG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721010umG {
    public static C1721260umf LIZ(InterfaceC1728110uxi ripsContext, boolean z) {
        List listListOf;
        C1721260umf c1721260umf;
        C1721260umf c1721260umf2;
        List listListOfNotNull;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) ripsContext.LJI().LIZ(SessionInfo.class, null);
        ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(ripsContext, 873);
        InterfaceC1721300umj[] interfaceC1721300umjArr = new InterfaceC1721300umj[3];
        ALambdaS865S0100000_34 aLambdaS865S0100000_342 = new ALambdaS865S0100000_34(ripsContext, 874);
        if (z) {
            ALambdaS865S0100000_34 aLambdaS865S0100000_343 = new ALambdaS865S0100000_34(ripsContext, 875);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_343, 0);
            RipsNode ripsNode = new RipsNode(aLambdaS865S0100000_343, LeaveReportUI.class, NothingLogic.class, C1708080uRP.class, R.id.opi);
            ripsNode.LJI = true;
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C1721260umf(ripsNode, (List<? extends InterfaceC1721300umj>) null));
        } else {
            ALambdaS865S0100000_34 aLambdaS865S0100000_344 = new ALambdaS865S0100000_34(ripsContext, 876);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_344, 0);
            RipsNode ripsNode2 = new RipsNode(aLambdaS865S0100000_344, LeaveHalfUI.class, NothingLogic.class, C1708080uRP.class, R.id.opi);
            ripsNode2.LJI = true;
            ALambdaS865S0100000_34 aLambdaS865S0100000_345 = new ALambdaS865S0100000_34(ripsContext, 877);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_345, 0);
            RipsNode ripsNode3 = new RipsNode(aLambdaS865S0100000_345, LeaveChatUI.class, NothingLogic.class, C1708080uRP.class, R.id.opi);
            ripsNode3.LJI = true;
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1721300umj[]{new C1721260umf(ripsNode2, (List<? extends InterfaceC1721300umj>) null), new C1721260umf(ripsNode3, (List<? extends InterfaceC1721300umj>) null)});
        }
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_342, 0);
        interfaceC1721300umjArr[0] = new C1721260umf(new RipsNode(aLambdaS865S0100000_342, LeftContainerUI.class, NothingNestedLogical.class, C1708080uRP.class, R.id.lnf), (List<? extends InterfaceC1721300umj>) listListOf);
        ALambdaS865S0100000_34 aLambdaS865S0100000_346 = new ALambdaS865S0100000_34(ripsContext, 878);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_346, 0);
        interfaceC1721300umjArr[1] = new C1721260umf(new RipsNode(aLambdaS865S0100000_346, ThreadTitleContainerUI.class, ThreadTitleLogical.class, C1711170uWO.class, R.id.vx1), (List<? extends InterfaceC1721300umj>) null);
        ALambdaS865S0100000_34 aLambdaS865S0100000_347 = new ALambdaS865S0100000_34(ripsContext, 879);
        if (z) {
            ALambdaS865S0100000_34 aLambdaS865S0100000_348 = new ALambdaS865S0100000_34(ripsContext, 880);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_348, 0);
            RipsNode ripsNode4 = new RipsNode(aLambdaS865S0100000_348, ReportConfirmUI.class, ReportConfirmLogical.class, C0UUQ.class, R.id.v_o_res_0x7f0a91e9);
            ripsNode4.LJI = true;
            listListOfNotNull = CollectionsKt__CollectionsJVMKt.listOf(new C1721260umf(ripsNode4, (List<? extends InterfaceC1721300umj>) null));
        } else {
            InterfaceC1721300umj[] interfaceC1721300umjArr2 = new InterfaceC1721300umj[7];
            if (sessionInfo != null && sessionInfo.getNeedShowAdReportBtn()) {
                ALambdaS865S0100000_34 aLambdaS865S0100000_349 = new ALambdaS865S0100000_34(ripsContext, 881);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_349, 0);
                c1721260umf = new C1721260umf(new RipsNode(aLambdaS865S0100000_349, AdReportUI.class, AdReportLogic.class, C970080bF5.class, R.id._2d_res_0x7f0a04c4), (List<? extends InterfaceC1721300umj>) null);
            } else {
                c1721260umf = null;
            }
            interfaceC1721300umjArr2[0] = c1721260umf;
            ALambdaS865S0100000_34 aLambdaS865S0100000_3410 = new ALambdaS865S0100000_34(ripsContext, 867);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3410, 0);
            RipsNode ripsNode5 = new RipsNode(aLambdaS865S0100000_3410, ChooseCancelUI.class, NothingLogic.class, C1708080uRP.class, R.id.v_o_res_0x7f0a91e9);
            ripsNode5.LJI = true;
            interfaceC1721300umjArr2[1] = new C1721260umf(ripsNode5, (List<? extends InterfaceC1721300umj>) null);
            if (sessionInfo != null && sessionInfo.getFromHalfScreen()) {
                ALambdaS865S0100000_34 aLambdaS865S0100000_3411 = new ALambdaS865S0100000_34(ripsContext, 868);
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3411, 0);
                c1721260umf2 = new C1721260umf(new RipsNode(aLambdaS865S0100000_3411, HalfChooseCancelUI.class, NothingLogic.class, C1708080uRP.class, R.id.kg7), (List<? extends InterfaceC1721300umj>) null);
            } else {
                c1721260umf2 = null;
            }
            interfaceC1721300umjArr2[2] = c1721260umf2;
            ALambdaS865S0100000_34 aLambdaS865S0100000_3412 = new ALambdaS865S0100000_34(ripsContext, 869);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3412, 0);
            RipsNode ripsNode6 = new RipsNode(aLambdaS865S0100000_3412, ExpandChatUI.class, NothingLogic.class, C1708080uRP.class, R.id.v_o_res_0x7f0a91e9);
            ripsNode6.LJI = true;
            interfaceC1721300umjArr2[3] = new C1721260umf(ripsNode6, (List<? extends InterfaceC1721300umj>) null);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3413 = new ALambdaS865S0100000_34(ripsContext, 870);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3413, 0);
            RipsNode ripsNode7 = new RipsNode(aLambdaS865S0100000_3413, ChatProfileUI.class, ChatProfileLogical.class, C1721120umR.class, R.id.v_o_res_0x7f0a91e9);
            ripsNode7.LJI = true;
            interfaceC1721300umjArr2[4] = new C1721260umf(ripsNode7, (List<? extends InterfaceC1721300umj>) null);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3414 = new ALambdaS865S0100000_34(ripsContext, 871);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3414, 0);
            RipsNode ripsNode8 = new RipsNode(aLambdaS865S0100000_3414, ThreadProfileUI.class, ThreadProfileLogical.class, C1720990umE.class, R.id.v_o_res_0x7f0a91e9);
            ripsNode8.LJI = true;
            interfaceC1721300umjArr2[5] = new C1721260umf(ripsNode8, (List<? extends InterfaceC1721300umj>) null);
            ALambdaS865S0100000_34 aLambdaS865S0100000_3415 = new ALambdaS865S0100000_34(ripsContext, 872);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_3415, 0);
            RipsNode ripsNode9 = new RipsNode(aLambdaS865S0100000_3415, DefaultPlaceholderUI.class, NothingNestedLogical.class, C1708080uRP.class, R.id.v_o_res_0x7f0a91e9);
            ripsNode9.LJI = true;
            interfaceC1721300umjArr2[6] = new C1721260umf(ripsNode9, (List<? extends InterfaceC1721300umj>) null);
            listListOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) interfaceC1721300umjArr2);
        }
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_347, 0);
        interfaceC1721300umjArr[2] = new C1721260umf(new RipsNode(aLambdaS865S0100000_347, RightContainerUI.class, NothingNestedLogical.class, C1708080uRP.class, R.id.r5__res_0x7f0a77b1), (List<? extends InterfaceC1721300umj>) listListOfNotNull);
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) interfaceC1721300umjArr);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_34, 0);
        return new C1721260umf(new RipsNode(aLambdaS865S0100000_34, TitleUI2.class, TitleLogical.class, C0UUS.class, R.id.dgz), (List<? extends InterfaceC1721300umj>) listListOf2);
    }
}
