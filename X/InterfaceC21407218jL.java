package X;

import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskSrc;

/* renamed from: X.18jL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21407218jL {
    void LIZ(ViewGroup viewGroup);

    void LIZIZ(InterfaceC21406918jI interfaceC21406918jI);

    void LIZJ(ViewGroup viewGroup);

    void LIZLLL();

    int LJ();

    void LJFF(InterfaceC2335641GNz interfaceC2335641GNz, long j);

    void LJI(DataSource dataSource);

    void LJII(DataSource dataSource, boolean z);

    InterfaceC21407218jL LJIIIIZZ(InterfaceC21407118jK interfaceC21407118jK);

    void LJIIIZ(MaskSrc maskSrc);

    void cancel();

    int getDuration();

    String getPlayerType();

    View getView();

    boolean isPlaying();

    void pause();

    void release();

    void reset();

    void resume();

    void seekTo(int i);

    void setSurface(Surface surface);

    void stop();
}
