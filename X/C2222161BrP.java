package X;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Message;
import android.service.wallpaper.WallpaperService;
import android.view.SurfaceHolder;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.livewallpaper.AmeLiveWallpaper;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.IOException;

/* renamed from: X.1BrP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2222161BrP extends WallpaperService.Engine {
    public final C2222151BrO LIZ;
    public final /* synthetic */ AmeLiveWallpaper LIZIZ;

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final Bundle onCommand(String str, int i, int i2, int i3, Bundle bundle, boolean z) {
        return null;
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onDestroy() {
        super.onDestroy();
        C2222151BrO c2222151BrO = this.LIZ;
        c2222151BrO.LJIIIIZZ = Boolean.FALSE;
        c2222151BrO.LJIIIZ = 0L;
        C1894850zIe c1894850zIe = c2222151BrO.LJII;
        if (c1894850zIe != null) {
            c1894850zIe.cancel();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2222161BrP(AmeLiveWallpaper ameLiveWallpaper) {
        super(ameLiveWallpaper);
        this.LIZIZ = ameLiveWallpaper;
        this.LIZ = new C2222151BrO(ameLiveWallpaper);
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onSurfaceDestroyed(SurfaceHolder surfaceHolder) {
        super.onSurfaceDestroyed(surfaceHolder);
        this.LIZ.LIZLLL();
        this.LIZIZ.d.remove(this);
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onSurfaceCreated(SurfaceHolder surfaceHolder) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        super.onSurfaceCreated(surfaceHolder);
        this.LIZIZ.LIZ(false);
        this.LIZIZ.LIZIZ(false);
        if (!FileHelper.LIZ(AmeLiveWallpaper.g)) {
            return;
        }
        C2222151BrO c2222151BrO = this.LIZ;
        String str = AmeLiveWallpaper.g;
        AmeLiveWallpaper ameLiveWallpaper = this.LIZIZ;
        c2222151BrO.LIZJ(surfaceHolder, str, ameLiveWallpaper.a, ameLiveWallpaper.b, ameLiveWallpaper.getApplicationContext());
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onVisibilityChanged(boolean z) throws IllegalStateException {
        super.onVisibilityChanged(z);
        C2222151BrO c2222151BrO = this.LIZ;
        MediaPlayer mediaPlayer = c2222151BrO.LIZJ;
        if (mediaPlayer != null) {
            if (z) {
                if (!mediaPlayer.isPlaying()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(c2222151BrO.LIZJ);
                }
            } else {
                if (!c2222151BrO.LIZJ.isPlaying()) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(c2222151BrO.LIZJ);
            }
        }
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onSurfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        C2222151BrO c2222151BrO = this.LIZ;
        c2222151BrO.LJ = surfaceHolder;
        RunnableC1785040wRX runnableC1785040wRX = c2222151BrO.LIZLLL;
        if (runnableC1785040wRX != null) {
            Message messageObtainMessage = runnableC1785040wRX.f.obtainMessage(10);
            messageObtainMessage.arg1 = i2;
            messageObtainMessage.arg2 = i3;
            runnableC1785040wRX.f.sendMessage(messageObtainMessage);
        }
    }
}
