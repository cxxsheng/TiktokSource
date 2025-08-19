package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.threadrootmessagedivider.ThreadRootMessageDividerCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.threadrootmessagedivider.ThreadRootMessageDividerCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.threadrootmessagedivider.ThreadRootMessageDividerState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MUD, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MUD extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MTB> f1754O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJL(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MTB> LJIJ() {
        return this.f1754O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MUG
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ThreadRootMessageDividerCellLogic threadRootMessageDividerCellLogic = new ThreadRootMessageDividerCellLogic(this.LIZJ.f1754O);
                threadRootMessageDividerCellLogic.setClass(ThreadRootMessageDividerState.class, ThreadRootMessageDividerCellUI.class);
                ((ArrayList) this.LIZ).add(threadRootMessageDividerCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1704110uL0();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final int LJJJ(CellInteract cellInteract) {
        if (cellInteract != null) {
            return 0;
        }
        return LJJIZ(2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MUD(InjectionAware injectionAware, C0MTB data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1754O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final int LJJJI(Message message, boolean z) {
        int iIntValue;
        Integer num;
        if (message != null) {
            return LJJIZ(6);
        }
        int iLJJIZ = LJJIZ(7);
        ChatListStillServiceLogic chatListStillServiceLogicLJJIJIIJIL = LJJIJIIJIL();
        if (chatListStillServiceLogicLJJIJIIJIL != null && (num = chatListStillServiceLogicLJJIJIIJIL.d) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return iLJJIZ + iIntValue;
    }
}
