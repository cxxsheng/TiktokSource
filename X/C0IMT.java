package X;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;

/* renamed from: X.0IMT, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IMT implements SurfaceHolder.Callback {
    public static final float b = PlayerSettingCenter.getSetSurfaceTimeoutWhenNotPlaying();
    public static final int c = PlayerSettingCenter.getSetSurfaceMinTimeoutWhenNotPlaying();
    public AsyncContext _async_context;
    public final WeakReference<TTVideoEngine> a;

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(surfaceHolder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public C0IMT(TTVideoEngine tTVideoEngine) {
        this.a = new WeakReference<>(tTVideoEngine);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("new surface callback:");
            sb.append(this);
            TTVideoEngineLog.d("TTVideoEngineSurfaceCallback", StringBuilderCache.release(sb));
        }
    }

    public final void LIZ(SurfaceHolder surfaceHolder) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("surfaceCreated, ");
            sb.append(surfaceHolder);
            TTVideoEngineLog.d("TTVideoEngineSurfaceCallback", StringBuilderCache.release(sb));
        }
        TTVideoEngine tTVideoEngine = this.a.get();
        if (tTVideoEngine != null) {
            ((C2378381Hwn) tTVideoEngine.getLogger()).LJLLL("surface created");
            Surface surface = surfaceHolder.getSurface();
            VideoSurface textureSurface = tTVideoEngine.getTextureSurface();
            if (textureSurface != null) {
                if (EngineGlobalConfig.getInstance().LJIIIIZZ > 0) {
                    textureSurface.setIntOption(9, 0);
                    textureSurface.updateRenderSurface(surface);
                } else {
                    textureSurface.setIntOption(9, 1);
                    textureSurface.updateRenderSurface(surface);
                    textureSurface.setIntOption(9, 0);
                }
                textureSurface.setIntOption(25, 1);
                TTVideoEngineLog.d("TTVideoEngineSurfaceCallback", "set texturerender force draw");
                return;
            }
            long intOption = C0ILX.LIZIZ;
            if (intOption == Long.MIN_VALUE) {
                intOption = tTVideoEngine.getIntOption(950);
            }
            tTVideoEngine.setSurfaceSync(surface, intOption, true);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("surfaceDestroyed, ");
            sb.append(surfaceHolder);
            TTVideoEngineLog.d("TTVideoEngineSurfaceCallback", StringBuilderCache.release(sb));
        }
        TTVideoEngine tTVideoEngine = this.a.get();
        if (tTVideoEngine != null) {
            ((C2378381Hwn) tTVideoEngine.getLogger()).LJLLL("surface destroyed");
            VideoSurface textureSurface = tTVideoEngine.getTextureSurface();
            if (textureSurface != null) {
                textureSurface.setIntOption(9, 1);
                textureSurface.updateRenderSurface(null);
                textureSurface.setIntOption(9, 0);
                return;
            }
            long intOption = C0ILX.LIZJ;
            if (intOption == Long.MIN_VALUE) {
                intOption = tTVideoEngine.getIntOption(950);
            }
            float f = b;
            if (f > 0.0f && tTVideoEngine.getPlaybackState() != 1) {
                if (f <= 1.0f) {
                    f *= intOption;
                }
                long j = (long) f;
                int i = c;
                if (j < i) {
                    j = i;
                }
                if (j <= intOption) {
                    intOption = j;
                }
            }
            tTVideoEngine.setSurfaceSync(null, intOption, true);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        VideoSurface textureSurface;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("surfaceChanged, ");
        sb.append(surfaceHolder);
        sb.append(", i:");
        sb.append(i);
        sb.append(",i1:");
        sb.append(i2);
        sb.append(", i2:");
        sb.append(i3);
        TTVideoEngineLog.d("TTVideoEngineSurfaceCallback", StringBuilderCache.release(sb));
        TTVideoEngine tTVideoEngine = this.a.get();
        if (tTVideoEngine != null && (textureSurface = tTVideoEngine.getTextureSurface()) != null) {
            textureSurface.setSurfaceDimensions(i2, i3);
        }
    }
}
