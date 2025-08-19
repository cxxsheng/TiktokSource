package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commandshare.CommandShareCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commandshare.CommandShareCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commandshare.CommandShareState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MJm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570630MJm extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MK4> f1684O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final int LJJIJIIJI() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MK4> LJIJ() {
        return this.f1684O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MJ7
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                CommandShareCellLogic commandShareCellLogic = new CommandShareCellLogic(this.LIZJ.f1684O);
                commandShareCellLogic.setClass(CommandShareState.class, CommandShareCellUI.class);
                ((ArrayList) this.LIZ).add(commandShareCellLogic);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        return super.provideHandler(message, baseContent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570630MJm(InjectionAware injectionAware, C0MK4 data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1684O = new C1704980uMP<>(injectionAware, data, this);
    }
}
