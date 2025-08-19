package X;

import android.view.Surface;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.ScaleType;

/* renamed from: X.1Awj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public interface InterfaceC2199981Awj extends InterfaceC2199971Awi {
    PlaybackState LIZ();

    void LIZIZ(long j, InterfaceC2199161AvP interfaceC2199161AvP);

    int LIZJ();

    void LJFF(ScaleType scaleType);

    void LJII(long j);

    boolean LJIIJJI();

    float LJIILJJIL();

    void LJJJJIZL(C2194581Ao1 c2194581Ao1, boolean z);

    long getCurrentPlaybackTime();

    long getDuration();

    int getVideoHeight();

    int getVideoWidth();

    float getVolume();

    void pause();

    void play(boolean z);

    void resume();

    void setRadioMode(boolean z);

    void setSurface(Surface surface);

    void stop();
}
