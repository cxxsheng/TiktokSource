package X;

import com.bytedance.android.ec.model.response.ECCommentVideo;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoView;

/* renamed from: X.15U7, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15U7 extends C15UE {
    public int LIZIZ;
    public ECCommentVideo LIZJ;
    public ECVideoView LIZLLL;
    public ECVideoPlayerView LJ;

    @Override // com.bytedance.android.ec.model.GalleryMediaModel, com.bytedance.android.ec.model.GalleryModel
    public final int getType() {
        return this.LIZIZ;
    }

    public C15U7() {
        super(0);
        this.LIZIZ = 3;
    }

    @Override // com.bytedance.android.ec.model.GalleryMediaModel, com.bytedance.android.ec.model.GalleryModel
    public final void setType(int i) {
        this.LIZIZ = i;
    }
}
