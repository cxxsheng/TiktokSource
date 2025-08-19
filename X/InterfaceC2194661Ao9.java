package X;

import android.view.Surface;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.ScaleType;

/* renamed from: X.1Ao9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public interface InterfaceC2194661Ao9 extends InterfaceC2199861AwX, InterfaceC2199971Awi, InterfaceC2194161AnL, InterfaceC2195501ApV, InterfaceC2195751Apu {
    PlaybackState LIZ();

    void LIZIZ(long j, InterfaceC2199161AvP interfaceC2199161AvP);

    int LIZJ();

    void LJFF(ScaleType scaleType);

    void LJII(long j);

    boolean LJIIJJI();

    float LJIILJJIL();

    void LJJJJJL(C2194581Ao1 c2194581Ao1);

    long getCurrentPlaybackTime();

    long getDuration();

    int getVideoHeight();

    int getVideoWidth();

    float getVolume();

    void pause(C18RH c18rh);

    void play(C18RH c18rh);

    void resume(C18RH c18rh);

    void setRadioMode(boolean z);

    void setSurface(Surface surface);

    void stop(C18RH c18rh);
}
