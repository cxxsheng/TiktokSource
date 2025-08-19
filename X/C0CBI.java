package X;

import android.view.SurfaceView;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import java.nio.ByteBuffer;
import java.util.Map;

/* renamed from: X.0CBI, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0CBI extends InterfaceC315330CHo {
    ILinkMediaManager LIZ();

    void LIZJ(boolean z);

    void LIZLLL();

    C0CLP LJ();

    void LJII(C0CLA c0cla);

    void LJIIIIZZ(String str);

    InterfaceC639450Ovs LJIIIZ();

    void LJIIJ(Config.InteractMode interactMode);

    int LJIIJJI();

    void LJIIL();

    void LJIILIIL(int i);

    void LJIILJJIL(C0CL2 c0cl2);

    C0CLP LJIILL();

    Boolean LJIILLIIL();

    String LJIIZILJ();

    String LJIJ();

    void LJIJI();

    void LJIJJ(C0CLA c0cla);

    void LJIJJLI(boolean z);

    void LJIL(C0C9R c0c9r);

    boolean LJJ();

    void LJJI(C0CLP c0clp, InterfaceC641520OzD interfaceC641520OzD);

    void LJJIFFI(InterfaceC316300CLh interfaceC316300CLh);

    void LJJII(int i, String str);

    C0CDS LJJIII();

    void LJJIIJ(C0C9E c0c9e);

    SurfaceView LJJIIZ(String str);

    int LJJIIZI();

    InterfaceC313450CAi LJJIJIIJI();

    void LJJIJIIJIL(int i);

    void LJJIJL(int i, String str);

    boolean LJJIL();

    int LJJIZ();

    void LJJJ();

    void LJJJI(String str, ByteBuffer byteBuffer, int i);

    void LJJJIL(String str);

    void LJJJJ(boolean z);

    void LJJJJI();

    C0CL3 LJJJJIZL();

    C641020OyP LJJJJJ();

    boolean LJJJJJL();

    void LJJJJL(long j);

    Boolean LJJJJLI();

    void LJJJJLL(String str, boolean z);

    C0CFT LJJJJZ();

    int LJJJJZI();

    void LJJJLIIL(C315440CHz c315440CHz);

    void LJJJLZIJ(String str, boolean z);

    void LJJL(boolean z);

    void LJJLI(int i);

    void LJJLIIIIJ(String str);

    void LJJLIIIJ(String str, boolean z);

    String LJJLIIIJILLIZJL();

    void LJJLIIIJJI(String str, boolean z);

    void LJJLIIIJL(String str);

    void LJJLIIIJLJLI();

    void LJJLIIIJLLLLLLLZ();

    void LJJLIIJ();

    boolean LJJLIL();

    void LJJLJ(C0CL2 c0cl2);

    boolean LJJLL(String str);

    void LJJZZI(String str, boolean z);

    void LJLZ(String str);

    boolean LJZ();

    Map<String, C0CLT> LJZI();

    void LJZL(boolean z, String str);

    void LL(String str);

    void LLD();

    void LLILLJJLI(boolean z, String str);

    void LLLLLLZZ(String str, boolean z, String str2, boolean z2);

    Client getClient();

    Config.MixStreamType getMixStreamType();

    boolean isEngineOn();

    boolean isResumed();

    void onDestroy();

    void onPause();

    void onResume();
}
