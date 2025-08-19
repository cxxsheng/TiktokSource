package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupownerinvitepassword.GroupOwnerInvitePasswordCell;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupownerinvitepassword.GroupOwnerInvitePasswordCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupownerinvitepassword.GroupOwnerInvitePasswordContentCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupownerinvitepassword.GroupOwnerInvitePasswordState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573530MUq extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C573510MUo> f1761O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return z;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C573510MUo> LJIJ() {
        return this.f1761O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MUr
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                GroupOwnerInvitePasswordCell groupOwnerInvitePasswordCell = new GroupOwnerInvitePasswordCell(this.LIZJ.f1761O);
                groupOwnerInvitePasswordCell.setClass(GroupOwnerInvitePasswordState.class, GroupOwnerInvitePasswordCellUI.class);
                ((ArrayList) this.LIZ).add(groupOwnerInvitePasswordCell);
                WallpaperMaskCellLogic wallpaperMaskCellLogic = new WallpaperMaskCellLogic(this.LIZJ.f1761O);
                wallpaperMaskCellLogic.setClass(WallpaperMaskState.class, WallpaperMaskCellUI.class);
                ((ArrayList) this.LIZ).add(wallpaperMaskCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new AbstractC1705730uNc() { // from class: X.0uNn
            @Override // X.AbstractC1705730uNc
            public final void LIZ() {
                AbstractC1710600uVT<GroupOwnerInvitePasswordContentCellUI> abstractC1710600uVT = new AbstractC1710600uVT<GroupOwnerInvitePasswordContentCellUI>() { // from class: X.0uNo
                };
                abstractC1710600uVT.LIZ(GroupOwnerInvitePasswordContentCellUI.class);
                ((ArrayList) this.LIZ).add(abstractC1710600uVT);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573530MUq(InjectionAware injectionAware, C573510MUo data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1761O = new C1704980uMP<>(injectionAware, data, this);
    }
}
