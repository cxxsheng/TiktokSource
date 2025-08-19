package X;

import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.logic.AudioLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.logic.AudioTouchLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioTouchUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomRipsLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncUI;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootLogic2;
import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.list.thread.ThreadChatListUI;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.root.thread.ThreadRootUI2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0uiv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718940uiv extends AbstractC1718970uiy {
    public ThreadSessionInfo LIZ;
    public Conversation LIZIZ;

    @Override // X.AbstractC1718970uiy
    public final String LIZJ() {
        return "ThreadChatComposer";
    }

    @Override // X.AbstractC1718970uiy
    public final boolean LIZLLL(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        return true;
    }

    @Override // X.AbstractC1718970uiy
    public final void LIZIZ(Context context, InterfaceC1721500un3 ripsJoin, InterfaceC1728110uxi ripsContext) {
        String conversationId;
        boolean z;
        C1721270umg c1721270umg;
        Intrinsics.checkNotNullParameter(ripsJoin, "ripsJoin");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start create, conversation = ");
        sb.append(this.LIZIZ);
        IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb));
        Object objLIZ = ripsContext.LJI().LIZ(SessionInfo.class, null);
        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo");
        this.LIZ = (ThreadSessionInfo) objLIZ;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        ThreadSessionInfo threadSessionInfo = this.LIZ;
        if (threadSessionInfo != null) {
            conversationId = threadSessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        this.LIZIZ = c20433414qfLIZ.LJII(conversationId);
        ThreadSessionInfo threadSessionInfo2 = this.LIZ;
        if (threadSessionInfo2 != null && threadSessionInfo2.getSelectMsgType() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(ripsContext, 858);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_34, 0);
            RipsNode ripsNode = new RipsNode(aLambdaS865S0100000_34, ThreadRootUI2.class, ChatRoomRootLogic2.class, C1708080uRP.class, R.id.v_k_res_0x7f0a920e);
            ALambdaS865S0100000_34 aLambdaS865S0100000_342 = new ALambdaS865S0100000_34(ripsContext, 859);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_342, 0);
            c1721270umg = new C1721270umg(ripsNode, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1721300umj[]{new C1721260umf(new RipsNode(aLambdaS865S0100000_342, ThreadChatListUI.class, ChatListLogic.class, C1708080uRP.class, R.id.dfz), (List<? extends InterfaceC1721300umj>) null), C1721010umG.LIZ(ripsContext, true)}));
        } else {
            ALambdaS865S0100000_34 aLambdaS865S0100000_343 = new ALambdaS865S0100000_34(ripsContext, 860);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_343, 0);
            RipsNode ripsNode2 = new RipsNode(aLambdaS865S0100000_343, ThreadRootUI2.class, ChatRoomRootLogic2.class, C1708080uRP.class, R.id.v_k_res_0x7f0a920e);
            ALambdaS559S0200000_34 aLambdaS559S0200000_34 = new ALambdaS559S0200000_34(this, ripsContext, 76);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS559S0200000_34, 0);
            ALambdaS865S0100000_34 aLambdaS865S0100000_344 = new ALambdaS865S0100000_34(ripsContext, 861);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_344, 0);
            ALambdaS865S0100000_34 aLambdaS865S0100000_345 = new ALambdaS865S0100000_34(ripsContext, 862);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_345, 0);
            ALambdaS865S0100000_34 aLambdaS865S0100000_346 = new ALambdaS865S0100000_34(ripsContext, 863);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_346, 0);
            ALambdaS865S0100000_34 aLambdaS865S0100000_347 = new ALambdaS865S0100000_34(ripsContext, 864);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_347, 0);
            ALambdaS865S0100000_34 aLambdaS865S0100000_348 = new ALambdaS865S0100000_34(ripsContext, 865);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS865S0100000_348, 0);
            new ALambdaS865S0100000_34(ripsContext, 866);
            c1721270umg = new C1721270umg(ripsNode2, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1721300umj[]{C1721010umG.LIZ(ripsContext, false), new C1721260umf(new RipsNode(aLambdaS559S0200000_34, NestedRipsUI.class, ChatBottomRipsLogic.class, C1708290uRk.class, R.id.jc__res_0x7f0a404f), (List<? extends InterfaceC1721300umj>) null), new C1721260umf(new RipsNode(aLambdaS865S0100000_344, MultiChooseFuncUI.class, MultiChooseFuncLogic.class, C1709420uTZ.class, R.id.rnr), (List<? extends InterfaceC1721300umj>) null), new C1721260umf(new RipsNode(aLambdaS865S0100000_345, InputPanelUI.class, InputPanelLogic.class, C1719050uj6.class, R.id.o2i), (List<? extends InterfaceC1721300umj>) null), new C1721260umf(new RipsNode(aLambdaS865S0100000_346, AudioUI.class, AudioLogic.class, C1746930vS4.class, R.id.a79), (List<? extends InterfaceC1721300umj>) null), new C1721260umf(new RipsNode(aLambdaS865S0100000_347, ThreadChatListUI.class, ChatListLogic.class, C1708080uRP.class, R.id.dfz), (List<? extends InterfaceC1721300umj>) null), new C1721260umf(new RipsNode(aLambdaS865S0100000_348, AudioTouchUI.class, AudioTouchLogic.class, C1708080uRP.class, R.id._03f_res_0x7f0ab01b), (List<? extends InterfaceC1721300umj>) null), C1721290umi.d}));
        }
        c1721270umg.LIZJ(ripsContext);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("end create, conversation = ");
        sb2.append(this.LIZIZ);
        IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb2));
    }
}
