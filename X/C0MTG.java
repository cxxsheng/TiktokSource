package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupannouncement.GroupAnnouncementCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupannouncement.GroupAnnouncementCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupannouncement.GroupAnnouncementState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MTG, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MTG extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MTF> f1741O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MTF> LJIJ() {
        return this.f1741O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MTH
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                GroupAnnouncementCellLogic groupAnnouncementCellLogic = new GroupAnnouncementCellLogic(this.LIZJ.f1741O);
                groupAnnouncementCellLogic.setClass(GroupAnnouncementState.class, GroupAnnouncementCellUI.class);
                ((ArrayList) this.LIZ).add(groupAnnouncementCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MTG(InjectionAware injectionAware, C0MTF data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1741O = new C1704980uMP<>(injectionAware, data, this);
    }
}
