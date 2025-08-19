package X;

import com.ss.android.ugc.aweme.teen.albumfeed.ui.playcontrol.TeenAlbumPlayControlContext;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.viewholder.TeenAlbumFeedViewHolder;
import com.ss.android.ugc.aweme.teen.albumfeed.viewmodel.TeenAlbumActivityVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k15, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307360k15 extends AbstractC1307410k1A {
    @Override // X.AbstractC1307410k1A
    public final void LIZIZ() {
        this.LIZ.LJFF(true);
        this.LIZ.LJI(null, "video_play_completed");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1307360k15(TeenAlbumPlayControlContext playControlContext) {
        super(playControlContext);
        Intrinsics.checkNotNullParameter(playControlContext, "playControlContext");
    }

    @Override // X.AbstractC1307410k1A
    public final void LIZ(C1307460k1F event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 101) {
            TeenAlbumPlayControlContext teenAlbumPlayControlContext = this.LIZ;
            teenAlbumPlayControlContext.LIZ((AbstractC1307410k1A) teenAlbumPlayControlContext.LJII.getValue());
            this.LIZ.LIZLLL();
            TeenAlbumFeedViewHolder teenAlbumFeedViewHolderLIZJ = this.LIZ.LIZJ();
            if (teenAlbumFeedViewHolderLIZJ != null) {
                TeenAlbumActivityVM teenAlbumActivityVMLJJIIJ = teenAlbumFeedViewHolderLIZJ.LJJIIJ();
                if (teenAlbumActivityVMLJJIIJ != null) {
                    teenAlbumActivityVMLJJIIJ.h = false;
                }
                teenAlbumFeedViewHolderLIZJ.A.resume();
                C1318760kJT c1318760kJT = teenAlbumFeedViewHolderLIZJ.z;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(Boolean.TRUE, "view_pager_scroll_end");
                }
            }
        }
    }
}
