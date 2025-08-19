package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.fansgroupguideaftercreate.FansGroupGuideAfterCreateCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.fansgroupguideaftercreate.FansGroupGuideAfterCreateCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.fansgroupguideaftercreate.FansGroupGuideAfterCreateState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MUs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573550MUs extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C573520MUp> f1762O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C573520MUp> LJIJ() {
        return this.f1762O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MUt
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                FansGroupGuideAfterCreateCellLogic fansGroupGuideAfterCreateCellLogic = new FansGroupGuideAfterCreateCellLogic(this.LIZJ.f1762O);
                fansGroupGuideAfterCreateCellLogic.setClass(FansGroupGuideAfterCreateState.class, FansGroupGuideAfterCreateCellUI.class);
                ((ArrayList) this.LIZ).add(fansGroupGuideAfterCreateCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1704110uL0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573550MUs(InjectionAware injectionAware, C573520MUp data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1762O = new C1704980uMP<>(injectionAware, data, this);
    }
}
