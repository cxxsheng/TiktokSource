package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.music.core.player.MusicPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.TTVideoEngine;

/* renamed from: X.14IY, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14IY implements Runnable {
    public static final C14IY a = new C14IY();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        MusicPlayerManager musicPlayerManager = MusicPlayerManager.LIZ;
        TTVideoEngine tTVideoEngine = MusicPlayerManager.LIZIZ;
        if (tTVideoEngine != null) {
            final int currentPlaybackTime = tTVideoEngine.getCurrentPlaybackTime();
            final float duration = (currentPlaybackTime * 1.0f) / tTVideoEngine.getDuration();
            MusicPlayerManager.LIZ(new Runnable() { // from class: X.14IX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C14IU c14iu = MusicPlayerManager.LJII;
                    if (c14iu != null) {
                        c14iu.LJJIJLIJ(duration, currentPlaybackTime);
                    }
                }
            });
        }
        MusicPlayerManager.LIZLLL.postAtTime(MusicPlayerManager.LJIIIIZZ, musicPlayerManager, SystemClock.uptimeMillis() + 100);
    }
}
