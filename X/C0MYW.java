package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.p025default.DefaultCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.p025default.DefaultCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.p025default.DefaultState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MYW, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MYW extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C574430MYc> f1794O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C574430MYc> LJIJ() {
        return this.f1794O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MYX
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                DefaultCellLogic defaultCellLogic = new DefaultCellLogic(this.LIZJ.f1794O);
                defaultCellLogic.setClass(DefaultState.class, DefaultCellUI.class);
                ((ArrayList) this.LIZ).add(defaultCellLogic);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new C0MYY(message);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MYW(InjectionAware injectionAware, C574430MYc data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1794O = new C1704980uMP<>(injectionAware, data, this);
    }
}
