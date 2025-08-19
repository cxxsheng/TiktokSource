package X;

import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.newsystem.NewSystemCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.newsystem.NewSystemCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.newsystem.NewSystemState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MV7, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MV7 extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1766O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1766O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MV8
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                NewSystemCellLogic newSystemCellLogic = new NewSystemCellLogic(this.LIZJ.f1766O);
                newSystemCellLogic.setClass(NewSystemState.class, NewSystemCellUI.class);
                ((ArrayList) this.LIZ).add(newSystemCellLogic);
                TimeCellLogic timeCellLogic = new TimeCellLogic(this.LIZJ.f1766O);
                timeCellLogic.setClass(TimeState.class, TimeCellUI.class);
                ((ArrayList) this.LIZ).add(timeCellLogic);
                NoticeCellLogic noticeCellLogic = new NoticeCellLogic(this.LIZJ.f1766O);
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
    public final boolean LJJJJJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        View.OnLongClickListener onLongClickListener = this.E;
        if (onLongClickListener != null) {
            onLongClickListener.onLongClick(v);
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MV7(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1766O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final int LJJJI(Message message, boolean z) {
        int iIntValue;
        Integer num;
        if (message != null) {
            return LJJIZ(7);
        }
        int iLJJIZ = LJJIZ(8);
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
