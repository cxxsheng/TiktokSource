package X;

import android.content.Context;
import android.media.ImageReader;
import android.net.Uri;
import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.ttm.player.IMediaDataSource;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.MediaPlayerClient;
import com.ss.ttm.player.MediaTransport;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttm.player.TTVersion;
import com.ss.ttm.player.TraitObject;
import java.io.FileDescriptor;
import java.util.Map;

/* renamed from: X.1IsU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2401191IsU implements MediaPlayer {
    public MediaPlayerClient LIZ;

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setCacheFile(String str, int i) {
    }

    static {
        TTVersion.LIZ();
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void preDemux() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.preDemux();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void prepare() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.prepare();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void prepareAsync() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.prepareAsync();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void prevClose() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.prevClose();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void release() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.release();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void releaseAsync() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.releaseAsync();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void reset() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.reset();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final int getCurrentPosition() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getCurrentPosition();
        }
        return 0;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final String getDataSource() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getDataSource();
        }
        return null;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final int getDuration() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getDuration();
        }
        return 0;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final int getPlayerType() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getType();
        }
        return 0;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final MediaPlayer.TrackInfo[] getTrackInfo() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getTrackInfo();
        }
        return null;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final int getVideoHeight() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getVideoHeight();
        }
        return 0;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final int getVideoType() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getVideoType();
        }
        return 0;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final int getVideoWidth() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getVideoWidth();
        }
        return 0;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final boolean isLooping() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.isLooping();
        }
        return false;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final boolean isMute() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.isMute();
        }
        return false;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final boolean isOSPlayer() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null && mediaPlayerClient.getType() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final boolean isPlaying() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.isPlaying();
        }
        return false;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void pause() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.pause();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2401191IsU.class.getSimpleName());
        sb.append('@');
        sb.append(Integer.toHexString(hashCode()));
        SimRadar.keyScan("TTMediaPlayer", "pause", StringBuilderCache.release(sb));
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void start() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.start();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2401191IsU.class.getSimpleName());
        sb.append('@');
        sb.append(Integer.toHexString(hashCode()));
        SimRadar.keyScan("TTMediaPlayer", "start", StringBuilderCache.release(sb));
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void stop() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.stop();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2401191IsU.class.getSimpleName());
        sb.append('@');
        sb.append(Integer.toHexString(hashCode()));
        SimRadar.keyScan("TTMediaPlayer", "stop", StringBuilderCache.release(sb));
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void seekTo(int i) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.seekTo(i);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setDisplay(SurfaceHolder surfaceHolder) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setDisplay(surfaceHolder);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setIsMute(boolean z) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setIsMute(z);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setLooping(boolean z) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setLooping(z);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setMediaTransport(MediaTransport mediaTransport) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setMediaTransport(mediaTransport);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setOnBufferingUpdateListener(MediaPlayer.OnBufferingUpdateListener onBufferingUpdateListener) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnBufferingUpdateListener(onBufferingUpdateListener);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnCompletionListener(onCompletionListener);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setOnErrorListener(MediaPlayer.OnErrorListener onErrorListener) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnErrorListener(onErrorListener);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setOnExternInfoListener(MediaPlayer.OnExternInfoListener onExternInfoListener) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnExternInfoListener(onExternInfoListener);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setOnInfoListener(MediaPlayer.OnInfoListener onInfoListener) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnInfoListener(onInfoListener);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setOnLogListener(MediaPlayer.OnLogListener onLogListener) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnLogListener(onLogListener);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setOnPreparedListener(MediaPlayer.OnPreparedListener onPreparedListener) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnPreparedListener(onPreparedListener);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setOnSARChangedListener(MediaPlayer.onSARChangedListener onsarchangedlistener) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnSARChangedListener(onsarchangedlistener);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setOnSeekCompleteListener(MediaPlayer.OnSeekCompleteListener onSeekCompleteListener) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnSeekCompleteListener(onSeekCompleteListener);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setOnVideoSizeChangedListener(MediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setOnVideoSizeChangedListener(onVideoSizeChangedListener);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setPanoVideoControlModel(int i) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setPanoVideoControlModel(i);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setPlaybackParams(PlaybackParams playbackParams) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setPlaybackParams(playbackParams);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setScreenOnWhilePlaying(boolean z) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setScreenOnWhilePlaying(z);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void takeScreenshot(MediaPlayer.OnScreenshotListener onScreenshotListener) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.takeScreenshot(onScreenshotListener);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final int getSelectedTrack(int i) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getSelectedTrack(i);
        }
        return -1;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final String getStringOption(int i) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getStringOption(i);
        }
        return null;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void selectTrack(int i) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null && i == 0) {
            mediaPlayerClient.setIntOption(261, 0);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setSurface(Surface surface) {
        MediaPlayerClient mediaPlayerClient;
        if (surface != null && surface.isValid() && (mediaPlayerClient = this.LIZ) != null) {
            mediaPlayerClient.setSurface(surface);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setWindowClient(C0IMC c0imc) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient == null) {
            return;
        }
        mediaPlayerClient.setWindowClient(c0imc);
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void deselectTrack(int i) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            if (i == 0) {
                mediaPlayerClient.setIntOption(261, 1);
            } else {
                mediaPlayerClient.setIntOption(65, i << 8);
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setDataSource(IMediaDataSource iMediaDataSource) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setDataSource(iMediaDataSource);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066 A[Catch: all -> 0x0072, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0013, B:19:0x005b, B:23:0x0066, B:27:0x006e, B:16:0x0044, B:18:0x0058, B:8:0x0030, B:10:0x0036, B:12:0x003c), top: B:33:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final synchronized X.C2401191IsU LIZ(android.content.Context r12) {
        /*
            java.lang.Class<X.1IsU> r11 = X.C2401191IsU.class
            monitor-enter(r11)
            X.1IsU r8 = new X.1IsU     // Catch: java.lang.Throwable -> L72
            r8.<init>()     // Catch: java.lang.Throwable -> L72
            boolean r0 = com.ss.ttm.player.TTPlayerConfiger.isPrintInfo()     // Catch: java.lang.Throwable -> L72
            r10 = 1
            r9 = 7
            r7 = 11
            r6 = 0
            if (r0 == 0) goto L2f
            com.ss.ttm.player.TTPlayerConfiger.getValue(r10, r6)     // Catch: java.lang.Throwable -> L72
            r0 = 2
            com.ss.ttm.player.TTPlayerConfiger.getValue(r0, r6)     // Catch: java.lang.Throwable -> L72
            com.ss.ttm.player.TTPlayerConfiger.getValue(r9, r6)     // Catch: java.lang.Throwable -> L72
            X.C444140HMz.LIZJ()     // Catch: java.lang.Throwable -> L72
            r0 = 10
            com.ss.ttm.player.TTPlayerConfiger.getValue(r0, r6)     // Catch: java.lang.Throwable -> L72
            com.ss.ttm.player.TTPlayerConfiger.getValue(r7, r6)     // Catch: java.lang.Throwable -> L72
            java.lang.String r1 = "not find version info"
            r0 = 15
            com.ss.ttm.player.TTPlayerConfiger.getValue(r0, r1)     // Catch: java.lang.Throwable -> L72
        L2f:
            r5 = 0
            boolean r0 = com.ss.ttm.player.TTPlayerConfiger.isOnTTPlayer()     // Catch: java.lang.Throwable -> L43
            if (r0 != 0) goto L3c
            boolean r0 = com.ss.ttm.player.TTPlayerConfiger.getValue(r7, r6)     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L5b
        L3c:
            com.ss.ttm.player.TTPlayerClient r0 = com.ss.ttm.player.TTPlayerClient.create(r8, r12, r5, r5)     // Catch: java.lang.Throwable -> L43
            if (r0 != 0) goto L6e
            goto L5b
        L43:
            r4 = move-exception
            java.lang.String r3 = "c.s.ttm2.pl.ttm4"
            java.lang.String r2 = "c"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L72
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L72
            boolean r0 = com.ss.ttm.player.TTPlayerConfiger.getValue(r9, r6)     // Catch: java.lang.Throwable -> L72
            if (r0 != 0) goto L5b
            com.ss.ttm.player.TTPlayerConfiger.setValue(r9, r10)     // Catch: java.lang.Throwable -> L72
        L5b:
            com.ss.ttm.player.TTPlayerConfiger.isPrintInfo()     // Catch: java.lang.Throwable -> L72
            boolean r0 = com.ss.ttm.player.TTPlayerConfiger.getValue(r7, r6)     // Catch: java.lang.Throwable -> L72
            if (r0 == 0) goto L66
            monitor-exit(r11)
            return r5
        L66:
            com.ss.ttm.player.OSPlayerClient r0 = com.ss.ttm.player.OSPlayerClient.create(r8, r12)     // Catch: java.lang.Throwable -> L72
            if (r0 != 0) goto L6e
            monitor-exit(r11)
            return r5
        L6e:
            r8.LIZ = r0     // Catch: java.lang.Throwable -> L72
            monitor-exit(r11)
            return r8
        L72:
            r0 = move-exception
            monitor-exit(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2401191IsU.LIZ(android.content.Context):X.1IsU");
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setDataSource(String str) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setDataSource(str);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void rotateCamera(float f, float f2) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.rotateCamera(f, f2);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setDataSource(Context context, Uri uri) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setDataSource(context, uri);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setFloatOptionArray(int[] iArr, float[] fArr) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setFloatOptionArray(iArr, fArr);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setIntOption(int i, int i2) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setIntOption(i, i2);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setIntOptionArray(int[] iArr, int[] iArr2) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setIntOptionArray(iArr, iArr2);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setLongOptionArray(int[] iArr, long[] jArr) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setLongOptionArray(iArr, jArr);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setStringOption(int i, String str) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setStringOption(i, str);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setStringOptionArray(int[] iArr, String[] strArr) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setStringOptionArray(iArr, strArr);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setTraitObject(int i, TraitObject traitObject) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setTraitObject(i, traitObject);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setVolume(float f, float f2) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setVolume(f, f2);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setWakeMode(Context context, int i) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setWakeMode(context, i);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void switchStream(int i, int i2) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.switchStream(i, i2);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final float getFloatOption(int i, float f) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getFloatOption(i, f);
        }
        return f;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final int getIntOption(int i, int i2) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getIntOption(i, i2);
        }
        return i2;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final long getLongOption(int i, long j) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.getLongOption(i, j);
        }
        return j;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final int setFloatOption(int i, float f) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            return mediaPlayerClient.setFloatOption(i, f);
        }
        return -1;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final long setLongOption(int i, long j) {
        if (this.LIZ != null) {
            return r0.setLongOption(i, j);
        }
        return -1L;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setOnImageAvailableListener(ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler) {
        if (this.LIZ == null) {
            throw new NullPointerException("setOnImageAvailableListener");
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setSurfaceTimeOut(Surface surface, int i) {
        MediaPlayerClient mediaPlayerClient;
        if (surface != null && surface.isValid() && (mediaPlayerClient = this.LIZ) != null) {
            mediaPlayerClient.setSurfaceTimeOut(surface, i);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void mouseEvent(int i, int i2, int i3) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.mouseEvent(i, i2, i3);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setDataSource(FileDescriptor fileDescriptor, long j, long j2) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setDataSource(fileDescriptor, j, j2);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setDataSource(Context context, Uri uri, Map<String, String> map) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setDataSource(context, uri, map);
        }
    }
}
