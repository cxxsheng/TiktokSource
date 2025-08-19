package X;

import android.media.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21378018ed implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnInfoListener {
    public final /* synthetic */ C21378118ee a;

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mp, int i) {
        Intrinsics.checkNotNullParameter(mp, "mp");
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mp) {
        Intrinsics.checkNotNullParameter(mp, "mp");
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mp, int i, int i2) {
        Intrinsics.checkNotNullParameter(mp, "mp");
    }

    public C21378018ed(C21378118ee c21378118ee) {
        this.a = c21378118ee;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mp) {
        Intrinsics.checkNotNullParameter(mp, "mp");
        C21378118ee c21378118ee = this.a;
        c21378118ee.LIZ = 7;
        AbstractC21377518eY abstractC21377518eY = c21378118ee.LIZJ;
        if (abstractC21377518eY != null) {
            abstractC21377518eY.LIZ(mp.getDuration(), false);
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mp) {
        Intrinsics.checkNotNullParameter(mp, "mp");
        C21378118ee c21378118ee = this.a;
        c21378118ee.LIZ = 2;
        AbstractC21377518eY abstractC21377518eY = c21378118ee.LIZJ;
        if (abstractC21377518eY != null) {
            abstractC21377518eY.LIZLLL();
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mp, int i, int i2) {
        Intrinsics.checkNotNullParameter(mp, "mp");
        C21378118ee c21378118ee = this.a;
        c21378118ee.LIZ = 9;
        AbstractC21377518eY abstractC21377518eY = c21378118ee.LIZJ;
        if (abstractC21377518eY != null) {
            abstractC21377518eY.LIZIZ(i, String.valueOf(i2), false);
            return true;
        }
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mp, int i, int i2) {
        AbstractC21377518eY abstractC21377518eY;
        Intrinsics.checkNotNullParameter(mp, "mp");
        if (i == 3 && (abstractC21377518eY = this.a.LIZJ) != null) {
            abstractC21377518eY.LJ(mp.getDuration());
            return true;
        }
        return true;
    }
}
