package X;

import X.InterfaceC2401101IsL;
import android.content.Intent;
import android.media.Rating;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.support.v4.media.session.MediaSessionCompat;

/* renamed from: X.1IsK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public class C2401091IsK<T extends InterfaceC2401101IsL> extends MediaSession.Callback {
    public final T LIZ;

    @Override // android.media.session.MediaSession.Callback
    public final void onFastForward() {
        this.LIZ.LJ();
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPause() {
        this.LIZ.onPause();
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlay() {
        this.LIZ.onPlay();
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onRewind() {
        this.LIZ.LJIIIZ();
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToNext() {
        this.LIZ.LIZ();
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToPrevious() {
        this.LIZ.LIZIZ();
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onStop() {
        this.LIZ.onStop();
    }

    public C2401091IsK(C1CG3 c1cg3) {
        this.LIZ = c1cg3;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSeekTo(long j) {
        this.LIZ.LJFF(j);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSetRating(Rating rating) {
        this.LIZ.LJII(rating);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToQueueItem(long j) {
        this.LIZ.LJIILL(j);
    }

    @Override // android.media.session.MediaSession.Callback
    public final boolean onMediaButtonEvent(Intent intent) {
        if (!this.LIZ.LIZJ(intent) && !super.onMediaButtonEvent(intent)) {
            return false;
        }
        return true;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCustomAction(String str, Bundle bundle) {
        MediaSessionCompat.LIZ(bundle);
        this.LIZ.LJI(str, bundle);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromMediaId(String str, Bundle bundle) {
        MediaSessionCompat.LIZ(bundle);
        this.LIZ.LJIIJ(str, bundle);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromSearch(String str, Bundle bundle) {
        MediaSessionCompat.LIZ(bundle);
        this.LIZ.LJIIIIZZ(str, bundle);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        MediaSessionCompat.LIZ(bundle);
        this.LIZ.LJIIL(str, bundle, resultReceiver);
    }
}
