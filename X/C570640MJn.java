package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.officialidentityinfo.OfficialIdentityInfoCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.officialidentityinfo.OfficialIdentityInfoCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.officialidentityinfo.OfficialIdentityInfoState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MJn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570640MJn extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MKB> f1685O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final int LJJIJIIJI() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MKB> LJIJ() {
        return this.f1685O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MJ9
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                OfficialIdentityInfoCellLogic officialIdentityInfoCellLogic = new OfficialIdentityInfoCellLogic(this.LIZJ.f1685O);
                officialIdentityInfoCellLogic.setClass(OfficialIdentityInfoState.class, OfficialIdentityInfoCellUI.class);
                ((ArrayList) this.LIZ).add(officialIdentityInfoCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1704110uL0();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new C0MYZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570640MJn(InjectionAware injectionAware, C0MKB data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1685O = new C1704980uMP<>(injectionAware, data, this);
    }
}
