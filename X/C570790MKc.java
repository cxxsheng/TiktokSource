package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.BigCardTitleCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.BigCardTitleState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.DeleteCardCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.DeleteCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.DeleteCardState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.GroupCreateTitleCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.groupcreate.GroupCreateContentCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.groupcreate.GroupCreateContentCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.bigcard.groupcreate.GroupCreateContentState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MKc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570790MKc extends AbstractC570800MKd {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MKV> f1695O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MKV> LJIJ() {
        return this.f1695O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final int LJJJIL() {
        return C0FDZ.LIZ(8);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final int LJJJJ() {
        return C0FDZ.LIZ(8);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1704110uL0().LIZJ(new C1705820uNl());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        C1704980uMP<C0MXR<? extends BaseContent>> param = LJIJ();
        Intrinsics.checkNotNullParameter(param, "param");
        return new C571900MOj(param).LIZJ(new AbstractC1705740uNd() { // from class: X.0MJ4
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                GroupCreateTitleCellLogic groupCreateTitleCellLogic = new GroupCreateTitleCellLogic(this.LIZJ.f1695O);
                groupCreateTitleCellLogic.setClass(BigCardTitleState.class, BigCardTitleCellUI.class);
                ((ArrayList) this.LIZ).add(groupCreateTitleCellLogic);
                GroupCreateContentCellLogic groupCreateContentCellLogic = new GroupCreateContentCellLogic(this.LIZJ.f1695O);
                groupCreateContentCellLogic.setClass(GroupCreateContentState.class, GroupCreateContentCellUI.class);
                ((ArrayList) this.LIZ).add(groupCreateContentCellLogic);
                DeleteCardCellLogic deleteCardCellLogic = new DeleteCardCellLogic(this.LIZJ.f1695O);
                deleteCardCellLogic.setClass(DeleteCardState.class, DeleteCardCellUI.class);
                ((ArrayList) this.LIZ).add(deleteCardCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570790MKc(InjectionAware injectionAware, C0MKV data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1695O = new C1704980uMP<>(injectionAware, data, this);
    }
}
