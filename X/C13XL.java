package X;

import android.content.Context;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoInfoListener;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.13XL, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13XL extends TTVideoEngine {
    public final C2351261Gu9 a;
    public final C13XR b;
    public final C13XS c;
    public final C13XQ d;

    public final void LIZ(VideoEngineCallback videoEngineCallback) {
        this.a.LJFF(videoEngineCallback);
        if (videoEngineCallback instanceof C676730QZo) {
            ((C676730QZo) videoEngineCallback).d = this.a;
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void setVideoEngineCallback(VideoEngineCallback videoEngineCallback) {
        ((CopyOnWriteArrayList) this.a.a).clear();
        LIZ(videoEngineCallback);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void setVideoEngineInfoListener(VideoEngineInfoListener videoEngineInfoListener) {
        ((CopyOnWriteArrayList) this.b.a).clear();
        this.b.LJFF(videoEngineInfoListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void setVideoInfoListener(VideoInfoListener videoInfoListener) {
        ((CopyOnWriteArrayList) this.c.a).clear();
        this.c.LJFF(videoInfoListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public void setPlaybackParams(PlaybackParams playbackParams) {
        super.setPlaybackParams(playbackParams);
        if (playbackParams != null) {
            float speed = playbackParams.getSpeed();
            if (speed > 0.0f) {
                C13XQ c13xq = this.d;
                Float fValueOf = Float.valueOf(speed);
                c13xq.getClass();
                c13xq.LIZIZ(new C13T8(fValueOf));
            }
        }
    }

    public C13XL(Context context, int i, Map map) {
        super(context, i, map);
        C2351261Gu9 c2351261Gu9 = new C2351261Gu9();
        this.a = c2351261Gu9;
        C13XR c13xr = new C13XR();
        this.b = c13xr;
        C13XS c13xs = new C13XS();
        this.c = c13xs;
        this.d = new C13XQ();
        super.setVideoEngineCallback(c2351261Gu9);
        super.setVideoEngineInfoListener(c13xr);
        super.setVideoInfoListener(c13xs);
    }
}
