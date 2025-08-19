package X;

import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.model.VideoModel;

/* renamed from: X.13XS, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13XS extends C1678230tfG<VideoInfoListener> implements VideoInfoListener {
    @Override // com.ss.ttvideoengine.VideoInfoListener
    public final boolean onFetchedVideoInfo(final VideoModel videoModel) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13XU
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoInfoListener) obj).onFetchedVideoInfo(videoModel);
            }
        });
        return false;
    }
}
