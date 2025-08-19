package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharelongvideo.ShareLongVideoCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharelongvideo.ShareLongVideoCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharelongvideo.ShareLongVideoState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MUu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573570MUu extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MU7> f1763O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MU7> LJIJ() {
        return this.f1763O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MUv
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareLongVideoCellLogic shareLongVideoCellLogic = new ShareLongVideoCellLogic(this.LIZJ.f1763O);
                shareLongVideoCellLogic.setClass(ShareLongVideoState.class, ShareLongVideoCellUI.class);
                ((ArrayList) this.LIZ).add(shareLongVideoCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573570MUu(InjectionAware injectionAware, C0MU7 data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1763O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final boolean zLJIIIIZZ = C1732790v5G.LJIIIIZZ(message);
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(message, baseContent, contextLJIILLIIL, zLJJJJJL) { // from class: X.0MUw
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return zLJIIIIZZ;
            }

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
            public final boolean LJIL() {
                if (zLJIIIIZZ && super.LJIL()) {
                    return true;
                }
                return false;
            }
        };
    }
}
