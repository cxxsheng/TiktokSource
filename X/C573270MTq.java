package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareemojiresource.ShareEmojiResourceCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareemojiresource.ShareEmojiResourceCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareemojiresource.ShareEmojiResourceState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MTq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573270MTq extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C573260MTp> f1749O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C573260MTp> LJIJ() {
        return this.f1749O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MTr
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareEmojiResourceCellLogic shareEmojiResourceCellLogic = new ShareEmojiResourceCellLogic(this.LIZJ.f1749O);
                shareEmojiResourceCellLogic.setClass(ShareEmojiResourceState.class, ShareEmojiResourceCellUI.class);
                ((ArrayList) this.LIZ).add(shareEmojiResourceCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573270MTq(InjectionAware injectionAware, C573260MTp data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1749O = new C1704980uMP<>(injectionAware, data, this);
    }
}
