package X;

import com.ss.ttm.player.MediaPlayer;
import java.lang.ref.WeakReference;

/* renamed from: X.0IKY, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0IKY implements MediaPlayer.OnPreparedListener, MediaPlayer.OnInfoListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.onSARChangedListener {
    public final WeakReference<AbstractC468780IJt> a;

    public C0IKY(AbstractC468780IJt abstractC468780IJt) {
        this.a = new WeakReference<>(abstractC468780IJt);
    }

    @Override // com.ss.ttm.player.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        AbstractC468780IJt abstractC468780IJt = this.a.get();
        if (abstractC468780IJt == null) {
            return;
        }
        abstractC468780IJt.LJIIIIZZ(mediaPlayer);
    }

    @Override // com.ss.ttm.player.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        AbstractC468780IJt abstractC468780IJt = this.a.get();
        if (abstractC468780IJt == null) {
            return;
        }
        abstractC468780IJt.LJIIJJI(mediaPlayer);
    }

    @Override // com.ss.ttm.player.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mediaPlayer) {
        AbstractC468780IJt abstractC468780IJt = this.a.get();
        if (abstractC468780IJt == null) {
            return;
        }
        abstractC468780IJt.LJIILIIL();
    }

    @Override // com.ss.ttm.player.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        AbstractC468780IJt abstractC468780IJt = this.a.get();
        if (abstractC468780IJt == null) {
            return;
        }
        abstractC468780IJt.LJII(i);
    }

    @Override // com.ss.ttm.player.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        AbstractC468780IJt abstractC468780IJt = this.a.get();
        if (abstractC468780IJt == null) {
            return false;
        }
        abstractC468780IJt.LJIIJ(mediaPlayer, i, i2);
        return false;
    }

    @Override // com.ss.ttm.player.MediaPlayer.onSARChangedListener
    public final void onSARChanged(MediaPlayer mediaPlayer, int i, int i2) {
        AbstractC468780IJt abstractC468780IJt = this.a.get();
        if (abstractC468780IJt == null) {
            return;
        }
        abstractC468780IJt.LJIIL(i, i2);
    }

    @Override // com.ss.ttm.player.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        AbstractC468780IJt abstractC468780IJt = this.a.get();
        if (abstractC468780IJt == null) {
            return;
        }
        abstractC468780IJt.LJIILJJIL(mediaPlayer, i, i2);
    }

    @Override // com.ss.ttm.player.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        AbstractC468780IJt abstractC468780IJt = this.a.get();
        if (abstractC468780IJt == null) {
            return false;
        }
        return abstractC468780IJt.LJIIIZ(mediaPlayer, i, i2);
    }
}
