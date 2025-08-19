package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupstrengthenguidancefirstinvite.GroupStrengthenGuidanceFirstInviteCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupstrengthenguidancefirstinvite.GroupStrengthenGuidanceFirstInviteCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupstrengthenguidancefirstinvite.GroupStrengthenGuidanceFirstInviteState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MXF, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MXF extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXE> f1787O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXE> LJIJ() {
        return this.f1787O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MXG
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                GroupStrengthenGuidanceFirstInviteCellLogic groupStrengthenGuidanceFirstInviteCellLogic = new GroupStrengthenGuidanceFirstInviteCellLogic(this.LIZJ.f1787O);
                groupStrengthenGuidanceFirstInviteCellLogic.setClass(GroupStrengthenGuidanceFirstInviteState.class, GroupStrengthenGuidanceFirstInviteCellUI.class);
                ((ArrayList) this.LIZ).add(groupStrengthenGuidanceFirstInviteCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1704110uL0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MXF(InjectionAware injectionAware, C0MXE data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1787O = new C1704980uMP<>(injectionAware, data, this);
    }
}
