package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.AvatarContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentAndSireContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentBottomContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentLeftContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentTopContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharepicture.SharePictureCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharepicture.SharePictureCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharepicture.SharePictureState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharepicture.SharePictureContentCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MJX, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MJX extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MKE> f1669O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MKE> LJIJ() {
        return this.f1669O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new AbstractC1705730uNc() { // from class: X.0udu
            @Override // X.AbstractC1705730uNc
            public final void LIZ() {
                C1715870udy c1715870udy = new C1715870udy();
                c1715870udy.LIZ(ContentTopContainerUI.class);
                ((ArrayList) this.LIZ).add(c1715870udy);
                C1715850udw c1715850udw = new C1715850udw();
                c1715850udw.LIZ(ContentBottomContainerUI.class);
                ((ArrayList) this.LIZ).add(c1715850udw);
                C1715860udx c1715860udx = new C1715860udx();
                c1715860udx.LIZ(ContentLeftContainerUI.class);
                ((ArrayList) this.LIZ).add(c1715860udx);
                C1706090uOC c1706090uOC = new C1706090uOC();
                c1706090uOC.LIZ(ContentAndSireContainerUI.class);
                ((ArrayList) this.LIZ).add(c1706090uOC);
                C1715840udv c1715840udv = new C1715840udv();
                c1715840udv.LIZ(AvatarContainerUI.class);
                ((ArrayList) this.LIZ).add(c1715840udv);
                AbstractC1710600uVT<SharePictureContentCellUI> abstractC1710600uVT = new AbstractC1710600uVT<SharePictureContentCellUI>() { // from class: X.0ue0
                };
                abstractC1710600uVT.LIZ(SharePictureContentCellUI.class);
                ((ArrayList) this.LIZ).add(abstractC1710600uVT);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MJL
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                SharePictureCellLogic sharePictureCellLogic = new SharePictureCellLogic(this.LIZJ.f1669O);
                sharePictureCellLogic.setClass(SharePictureState.class, SharePictureCellUI.class);
                ((ArrayList) this.LIZ).add(sharePictureCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MJX(InjectionAware injectionAware, C0MKE data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1669O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final boolean zLJIIIIZZ = C1732790v5G.LJIIIIZZ(message);
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(message, baseContent, contextLJIILLIIL, zLJJJJJL) { // from class: X.0MJw
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return zLJIIIIZZ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                if (zLJIIIIZZ && super.LJFF()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                if (zLJIIIIZZ && (!(this instanceof C570260MIb))) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                if (zLJIIIIZZ && super.LJIL()) {
                    return true;
                }
                return false;
            }
        };
    }
}
