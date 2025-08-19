package X;

import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.live.alphaplayer.model.VideoInfo;
import java.io.IOException;

/* renamed from: X.1FRC, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FRC extends C658060Pkn<C1FRC> {
    public MediaPlayer g;
    public String i;
    public final MediaMetadataRetriever h = new MediaMetadataRetriever();
    public final C1FRE j = new MediaPlayer.OnCompletionListener() { // from class: X.1FRE
        @Override // android.media.MediaPlayer.OnCompletionListener
        public final void onCompletion(MediaPlayer mediaPlayer) {
            C1FRC c1frc = this.a;
            InterfaceC657960Pkd<C658060Pkn<T>> interfaceC657960Pkd = c1frc.c;
            if (interfaceC657960Pkd != 0) {
                interfaceC657960Pkd.LIZ(c1frc.a);
            }
        }
    };
    public final C1FRF k = new MediaPlayer.OnPreparedListener() { // from class: X.1FRF
        @Override // android.media.MediaPlayer.OnPreparedListener
        public final void onPrepared(MediaPlayer mediaPlayer) {
            C1FRC c1frc = this.a;
            InterfaceC657990Pkg<C658060Pkn<T>> interfaceC657990Pkg = c1frc.d;
            if (interfaceC657990Pkg != 0) {
                interfaceC657990Pkg.LIZ(c1frc.a);
            }
        }
    };
    public final C1FRD l = new MediaPlayer.OnErrorListener() { // from class: X.1FRD
        @Override // android.media.MediaPlayer.OnErrorListener
        public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            C1FRC c1frc = this.a;
            InterfaceC657970Pke<C658060Pkn<T>> interfaceC657970Pke = c1frc.e;
            if (interfaceC657970Pke != 0) {
                interfaceC657970Pke.LIZ(i, i2, "", c1frc.a);
                return false;
            }
            return false;
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final C1FRG f4876m = new MediaPlayer.OnInfoListener() { // from class: X.1FRG
        @Override // android.media.MediaPlayer.OnInfoListener
        public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            C1FRC c1frc;
            InterfaceC657980Pkf<C658060Pkn<T>> interfaceC657980Pkf;
            if (i == 3 && (interfaceC657980Pkf = (c1frc = this.a).f) != 0) {
                interfaceC657980Pkf.LIZ(c1frc.a);
                return false;
            }
            return false;
        }
    };

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final String LJI() {
        return "DefaultSystemPlayer";
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void LIZIZ() {
        this.g.setScreenOnWhilePlaying(true);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final int getCurrentPosition() {
        return this.g.getCurrentPosition();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final boolean isPlaying() {
        return this.g.isPlaying();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void pause() throws IllegalStateException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(this.g);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void prepareAsync() throws IllegalStateException {
        this.g.prepareAsync();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void start() throws IllegalStateException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(this.g);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void stop() throws IllegalStateException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(this.g);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void release() {
        this.g.release();
        this.i = null;
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void reset() {
        this.g.reset();
        this.i = null;
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void LIZLLL() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.g = mediaPlayer;
        mediaPlayer.setOnCompletionListener(this.j);
        this.g.setOnPreparedListener(this.k);
        this.g.setOnErrorListener(this.l);
        this.g.setOnInfoListener(this.f4876m);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final VideoInfo getVideoInfo() throws Exception {
        if (!TextUtils.isEmpty(this.i)) {
            this.h.setDataSource(this.i);
            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(this.h, 18);
            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(this.h, 19);
            if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata) && !TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2)) {
                return new VideoInfo(Integer.parseInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(this.h, 18)), Integer.parseInt(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(this.h, 19)), this.g.getDuration());
            }
            throw new Exception("retriever get metadata failure");
        }
        throw new Exception("dataSource is null, please set setDataSource firstly");
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void seekTo(int i) {
        this.g.seekTo(i, 3);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setDataSource(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.i = str;
        this.g.setDataSource(str);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setLooping(boolean z) {
        this.g.setLooping(z);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setSurface(Surface surface) {
        this.g.setSurface(surface);
    }
}
