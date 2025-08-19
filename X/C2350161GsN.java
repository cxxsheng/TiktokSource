package X;

import android.content.Context;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttnet.TTNetInit;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImVideoPlayerSupportHardwareExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.utils.Error;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1GsN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2350161GsN implements SeekCompletionListener, VideoEngineListener {
    public TTVideoEngine a;
    public final List<InterfaceC2350171GsO> b;
    public int c;
    public int d;
    public final Context e;
    public boolean f;

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onRefreshSurface(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
        return VideoEngineListener.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
    }

    public final void LIZ() {
        boolean z;
        if (TTNetInit.getEffectiveConnectionType() <= 5) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isWeakNetWork ");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        if (z) {
            this.a.setIntOption(521, 1);
            this.a.setIntOption(503, 0);
            LIZIZ(0);
        }
        this.a.setIntOption(199, 1);
        this.a.setIntOption(100, 0);
        this.a.play();
        this.f = true;
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onCompletion(TTVideoEngine tTVideoEngine) {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC2350171GsO interfaceC2350171GsO = (InterfaceC2350171GsO) it.next();
            if (interfaceC2350171GsO != null) {
                interfaceC2350171GsO.LJ();
            }
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onError(Error error) {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC2350171GsO interfaceC2350171GsO = (InterfaceC2350171GsO) it.next();
            if (interfaceC2350171GsO != null) {
                interfaceC2350171GsO.onError(error);
            }
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepare(TTVideoEngine tTVideoEngine) {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC2350171GsO interfaceC2350171GsO = (InterfaceC2350171GsO) it.next();
            if (interfaceC2350171GsO != null) {
                interfaceC2350171GsO.LJFF();
            }
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepared(TTVideoEngine tTVideoEngine) {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC2350171GsO interfaceC2350171GsO = (InterfaceC2350171GsO) it.next();
            if (interfaceC2350171GsO != null) {
                interfaceC2350171GsO.LIZ();
            }
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onRenderStart(TTVideoEngine tTVideoEngine) {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC2350171GsO interfaceC2350171GsO = (InterfaceC2350171GsO) it.next();
            if (interfaceC2350171GsO != null) {
                interfaceC2350171GsO.LIZJ();
            }
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoStatusException(int i) {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC2350171GsO interfaceC2350171GsO = (InterfaceC2350171GsO) it.next();
            if (interfaceC2350171GsO != null) {
                interfaceC2350171GsO.onVideoStatusException(i);
            }
        }
    }

    public final void LIZIZ(int i) {
        Resolution resolution;
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine != null) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            resolution = Resolution.Standard;
                        } else {
                            resolution = Resolution.SuperHigh;
                        }
                    } else {
                        resolution = Resolution.High;
                    }
                } else {
                    resolution = Resolution.Standard;
                }
            } else {
                resolution = Resolution.L_Standard;
            }
            tTVideoEngine.configResolution(resolution);
        }
    }

    @Override // com.ss.ttvideoengine.SeekCompletionListener
    public final void onCompletion(boolean z) {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC2350171GsO interfaceC2350171GsO = (InterfaceC2350171GsO) it.next();
            if (interfaceC2350171GsO != null) {
                interfaceC2350171GsO.LIZIZ();
            }
        }
    }

    public C2350161GsN(Context context) {
        boolean z;
        if (context != null) {
            if (PlatformAbility.LIZIZ.getPerfOpt().LJJIL()) {
                this.e = context.getApplicationContext();
            } else {
                this.e = context;
            }
            TTVideoEngine tTVideoEngine = new TTVideoEngine(this.e.getApplicationContext(), 0);
            this.a = tTVideoEngine;
            tTVideoEngine.setIntOption(4, 1);
            this.a.setIntOption(0, 1);
            LIZIZ(3);
            if (TTNetInit.getEffectiveConnectionType() <= 5) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isWeakNetWork ");
            sb.append(z);
            IMLog.i(StringBuilderCache.release(sb));
            if (z) {
                this.a.setIntOption(521, 1);
                this.a.setIntOption(503, 0);
                LIZIZ(0);
            }
            if (((Boolean) ImVideoPlayerSupportHardwareExperiment.LIZ.getValue()).booleanValue()) {
                this.a.setIntOption(7, 1);
            }
            this.a.setListener(this);
            this.b = new ArrayList();
            return;
        }
        throw new RuntimeException("context can not be null!");
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC2350171GsO interfaceC2350171GsO = (InterfaceC2350171GsO) it.next();
            if (interfaceC2350171GsO != null) {
                interfaceC2350171GsO.LJII();
            }
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.d = 3;
                    }
                } else {
                    this.d = 2;
                }
            } else {
                this.d = 1;
            }
        } else {
            this.d = 0;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC2350171GsO interfaceC2350171GsO = (InterfaceC2350171GsO) it.next();
            if (interfaceC2350171GsO != null) {
                interfaceC2350171GsO.onLoadStateChanged(this.d);
            }
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.c = 3;
                    }
                } else {
                    this.c = 2;
                }
            } else {
                this.c = 1;
            }
        } else {
            this.c = 0;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC2350171GsO interfaceC2350171GsO = (InterfaceC2350171GsO) it.next();
            if (interfaceC2350171GsO != null) {
                interfaceC2350171GsO.LJI(this.c);
            }
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            InterfaceC2350171GsO interfaceC2350171GsO = (InterfaceC2350171GsO) it.next();
            if (interfaceC2350171GsO != null) {
                interfaceC2350171GsO.LIZLLL(i, i2);
            }
        }
    }
}
