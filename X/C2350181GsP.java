package X;

import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GsP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2350181GsP implements InterfaceC2312071FVi {
    public final TTVideoEngine LIZ;
    public InterfaceC2308531FHs LIZIZ;
    public boolean LIZJ;

    @Override // X.InterfaceC2312071FVi
    public final boolean isPrepared() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2312071FVi
    public final void LIZIZ() {
        this.LIZ.setLooping(true);
    }

    @Override // X.InterfaceC2312071FVi
    public final int LIZJ() {
        return this.LIZ.getWatchedDuration();
    }

    @Override // X.InterfaceC2312071FVi
    public final int getVideoHeight() {
        return this.LIZ.getVideoHeight();
    }

    @Override // X.InterfaceC2312071FVi
    public final int getVideoWidth() {
        return this.LIZ.getVideoWidth();
    }

    @Override // X.InterfaceC2312071FVi
    public final void release() {
        this.LIZ.release();
    }

    @Override // X.InterfaceC2312071FVi
    public final boolean isPlaying() {
        if (this.LIZ.getPlaybackState() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2312071FVi
    public final void pause() {
        this.LIZ.pause();
        InterfaceC2308531FHs interfaceC2308531FHs = this.LIZIZ;
        if (interfaceC2308531FHs != null) {
            interfaceC2308531FHs.onStop();
        }
    }

    @Override // X.InterfaceC2312071FVi
    public final void stop() {
        this.LIZ.stop();
        this.LIZJ = false;
        InterfaceC2308531FHs interfaceC2308531FHs = this.LIZIZ;
        if (interfaceC2308531FHs != null) {
            interfaceC2308531FHs.onStop();
        }
    }

    @Override // X.InterfaceC2312071FVi
    public final void LIZLLL() {
        if (!this.LIZJ) {
            this.LIZ.prepare();
            this.LIZJ = true;
        }
        this.LIZ.seekTo(0, null);
    }

    @Override // X.InterfaceC2312071FVi
    public final void play() {
        if (!this.LIZJ) {
            this.LIZ.prepare();
            this.LIZJ = true;
        }
        this.LIZ.play();
        InterfaceC2308531FHs interfaceC2308531FHs = this.LIZIZ;
        if (interfaceC2308531FHs != null) {
            interfaceC2308531FHs.onStart();
        }
    }

    @Override // X.InterfaceC2312071FVi
    public final void LJ(C2312051FVg listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ = listener;
    }

    @Override // X.InterfaceC2312071FVi
    public final void LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ.setLocalURL(uri.toString());
    }

    @Override // X.InterfaceC2312071FVi
    public final void setSurface(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.LIZ.setSurface(surface);
    }

    public C2350181GsP(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TTVideoEngine tTVideoEngine = new TTVideoEngine(context.getApplicationContext(), 0);
        this.LIZ = tTVideoEngine;
        tTVideoEngine.setVideoEngineCallback(new C0QYM() { // from class: X.1FHt
            @Override // X.C0QYM, com.ss.ttvideoengine.VideoEngineCallback
            public final void onCompletion(TTVideoEngine tTVideoEngine2) {
                InterfaceC2308531FHs interfaceC2308531FHs = this.a.LIZIZ;
                if (interfaceC2308531FHs != null) {
                    interfaceC2308531FHs.onCompletion();
                }
            }

            @Override // X.C0QYM, com.ss.ttvideoengine.VideoEngineCallback
            public final void onError(Error error) {
                InterfaceC2308531FHs interfaceC2308531FHs = this.a.LIZIZ;
                if (interfaceC2308531FHs != null) {
                    interfaceC2308531FHs.onError();
                }
            }

            @Override // X.C0QYM, com.ss.ttvideoengine.VideoEngineCallback
            public final void onPrepared(TTVideoEngine tTVideoEngine2) {
                C2350181GsP c2350181GsP = this.a;
                InterfaceC2308531FHs interfaceC2308531FHs = c2350181GsP.LIZIZ;
                if (interfaceC2308531FHs != null) {
                    interfaceC2308531FHs.LIZ(c2350181GsP);
                }
            }

            @Override // X.C0QYM, com.ss.ttvideoengine.VideoEngineCallback
            public final void onRenderStart(TTVideoEngine tTVideoEngine2) {
                InterfaceC2308531FHs interfaceC2308531FHs = this.a.LIZIZ;
                if (interfaceC2308531FHs != null) {
                    interfaceC2308531FHs.onRenderStart();
                }
            }

            @Override // X.C0QYM, com.ss.ttvideoengine.VideoEngineCallback
            public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine2, int i, int i2) {
                C2350181GsP c2350181GsP = this.a;
                InterfaceC2308531FHs interfaceC2308531FHs = c2350181GsP.LIZIZ;
                if (interfaceC2308531FHs != null) {
                    interfaceC2308531FHs.LIZIZ(c2350181GsP);
                }
            }
        });
    }
}
