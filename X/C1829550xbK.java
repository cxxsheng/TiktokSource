package X;

import android.media.MediaPlayer;
import com.GlobalProxyLancet;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xbK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1829550xbK {
    public static final void LIZ(String filePath) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        final MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setDataSource(filePath);
        mediaPlayer.setAudioStreamType(3);
        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: X.0xbL
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer2) throws IllegalStateException {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer);
            }
        });
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: X.0xbI
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) throws IllegalStateException {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(mediaPlayer);
                mediaPlayer.release();
            }
        });
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: X.0xbJ
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) throws IllegalStateException {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(mediaPlayer);
                mediaPlayer.release();
                return true;
            }
        });
        mediaPlayer.prepareAsync();
    }
}
