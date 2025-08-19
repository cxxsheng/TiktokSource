package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.format.cell.content.root.formatavatarguide.FormatAvatarGuideCellLogic;
import com.ss.android.ugc.aweme.im.format.cell.content.root.formatavatarguide.FormatAvatarGuideCellUI;
import com.ss.android.ugc.aweme.im.format.cell.content.root.formatavatarguide.FormatAvatarGuideState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mgr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579180Mgr extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C579170Mgq> f1809O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJII() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C579170Mgq> LJIJ() {
        return this.f1809O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0Mgs
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                FormatAvatarGuideCellLogic formatAvatarGuideCellLogic = new FormatAvatarGuideCellLogic(this.LIZJ.f1809O);
                formatAvatarGuideCellLogic.setClass(FormatAvatarGuideState.class, FormatAvatarGuideCellUI.class);
                ((ArrayList) this.LIZ).add(formatAvatarGuideCellLogic);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new C0MYZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C579180Mgr(InjectionAware injectionAware, C579170Mgq data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1809O = new C1704980uMP<>(injectionAware, data, this);
    }
}
