package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BGCellState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BgContentCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.BgContentCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceviewpicture.SimplifyOnceViewPictureCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceviewpicture.SimplifyOnceViewPictureCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceviewpicture.SimplifyOnceViewPictureState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MLn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571160MLn extends C571190MLq {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C571210MLs> f1707O;

    @Override // X.C571190MLq, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C571210MLs> LJIJ() {
        return this.f1707O;
    }

    @Override // X.C571190MLq, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MLm
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                SimplifyOnceViewPictureCellLogic simplifyOnceViewPictureCellLogic = new SimplifyOnceViewPictureCellLogic(this.LIZJ.f1707O);
                simplifyOnceViewPictureCellLogic.setClass(SimplifyOnceViewPictureState.class, SimplifyOnceViewPictureCellUI.class);
                ((ArrayList) this.LIZ).add(simplifyOnceViewPictureCellLogic);
                BgContentCellLogic bgContentCellLogic = new BgContentCellLogic(this.LIZJ.f1707O);
                bgContentCellLogic.setClass(BGCellState.class, BgContentCellUI.class);
                ((ArrayList) this.LIZ).add(bgContentCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571160MLn(InjectionAware injectionAware, C571210MLs data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1707O = new C1704980uMP<>(injectionAware, data, this);
    }
}
