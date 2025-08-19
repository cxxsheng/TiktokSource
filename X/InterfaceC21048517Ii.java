package X;

import com.bytedance.android.livelinksdk.model.Config;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.List;
import java.util.Map;

/* renamed from: X.17Ii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21048517Ii {
    Integer LIZ(Map map);

    void LIZIZ(InterfaceC2400371IrA interfaceC2400371IrA);

    Integer LIZJ(String str, Map map);

    void LIZLLL();

    void LJ(InterfaceC2400371IrA interfaceC2400371IrA);

    void LJFF(C17IU c17iu);

    void LJI(String str);

    void LJII(boolean z);

    void LJIIIIZZ(long j);

    void LJIIIZ(String str, boolean z, String str2);

    void LJIIJ(Config.InteractMode interactMode);

    void LJIIJJI(String str, String str2);

    void LJIIL();

    boolean LJIILIIL();

    void LJIILJJIL(InterfaceC316240CLb interfaceC316240CLb, InterfaceC20933516p8 interfaceC20933516p8, String str, int i, C20933216p5 c20933216p5);

    void LJIJJ(String str, String str2);

    void LJIJJLI(String str, String str2);

    void LJIL(String str, String str2, int i, int i2, Map<String, ? extends Object> map);

    List<C641940Ozt> LJJ();

    void LJJI(boolean z);

    C20951116ry LJJIFFI();

    InterfaceC20972916vU LJJII();

    boolean LJJIII();

    LiveCore getLiveCore();

    boolean isEngineOn();

    void onPause();

    void onResume();

    void sendSdkControlMsg(String str);

    void setRemoteAudioPlaybackVolume(String str, int i);
}
