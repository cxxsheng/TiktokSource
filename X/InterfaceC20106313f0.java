package X;

import android.os.Bundle;
import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.PrepareConfig;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.HashMap;

/* renamed from: X.13f0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public interface InterfaceC20106313f0 {
    public static final C20107813fF LIZ = C20107813fF.LIZ;

    String LIZIZ();

    void LIZJ(boolean z);

    void LIZLLL(boolean z);

    void LJ(SimVideo simVideo);

    int LJFF();

    void LJI(InterfaceC20045313Om<Long, Long> interfaceC20045313Om);

    void LJII(boolean z);

    HashMap<String, Object> LJIIIIZZ();

    int LJIIIZ();

    void LJIIJ(C1ISL c1isl);

    void LJIIJJI(boolean z);

    void LJIIL(SimVideoUrlModel simVideoUrlModel);

    void LJIILIIL(boolean z);

    void LJIILL(boolean z);

    void LJIILLIIL(boolean z);

    void LJIIZILJ(ManualResolution manualResolution);

    void LJIJ();

    void LJIJI(int i);

    void LJIJJ(boolean z);

    void LJIJJLI(boolean z);

    void LJIL(IResolution iResolution);

    void LJJ(int i);

    void LJJI(int i);

    void LJJIFFI(HashMap<String, Object> map);

    void LJJII(int i);

    void LJJIIJ();

    OnPreRenderListener LJJIIJZLJL();

    void LJJIIZI(Bundle bundle);

    void LJJIJ(OnPreRenderListener onPreRenderListener);

    void LJJIJIIJI(C13L9 c13l9);

    void LJJIJIIJIL();

    void LJJIJIL(boolean z);

    void LJJIJL(boolean z);

    SimPlayOption LJJIJLIJ();

    void LJJIL(boolean z);

    SimVideoUrlModel LJJIZ();

    void LJJJ(Bundle bundle);

    void LJJJI();

    void LJJJIL(boolean z);

    void LJJJJIZL(boolean z);

    void LJJJJJ(String str);

    void LJJJJJL(PrepareConfig prepareConfig);

    void LJJJJL(int i);

    void LJJJJLI(boolean z);

    int LJJJJLL();

    void LJJJJZ(int i);

    void LJJJJZI(boolean z);

    void LJJJLIIL(SimPlayOption simPlayOption);

    void LJJJLL(boolean z);

    int LJJJLZIJ();

    void LJJJZ();

    int LJJL();

    boolean getLoop();

    IResolution getResolution();

    float getSpeed();

    String getSubTag();

    Surface getSurface();

    String getTag();

    SimVideo getVideo();

    boolean isMute();

    void setActionType(String str);

    void setDecryptionKey(String str);

    void setLoop(boolean z);

    void setMute(boolean z);

    void setProcessAudioAddr(long j);

    void setSpeed(float f);

    void setSubTag(String str);

    void setSurface(Surface surface);

    void setTag(String str);
}
