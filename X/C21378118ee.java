package X;

import android.media.AudioAttributes;
import android.media.MediaPlayer;

/* renamed from: X.18ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21378118ee {
    public int LIZ;
    public final MediaPlayer LIZIZ;
    public AbstractC21377518eY LIZJ;

    public C21378118ee() throws IllegalArgumentException {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.LIZIZ = mediaPlayer;
        C21378018ed c21378018ed = new C21378018ed(this);
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setLegacyStreamType(3).build());
        mediaPlayer.setOnPreparedListener(c21378018ed);
        mediaPlayer.setOnBufferingUpdateListener(c21378018ed);
        mediaPlayer.setOnInfoListener(c21378018ed);
        mediaPlayer.setOnSeekCompleteListener(c21378018ed);
        mediaPlayer.setOnCompletionListener(c21378018ed);
        mediaPlayer.setOnVideoSizeChangedListener(c21378018ed);
        mediaPlayer.setOnErrorListener(c21378018ed);
        this.LIZ = 0;
    }
}
