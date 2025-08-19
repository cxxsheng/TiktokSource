package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupmuteguide.GroupMuteGuideCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupmuteguide.GroupMuteGuideCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupmuteguide.GroupMuteGuideState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MWA, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MWA extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MTI> f1778O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MTI> LJIJ() {
        return this.f1778O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MWB
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                GroupMuteGuideCellLogic groupMuteGuideCellLogic = new GroupMuteGuideCellLogic(this.LIZJ.f1778O);
                groupMuteGuideCellLogic.setClass(GroupMuteGuideState.class, GroupMuteGuideCellUI.class);
                ((ArrayList) this.LIZ).add(groupMuteGuideCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1704110uL0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MWA(InjectionAware injectionAware, C0MTI splitData) {
        super(injectionAware, splitData);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(splitData, "splitData");
        this.f1778O = new C1704980uMP<>(injectionAware, splitData, this);
    }
}
