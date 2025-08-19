package X;

import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;

/* renamed from: X.0jjs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1296690jjs implements InterfaceC1296680jjr {
    public boolean LIZ = true;
    public final /* synthetic */ DetailActivity LIZIZ;

    public C1296690jjs(DetailActivity detailActivity) {
        this.LIZIZ = detailActivity;
    }

    public final void LIZ(int i) {
        if (i == 0) {
            boolean zIsPlaying = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
            this.LIZ = zIsPlaying;
            if (zIsPlaying) {
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                return;
            }
            return;
        }
        if (i == 1) {
            if (!this.LIZ) {
                return;
            }
            PhotosService.LIZIZ.LJJLIIIJILLIZJL("slide-reset", false);
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
            return;
        }
        if (i != 2) {
            return;
        }
        this.LIZIZ.M = "slide";
    }
}
