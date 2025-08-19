package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.serviceidentityinfo.ServiceIdentityInfoCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.serviceidentityinfo.ServiceIdentityInfoCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.serviceidentityinfo.ServiceIdentityInfoState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MOM, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MOM extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MON> f1724O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final int LJJIJIIJI() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MON> LJIJ() {
        return this.f1724O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MOL
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ServiceIdentityInfoCellLogic serviceIdentityInfoCellLogic = new ServiceIdentityInfoCellLogic(this.LIZJ.f1724O);
                serviceIdentityInfoCellLogic.setClass(ServiceIdentityInfoState.class, ServiceIdentityInfoCellUI.class);
                ((ArrayList) this.LIZ).add(serviceIdentityInfoCellLogic);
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
    public C0MOM(InjectionAware injectionAware, C0MON data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1724O = new C1704980uMP<>(injectionAware, data, this);
    }
}
