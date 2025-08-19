package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupnotice.GroupNoticeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupnotice.GroupNoticeCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupnotice.GroupNoticeState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MXB, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MXB extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1786O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1786O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MXC
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                GroupNoticeCellLogic groupNoticeCellLogic = new GroupNoticeCellLogic(this.LIZJ.f1786O);
                groupNoticeCellLogic.setClass(GroupNoticeState.class, GroupNoticeCellUI.class);
                ((ArrayList) this.LIZ).add(groupNoticeCellLogic);
                NoticeCellLogic noticeCellLogic = new NoticeCellLogic(this.LIZJ.f1786O);
                noticeCellLogic.setClass(NoticeState.class, NoticeCellUI.class);
                ((ArrayList) this.LIZ).add(noticeCellLogic);
                TimeCellLogic timeCellLogic = new TimeCellLogic(this.LIZJ.f1786O);
                timeCellLogic.setClass(TimeState.class, TimeCellUI.class);
                ((ArrayList) this.LIZ).add(timeCellLogic);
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
    public C0MXB(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1786O = new C1704980uMP<>(injectionAware, data, this);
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
