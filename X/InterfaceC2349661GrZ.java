package X;

import com.bytedance.ies.xelement.common.IPlayerConfig;
import com.bytedance.ies.xelement.common.LoopMode;
import com.bytedance.ies.xelement.common.LynxPlaybackState;
import com.bytedance.ies.xelement.common.PlayerType;

/* renamed from: X.1GrZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2349661GrZ {
    LynxPlaybackState LIZ();

    void LIZIZ();

    long LIZJ();

    void LIZLLL(boolean z);

    void LJ(String str);

    String LJFF();

    void LJI(String str);

    void LJII(boolean z);

    void LJIIIIZZ(LoopMode loopMode);

    void LJIIIZ(IPlayerConfig iPlayerConfig);

    void LJIIJ(boolean z);

    void LJIIJJI(int i);

    void LJIIL(String str);

    void LJIILIIL(PlayerType playerType);

    void detach();

    long getCacheTime();

    int getCurrentPlaybackTime();

    int getDuration();

    void pause();

    void play();

    void setSrc(String str);

    void stop();
}
