package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.liveadvancedannounce.LiveAdvancedAnnounceCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.liveadvancedannounce.LiveAdvancedAnnounceCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.liveadvancedannounce.LiveAdvancedAnnounceState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MTM, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MTM extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MTL> f1742O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MTL> LJIJ() {
        return this.f1742O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MTN
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                LiveAdvancedAnnounceCellLogic liveAdvancedAnnounceCellLogic = new LiveAdvancedAnnounceCellLogic(this.LIZJ.f1742O);
                liveAdvancedAnnounceCellLogic.setClass(LiveAdvancedAnnounceState.class, LiveAdvancedAnnounceCellUI.class);
                ((ArrayList) this.LIZ).add(liveAdvancedAnnounceCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MTM(InjectionAware injectionAware, C0MTL data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1742O = new C1704980uMP<>(injectionAware, data, this);
    }
}
