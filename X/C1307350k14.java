package X;

import com.ss.android.ugc.aweme.teen.albumfeed.ui.playcontrol.TeenAlbumPlayControlContext;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.viewholder.TeenAlbumFeedViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k14, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307350k14 extends AbstractC1307410k1A {
    @Override // X.AbstractC1307410k1A
    public final void LIZIZ() {
        if (!this.LIZIZ) {
            this.LIZ.LJFF(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1307350k14(TeenAlbumPlayControlContext playControlContext) {
        super(playControlContext);
        Intrinsics.checkNotNullParameter(playControlContext, "playControlContext");
    }

    @Override // X.AbstractC1307410k1A
    public final void LIZ(C1307460k1F event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i != 101) {
            if (i != 203) {
                if (i == 302) {
                    TeenAlbumPlayControlContext teenAlbumPlayControlContext = this.LIZ;
                    teenAlbumPlayControlContext.LIZ((AbstractC1307410k1A) teenAlbumPlayControlContext.LJI.getValue());
                    this.LIZ.LIZLLL();
                    return;
                }
                return;
            }
            TeenAlbumPlayControlContext teenAlbumPlayControlContext2 = this.LIZ;
            teenAlbumPlayControlContext2.LIZ(new C1307360k15(teenAlbumPlayControlContext2));
            this.LIZ.LIZLLL();
            return;
        }
        TeenAlbumFeedViewHolder teenAlbumFeedViewHolderLIZJ = this.LIZ.LIZJ();
        if (teenAlbumFeedViewHolderLIZJ != null) {
            teenAlbumFeedViewHolderLIZJ.A.LIZ();
            teenAlbumFeedViewHolderLIZJ.LJJIII();
        }
        TeenAlbumPlayControlContext teenAlbumPlayControlContext3 = this.LIZ;
        teenAlbumPlayControlContext3.LIZ((AbstractC1307410k1A) teenAlbumPlayControlContext3.LJII.getValue());
        this.LIZ.LIZLLL();
    }
}
