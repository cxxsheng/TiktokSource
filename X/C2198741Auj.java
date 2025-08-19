package X;

import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.LyricViewType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Auj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198741Auj extends AbstractC2198771Aum {
    @Override // X.AbstractC2198771Aum
    public final AbstractC2198771Aum LIZLLL() {
        return new C2198741Auj(this.LIZIZ, this.LIZJ, this.LIZLLL);
    }

    @Override // X.AbstractC2198871Auw, X.InterfaceC2198881Aux
    public final boolean LIZJ(InterfaceC2198881Aux oldData) {
        Intrinsics.checkNotNullParameter(oldData, "oldData");
        if (!(oldData instanceof C2198741Auj)) {
            return false;
        }
        AbstractC2198771Aum abstractC2198771Aum = (AbstractC2198771Aum) oldData;
        if (this.LIZIZ != abstractC2198771Aum.LIZIZ || this.LIZJ != abstractC2198771Aum.LIZJ || this.LIZLLL != abstractC2198771Aum.LIZLLL) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2198741Auj(LyricViewType viewType, int i) {
        super(viewType, i, -1);
        Intrinsics.checkNotNullParameter(viewType, "viewType");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2198741Auj(LyricViewType viewType, int i, int i2) {
        super(viewType, i, i2);
        Intrinsics.checkNotNullParameter(viewType, "viewType");
    }
}
