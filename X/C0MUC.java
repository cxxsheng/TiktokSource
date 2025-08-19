package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.recall.RecallCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.recall.RecallCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MUC, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MUC extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1753O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1753O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MUE
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                RecallCellLogic recallCellLogic = new RecallCellLogic(this.LIZJ.f1753O);
                recallCellLogic.setClass(SystemState.class, RecallCellUI.class);
                ((ArrayList) this.LIZ).add(recallCellLogic);
                TimeCellLogic timeCellLogic = new TimeCellLogic(this.LIZJ.f1753O);
                timeCellLogic.setClass(TimeState.class, TimeCellUI.class);
                ((ArrayList) this.LIZ).add(timeCellLogic);
                NoticeCellLogic noticeCellLogic = new NoticeCellLogic(this.LIZJ.f1753O);
                noticeCellLogic.setClass(NoticeState.class, NoticeCellUI.class);
                ((ArrayList) this.LIZ).add(noticeCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1704110uL0();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIIJ() {
        C1754270vdu.LJFF().LJJIIJ();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final int LJJJ(CellInteract cellInteract) {
        if (cellInteract != null) {
            return 0;
        }
        return LJJIZ(2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MUC(InjectionAware injectionAware, C0MU0 data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1753O = new C1704980uMP<>(injectionAware, data, this);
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

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        C1754270vdu.LJFF().LJJIIJ();
        return super.LJJJJZI(message, baseContent);
    }
}
