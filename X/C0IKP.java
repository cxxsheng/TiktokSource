package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;

/* renamed from: X.0IKP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IKP implements InterfaceC469610IMy {
    public final WeakReference<TTVideoEngine> LIZ;

    @Override // X.InterfaceC469610IMy
    public final String LIZIZ() {
        TTVideoEngine tTVideoEngine = this.LIZ.get();
        if (tTVideoEngine == null) {
            return null;
        }
        return C0HKT.LIZ(tTVideoEngine.getAPIString());
    }

    @Override // X.InterfaceC469610IMy
    public final VideoModel LIZLLL() {
        TTVideoEngine tTVideoEngine = this.LIZ.get();
        if (tTVideoEngine == null) {
            return null;
        }
        return tTVideoEngine.getVideoModel();
    }

    @Override // X.InterfaceC469610IMy
    public final Context getContext() {
        TTVideoEngine tTVideoEngine = this.LIZ.get();
        if (tTVideoEngine == null) {
            return null;
        }
        return tTVideoEngine.getContext();
    }

    @Override // X.InterfaceC469610IMy
    public final String getId() {
        TTVideoEngine tTVideoEngine = this.LIZ.get();
        if (tTVideoEngine == null) {
            return null;
        }
        return tTVideoEngine.getHash();
    }

    public C0IKP(TTVideoEngine tTVideoEngine) {
        this.LIZ = new WeakReference<>(tTVideoEngine);
    }

    @Override // X.InterfaceC469610IMy
    public final void onLog(String str) {
        TTVideoEngineLog.i("EngineMDLFetcherListener", "fetcher cancelled");
        TTVideoEngine tTVideoEngine = this.LIZ.get();
        if (tTVideoEngine != null && tTVideoEngine.getLogger() != null) {
            ((C2378381Hwn) tTVideoEngine.getLogger()).LJJIJIIJI(str);
        }
    }

    @Override // X.InterfaceC469610IMy
    public final void onRetry(Error error) {
        TTVideoEngine tTVideoEngine = this.LIZ.get();
        if (error != null && tTVideoEngine != null && tTVideoEngine.getLogger() != null) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetcher should retry error ");
                sb.append(error.toString());
                TTVideoEngineLog.e("EngineMDLFetcherListener", StringBuilderCache.release(sb));
            }
            ((C2378381Hwn) tTVideoEngine.getLogger()).LJJJIL(tTVideoEngine.getPlayAPIVersion(), error);
        }
    }

    @Override // X.InterfaceC469610IMy
    public final void LIZ(Error error, String str) {
        IVideoEventLogger logger;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoEngine mdl fetch failed ");
            sb.append(error.toString());
            TTVideoEngineLog.i("EngineMDLFetcherListener", StringBuilderCache.release(sb));
        }
        TTVideoEngine tTVideoEngine = this.LIZ.get();
        if (tTVideoEngine != null && (logger = tTVideoEngine.getLogger()) != null) {
            ((C2378381Hwn) logger).LJJIJIIJIL(str, 0, error);
        }
    }

    @Override // X.InterfaceC469610IMy
    public final void LIZJ(VideoModel videoModel, String str, boolean z) {
        int i;
        TTVideoEngine tTVideoEngine = this.LIZ.get();
        if (tTVideoEngine == null) {
            return;
        }
        TTVideoEngineLog.i("EngineMDLFetcherListener", "fetch info success");
        IVideoEventLogger logger = tTVideoEngine.getLogger();
        if (logger != null) {
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            ((C2378381Hwn) logger).LJJIJIIJIL(str, i, null);
            if (z) {
                ((C2378381Hwn) logger).LJJIIJ(videoModel);
            }
        }
    }
}
