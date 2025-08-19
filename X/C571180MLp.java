package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BGCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BgContentCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BgContentCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceviewvideo.SimplifyOnceViewVideoCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceviewvideo.SimplifyOnceViewVideoCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceviewvideo.SimplifyOnceViewVideoState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MLp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571180MLp extends C571190MLq {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C571220MLt> f1708O;

    @Override // X.C571190MLq, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C571220MLt> LJIJ() {
        return this.f1708O;
    }

    @Override // X.C571190MLq, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MLo
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                SimplifyOnceViewVideoCellLogic simplifyOnceViewVideoCellLogic = new SimplifyOnceViewVideoCellLogic(this.LIZJ.f1708O);
                simplifyOnceViewVideoCellLogic.setClass(SimplifyOnceViewVideoState.class, SimplifyOnceViewVideoCellUI.class);
                ((ArrayList) this.LIZ).add(simplifyOnceViewVideoCellLogic);
                BgContentCellLogic bgContentCellLogic = new BgContentCellLogic(this.LIZJ.f1708O);
                bgContentCellLogic.setClass(BGCellState.class, BgContentCellUI.class);
                ((ArrayList) this.LIZ).add(bgContentCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571180MLp(InjectionAware injectionAware, C571220MLt data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1708O = new C1704980uMP<>(injectionAware, data, this);
    }
}
