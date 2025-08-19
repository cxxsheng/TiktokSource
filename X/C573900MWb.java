package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.guidesticktopmsg.GuideStickTopMsgCell;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.guidesticktopmsg.GuideStickTopMsgCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.guidesticktopmsg.GuideStickTopMsgState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MWb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573900MWb extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MUR> f1780O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MUR> LJIJ() {
        return this.f1780O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MWc
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                GuideStickTopMsgCell guideStickTopMsgCell = new GuideStickTopMsgCell(this.LIZJ.f1780O);
                guideStickTopMsgCell.setClass(GuideStickTopMsgState.class, GuideStickTopMsgCellUI.class);
                ((ArrayList) this.LIZ).add(guideStickTopMsgCell);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new C574410MYa();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573900MWb(InjectionAware injectionAware, C0MUR data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1780O = new C1704980uMP<>(injectionAware, data, this);
    }
}
