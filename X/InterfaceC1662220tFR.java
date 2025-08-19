package X;

import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.List;

/* renamed from: X.0tFR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1662220tFR {
    void LIZ(InterfaceC20076613aD interfaceC20076613aD);

    void LIZIZ(InterfaceC20091213cZ interfaceC20091213cZ);

    boolean LIZJ();

    void LIZLLL(InterfaceC20091213cZ interfaceC20091213cZ);

    void LJ(List<? extends InterfaceC20076613aD> list);

    void LJFF(List<? extends InterfaceC20076613aD> list);

    ISimPlayer.IVideoInfoProvider LJI();

    void LJII(InterfaceC20120813hL interfaceC20120813hL);

    void LJIIIIZZ(C20180913r2 c20180913r2);

    ISimPlayer.IPlayState LJIILIIL();

    long getCurrentPosition();

    boolean isLoading();

    boolean isPaused();

    boolean isPlaying();

    void mute();

    void pause();

    void release();

    void resume();

    void seek(float f);

    void setSpeed(float f);

    void stop();

    void unMute();
}
