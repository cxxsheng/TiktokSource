package X;

import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineInfos;

/* renamed from: X.13XR, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13XR extends C1678230tfG<VideoEngineInfoListener> implements VideoEngineInfoListener {
    @Override // com.ss.ttvideoengine.VideoEngineInfoListener
    public final void onVideoEngineInfos(final VideoEngineInfos videoEngineInfos) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13XT
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((VideoEngineInfoListener) obj).onVideoEngineInfos(videoEngineInfos);
            }
        });
    }
}
