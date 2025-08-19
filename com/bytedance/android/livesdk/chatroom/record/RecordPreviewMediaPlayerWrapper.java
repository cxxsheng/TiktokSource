package com.bytedance.android.livesdk.chatroom.record;

import X.C0IMC;
import android.content.Context;
import android.media.ImageReader;
import android.net.Uri;
import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.ss.ttm.player.IMediaDataSource;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.MediaPlayerClient;
import com.ss.ttm.player.MediaTransport;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttm.player.TraitObject;
import java.io.FileDescriptor;
import java.util.Map;

/* loaded from: classes50.dex */
public class RecordPreviewMediaPlayerWrapper implements MediaPlayer {
    public MediaPlayerClient LIZ;

    @Override // com.ss.ttm.player.MediaPlayer
    public final /* synthetic */ void preDemux() {
        MediaPlayer.CC.$default$preDemux(this);
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void selectTrack(int i) {
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setDataSource(IMediaDataSource iMediaDataSource) {
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setDataSource(FileDescriptor fileDescriptor, long j, long j2) {
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final /* synthetic */ void setFloatOptionArray(int[] iArr, float[] fArr) {
        MediaPlayer.CC.$default$setFloatOptionArray(this, iArr, fArr);
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final /* synthetic */ void setIntOptionArray(int[] iArr, int[] iArr2) {
        MediaPlayer.CC.$default$setIntOptionArray(this, iArr, iArr2);
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final /* synthetic */ void setLongOptionArray(int[] iArr, long[] jArr) {
        MediaPlayer.CC.$default$setLongOptionArray(this, iArr, jArr);
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setMediaTransport(MediaTransport mediaTransport) {
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final /* synthetic */ void setOnImageAvailableListener(ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler) {
        MediaPlayer.CC.$default$setOnImageAvailableListener(this, onImageAvailableListener, handler);
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setOnSARChangedListener(MediaPlayer.onSARChangedListener onsarchangedlistener) {
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final /* synthetic */ void setStringOptionArray(int[] iArr, String[] strArr) {
        MediaPlayer.CC.$default$setStringOptionArray(this, iArr, strArr);
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final /* synthetic */ void setSurfaceTimeOut(Surface surface, int i) {
        MediaPlayer.CC.$default$setSurfaceTimeOut(this, surface, i);
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final /* synthetic */ void setTraitObject(int i, TraitObject traitObject) {
        MediaPlayer.CC.$default$setTraitObject(this, i, traitObject);
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final /* synthetic */ void setWindowClient(C0IMC c0imc) {
        MediaPlayer.CC.$default$setWindowClient(this, c0imc);
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void switchStream(int i, int i2) {
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void pause() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.pause();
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
    public final void start() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.start();
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void stop() {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.stop();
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
            mediaPlayerClient.getTrackInfo();
            return null;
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
    public final void deselectTrack(int i) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.deselectTrack(i);
        }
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
            mediaPlayerClient.getSelectedTrack(i);
            return 0;
        }
        return 0;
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
    public final void setSurface(Surface surface) {
        MediaPlayerClient mediaPlayerClient;
        if ((surface == null || surface.isValid()) && (mediaPlayerClient = this.LIZ) != null) {
            mediaPlayerClient.setSurface(surface);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setDataSource(String str) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setDataSource(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0094 A[Catch: all -> 0x00a0, TryCatch #0 {, blocks: (B:4:0x0016, B:9:0x0056, B:13:0x0083, B:14:0x0094, B:16:0x0098, B:17:0x009e, B:8:0x0045, B:11:0x005a, B:6:0x001c), top: B:22:0x0016, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0098 A[Catch: all -> 0x00a0, TryCatch #0 {, blocks: (B:4:0x0016, B:9:0x0056, B:13:0x0083, B:14:0x0094, B:16:0x0098, B:17:0x009e, B:8:0x0045, B:11:0x005a, B:6:0x001c), top: B:22:0x0016, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.ttm.player.MediaPlayer create(android.content.Context r10) {
        /*
            r7 = 2
            r6 = 0
            com.ss.ttm.player.TTPlayerConfiger.setValue(r7, r6)
            r4 = 1
            com.ss.ttm.player.TTPlayerConfiger.setValue(r4, r4)
            r0 = 11
            com.ss.ttm.player.TTPlayerConfiger.setValue(r0, r4)
            com.bytedance.android.livesdk.chatroom.record.RecordPreviewMediaPlayerWrapper r5 = new com.bytedance.android.livesdk.chatroom.record.RecordPreviewMediaPlayerWrapper
            r5.<init>()
            java.lang.Class<com.bytedance.android.livesdk.chatroom.record.RecordPreviewMediaPlayerWrapper> r9 = com.bytedance.android.livesdk.chatroom.record.RecordPreviewMediaPlayerWrapper.class
            monitor-enter(r9)
            boolean r0 = com.ss.ttm.player.TTPlayerConfiger.isOnTTPlayer()     // Catch: java.lang.Throwable -> La0
            if (r0 == 0) goto L94
            java.lang.String r0 = "com.ss.ttm.player.TTPlayerClient"
            java.lang.Class r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> L44
            java.lang.String r2 = "create"
            java.lang.Class[] r1 = new java.lang.Class[r7]     // Catch: java.lang.Throwable -> L44
            java.lang.Class<com.ss.ttm.player.MediaPlayer> r0 = com.ss.ttm.player.MediaPlayer.class
            r1[r6] = r0     // Catch: java.lang.Throwable -> L44
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            r1[r4] = r0     // Catch: java.lang.Throwable -> L44
            java.lang.reflect.Method r1 = r3.getDeclaredMethod(r2, r1)     // Catch: java.lang.Throwable -> L44
            r1.setAccessible(r4)     // Catch: java.lang.Throwable -> L44
            java.lang.Object[] r0 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L44
            r0[r6] = r5     // Catch: java.lang.Throwable -> L44
            r0[r4] = r10     // Catch: java.lang.Throwable -> L44
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r3, r0)     // Catch: java.lang.Throwable -> L44
            com.ss.ttm.player.MediaPlayerClient r0 = (com.ss.ttm.player.MediaPlayerClient) r0     // Catch: java.lang.Throwable -> L44
            r5.LIZ = r0     // Catch: java.lang.Throwable -> L44
            goto L56
        L44:
            r8 = move-exception
            java.lang.String r3 = "c.b.a.li.ch.rec.rec72"
            java.lang.String r2 = "c"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> La0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r8)     // Catch: java.lang.Throwable -> La0
            r8.toString()     // Catch: java.lang.Throwable -> La0
        L56:
            com.ss.ttm.player.MediaPlayerClient r0 = r5.LIZ     // Catch: java.lang.Throwable -> La0
            if (r0 != 0) goto L94
            java.lang.String r0 = "com.ss.ttmplayer.player.TTPlayerClient"
            java.lang.Class r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> L82
            java.lang.String r2 = "create"
            java.lang.Class[] r1 = new java.lang.Class[r7]     // Catch: java.lang.Throwable -> L82
            java.lang.Class<com.ss.ttm.player.MediaPlayer> r0 = com.ss.ttm.player.MediaPlayer.class
            r1[r6] = r0     // Catch: java.lang.Throwable -> L82
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            r1[r4] = r0     // Catch: java.lang.Throwable -> L82
            java.lang.reflect.Method r1 = r3.getDeclaredMethod(r2, r1)     // Catch: java.lang.Throwable -> L82
            r1.setAccessible(r4)     // Catch: java.lang.Throwable -> L82
            java.lang.Object[] r0 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L82
            r0[r6] = r5     // Catch: java.lang.Throwable -> L82
            r0[r4] = r10     // Catch: java.lang.Throwable -> L82
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r3, r0)     // Catch: java.lang.Throwable -> L82
            com.ss.ttm.player.MediaPlayerClient r0 = (com.ss.ttm.player.MediaPlayerClient) r0     // Catch: java.lang.Throwable -> L82
            r5.LIZ = r0     // Catch: java.lang.Throwable -> L82
            goto L94
        L82:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.ch.rec.rec72"
            java.lang.String r2 = "c"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> La0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> La0
            r4.toString()     // Catch: java.lang.Throwable -> La0
        L94:
            com.ss.ttm.player.MediaPlayerClient r0 = r5.LIZ     // Catch: java.lang.Throwable -> La0
            if (r0 != 0) goto L9e
            com.ss.ttm.player.OSPlayerClient r0 = com.ss.ttm.player.OSPlayerClient.create(r5, r10)     // Catch: java.lang.Throwable -> La0
            r5.LIZ = r0     // Catch: java.lang.Throwable -> La0
        L9e:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> La0
            return r5
        La0:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> La0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.record.RecordPreviewMediaPlayerWrapper.create(android.content.Context):com.ss.ttm.player.MediaPlayer");
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void rotateCamera(float f, float f2) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.rotateCamera(f, f2);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setCacheFile(String str, int i) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setCacheFile(str, i);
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
    public final void setStringOption(int i, String str) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setStringOption(i, str);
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
    public final void setDataSource(Context context, Uri uri) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setDataSource(context, uri);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final int setFloatOption(int i, float f) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setFloatOption(i, f);
            return 0;
        }
        return 0;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final long setLongOption(int i, long j) {
        if (this.LIZ != null) {
            return r0.setLongOption(i, j);
        }
        return -1L;
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void mouseEvent(int i, int i2, int i3) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.mouseEvent(i, i2, i3);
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
