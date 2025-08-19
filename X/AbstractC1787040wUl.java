package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.animax.base.AnimaXError;
import com.lynx.animax.player.IVideoPlayer;
import com.lynx.animax.player.NativePlayerCallback;
import com.lynx.animax.player.VideoAsset;
import com.lynx.animax.util.AnimaXLog;
import java.util.HashMap;
import t.TimonTransmit;

/* renamed from: X.0wUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1787040wUl implements IVideoPlayer {
    public VideoAsset a;
    public SurfaceTexture b;
    public Surface c;
    public float[] d;
    public long e;
    public boolean f;
    public int g;
    public boolean h;
    public boolean i;
    public final C1139530feO j;

    @Override // com.lynx.animax.player.IVideoPlayer
    public final float[] getTransformMatrix() {
        if (this.d == null) {
            this.d = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f};
        }
        SurfaceTexture surfaceTexture = this.b;
        if (surfaceTexture != null) {
            surfaceTexture.getTransformMatrix(this.d);
        }
        return this.d;
    }

    @Override // com.lynx.animax.player.IVideoPlayer
    public void destroy() {
        InterfaceC2338771Ga0 interfaceC2338771Ga0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy: ");
        sb.append(this);
        AnimaXLog.LIZIZ("AbsVideoPlayer", StringBuilderCache.release(sb));
        this.a = null;
        Surface surface = this.c;
        if (surface != null) {
            surface.release();
            this.c = null;
        }
        SurfaceTexture surfaceTexture = this.b;
        if (surfaceTexture != null) {
            TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(surfaceTexture, null);
            this.b.release();
            this.b = null;
        }
        this.e = 0L;
        if (this.g > 0 && (interfaceC2338771Ga0 = (InterfaceC2338771Ga0) this.j.LIZ.LIZ(InterfaceC2338771Ga0.class)) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[");
            sb2.append(getClass().getName());
            sb2.append("]: Error has occurred, mHasDrewOnce: ");
            sb2.append(this.h);
            sb2.append(", mHasDrewOnceAfterError: ");
            sb2.append(this.i);
            String strRelease = StringBuilderCache.release(sb2);
            AnimaXLog.LIZ("AbsVideoPlayer", strRelease);
            HashMap map = new HashMap();
            map.put("code", Integer.valueOf(AnimaXError.VIDEO_PLAYER_ERROR_HAS_OCCURRED.ordinal()));
            map.put("msg", strRelease);
            map.put("error_count", Integer.valueOf(this.g));
            interfaceC2338771Ga0.LIZIZ(new C1139470feI(map));
        }
    }

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Error(");
        sb.append(this.g);
        sb.append("): ");
        sb.append(str);
        AnimaXLog.LIZ("AbsVideoPlayer", StringBuilderCache.release(sb));
    }

    @Override // com.lynx.animax.player.IVideoPlayer
    public void attachAsset(VideoAsset videoAsset) {
        if (this.a != null) {
            AnimaXLog.LIZ("AbsVideoPlayer", "Attach asset more than once");
        } else if (videoAsset != null && videoAsset.LIZJ) {
            this.a = videoAsset;
        } else {
            AnimaXLog.LIZ("AbsVideoPlayer", "attachAsset error: asset isn't valid");
        }
    }

    public final void LIZIZ(String str) {
        this.g++;
        this.i = false;
        if (this.f) {
            LIZ(str);
            return;
        }
        this.f = true;
        LIZ(str);
        long j = this.e;
        if (0 != j) {
            NativePlayerCallback.LIZ(j, str);
        }
    }

    @Override // com.lynx.animax.player.IVideoPlayer
    public void setSurface(int i) {
        Surface surface = this.c;
        if (surface != null) {
            surface.release();
            this.c = null;
        }
        SurfaceTexture surfaceTexture = this.b;
        if (surfaceTexture != null) {
            TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(surfaceTexture, null);
            this.b.release();
            this.b = null;
        }
        this.b = new SurfaceTexture(i);
        this.c = new Surface(this.b);
    }

    public AbstractC1787040wUl(long j, C1139530feO c1139530feO) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create: ");
        sb.append(this);
        AnimaXLog.LIZIZ("AbsVideoPlayer", StringBuilderCache.release(sb));
        this.e = j;
        this.j = c1139530feO;
    }
}
