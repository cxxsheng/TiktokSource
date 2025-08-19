package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.util.SurfaceWrapper;
import com.ss.android.ugc.aweme.simkit.impl.player.TextureViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import t.TimonTransmit;

/* renamed from: X.13qm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class TextureViewSurfaceTextureListenerC20179313qm implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ boolean a = true;
    public final /* synthetic */ C0XK2 b;
    public final /* synthetic */ TextureViewHolder c;

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        SimRadar.keyScan("TextureViewHolder", "onDestroyed", surfaceTexture);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSurfaceTextureDestroyed:");
        sb.append(surfaceTexture);
        StringBuilderCache.release(sb);
        InterfaceC20177513qU interfaceC20177513qU = this.c.f;
        if (interfaceC20177513qU != null) {
            interfaceC20177513qU.onSurfaceDestroy();
        }
        if (!this.a) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onSurfaceTextureDestroyed: Surface:");
            sb2.append(this.c.e);
            sb2.append(", SurfaceTexture:");
            sb2.append(surfaceTexture);
            StringBuilderCache.release(sb2);
            this.c.e = null;
        }
        TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.13qo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.c.LJFF();
            }
        });
        return !this.a;
    }

    public TextureViewSurfaceTextureListenerC20179313qm(TextureViewHolder textureViewHolder, C0XK2 c0xk2) {
        this.c = textureViewHolder;
        this.b = c0xk2;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("width:");
        sb.append(i);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("height:");
        sb2.append(i2);
        SimRadar.keyScan("TextureViewHolder", "onAvailable", surfaceTexture, StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onSurfaceTextureAvailable:");
        sb3.append(surfaceTexture);
        StringBuilderCache.release(sb3);
        if (this.c.e == null) {
            if (PlayerSettingCenter.isSupportRefreshSurfaceForWrappedVideoView()) {
                this.c.e = new SurfaceWrapper(surfaceTexture, this.c);
            } else {
                this.c.e = new Surface(surfaceTexture);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onSurfaceTextureAvailable: Surface:");
            sb4.append(this.c.e);
            sb4.append(", SurfaceTexture:");
            sb4.append(surfaceTexture);
            StringBuilderCache.release(sb4);
        }
        if (this.a) {
            this.c.c = surfaceTexture;
        }
        InterfaceC20177513qU interfaceC20177513qU = this.c.f;
        if (interfaceC20177513qU != null) {
            interfaceC20177513qU.LIZ();
        }
    }
}
