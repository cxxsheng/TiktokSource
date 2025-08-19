package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.link.data.RevPkResult;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.17Hq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21046717Hq {
    void Ac(String str, String str2);

    C1479660oUz Bc();

    void Cc(boolean z, Boolean bool, List list, String str);

    RevPkResult Dc();

    long Ec();

    C21029317Ay Fc();

    Long Gc();

    void Hc(Object obj);

    String LIZ();

    IRoom LIZIZ();

    void LIZJ(Observer<Long> observer);

    void LIZLLL(Observer<Long> observer);

    C316830CNi LJ();

    int LJFF();

    void LJI(Observer<RevPkState> observer);

    RevPkState LJII();

    void LJIIIIZZ(Observer<RevPkState> observer);

    boolean LJJLI();

    void LJJLIIIJ();

    IMultiLiveCoreInfo LLLLLLIL();

    IMultiRtcInfoBridge T2();

    InterfaceC21046917Hs U2();

    IBaseUser V2();

    void W2(boolean z);

    void X2(boolean z);

    String getInviteMode();

    HashMap<String, String> h1(String str);

    boolean isMatching();
}
