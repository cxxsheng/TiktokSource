package X;

import android.content.Context;
import android.media.ImageReader;
import android.net.Uri;
import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttm.player.AudioProcessor;
import com.ss.ttm.player.IMediaDataSource;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.MediaPlayerClient;
import com.ss.ttm.player.MediaTransport;
import com.ss.ttm.player.OSPlayerClient;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttm.player.TraitObject;
import com.ss.videoarch.liveplayer.log.MyLog;
import java.io.FileDescriptor;
import java.lang.reflect.Method;
import java.util.Map;

/* renamed from: X.1IsT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2401181IsT implements MediaPlayer {
    public MediaPlayerClient LIZ;
    public final String LIZIZ = C2401181IsT.class.getSimpleName();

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
    public final /* synthetic */ void setOnImageAvailableListener(ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler) {
        MediaPlayer.CC.$default$setOnImageAvailableListener(this, onImageAvailableListener, handler);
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
        if (mediaPlayerClient != null && !(mediaPlayerClient instanceof OSPlayerClient)) {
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
    public final void setSurface(Surface surface) {
        if (this.LIZ != null) {
            if (surface != null && !surface.isValid()) {
                return;
            }
            this.LIZ.setSurface(surface);
        }
    }

    public final void LIZIZ(Object obj) {
        if (this.LIZ != null) {
            try {
                Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttm.player.FrameMetadataListener");
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                    Method method = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttm.player.TTPlayerClient").getMethod("setFrameMetadataListener", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                    method.setAccessible(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[]{obj});
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.vid8.liv16.pl.MediaPlayerWrapper", "setFrameMetadataListener", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public final void LIZJ(Object obj) {
        if (this.LIZ != null) {
            try {
                Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttm.player.StrategyParamsTransport");
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                    Method method = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttm.player.TTPlayerClient").getMethod("setStrategyParamsTransport", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                    method.setAccessible(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[]{obj});
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.vid8.liv16.pl.MediaPlayerWrapper", "setStrategyParamsTransport", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer
    public final void setDataSource(String str) {
        MediaPlayerClient mediaPlayerClient = this.LIZ;
        if (mediaPlayerClient != null) {
            mediaPlayerClient.setDataSource(str);
        }
    }

    public final void LIZ(AudioProcessor audioProcessor) {
        if (this.LIZ == null) {
            return;
        }
        try {
            Method method = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttm.player.TTPlayerClient").getMethod("setAudioProcessor", AudioProcessor.class);
            method.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[]{audioProcessor});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.vid8.liv16.pl.MediaPlayerWrapper", "setAudioProcessor", "java/lang/Throwable", ProfileManager.VERSION);
            String str = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ);
            sb.append("-->");
            sb.append(th.toString());
            MyLog.e(str, StringBuilderCache.release(sb));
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
