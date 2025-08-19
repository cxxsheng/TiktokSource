package X;

import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.List;

/* renamed from: X.0tFV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1662260tFV {
    void LIZ(InterfaceC20076613aD interfaceC20076613aD);

    void LIZIZ(InterfaceC20091213cZ interfaceC20091213cZ);

    void LIZLLL(InterfaceC20091213cZ interfaceC20091213cZ);

    void LJ(InterfaceC20091213cZ interfaceC20091213cZ);

    void LJFF(List<InterfaceC20076613aD> list);

    void LJI(String str, List<InterfaceC20076613aD> list);

    boolean LJII();

    void LJIIIIZZ(C1661930tEy c1661930tEy);

    void LJIIIZ(IPlayListener iPlayListener);

    void LJIIJ(InterfaceC20076613aD interfaceC20076613aD);

    ISimPlayer LLIIJLIL();

    InterfaceC1664750tJW getConfigSetter();

    InterfaceC1343810kxs getPlayState();

    InterfaceC20180213qv getVideoInfoProvider();

    void pause();

    void release();

    void resume();

    void seek(float f);

    void setLoop(boolean z);

    void setRadioModeEnable(boolean z);

    void setSpeed(float f);

    void stop();

    void stop(String str);
}
