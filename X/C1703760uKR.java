package X;

import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.redpacketfacetoface.RedPacketFaceToFaceCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.redpacketfacetoface.RedPacketFaceToFaceCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.redpacketfacetoface.RedPacketFaceToFaceState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uKR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703760uKR extends C1703610uKC {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C1703890uKe> f3674O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C1703890uKe> LJIJ() {
        return this.f3674O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uKQ
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                RedPacketFaceToFaceCellLogic redPacketFaceToFaceCellLogic = new RedPacketFaceToFaceCellLogic(this.LIZJ.f3674O);
                redPacketFaceToFaceCellLogic.setClass(RedPacketFaceToFaceState.class, RedPacketFaceToFaceCellUI.class);
                ((ArrayList) this.LIZ).add(redPacketFaceToFaceCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703760uKR(InjectionAware injectionAware, C1703890uKe data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f3674O = new C1704980uMP<>(injectionAware, data, this);
    }
}
