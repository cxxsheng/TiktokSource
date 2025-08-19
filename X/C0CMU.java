package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.link.data.RevPkResult;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0CMU, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0CMU {
    C1479660oUz Bc();

    void Cc(boolean z, Boolean bool, List list, String str);

    RevPkResult Dc();

    long Ec();

    String LIZ();

    Room LIZIZ();

    void LIZJ(Observer<Long> observer);

    void LIZLLL(Observer<Long> observer);

    C316830CNi LJ();

    int LJFF();

    void LJI(Observer<RevPkState> observer);

    RevPkState LJII();

    void LJIIIIZZ(Observer<RevPkState> observer);

    void LJIIIZ(FragmentActivity fragmentActivity);

    boolean LJJLI();

    void LJJLIIIJ();

    MultiLiveCoreInfo LLLLLLIL();

    MultiRtcInfo T2();

    InterfaceC304830BqQ U2();

    User V2();

    void W2(boolean z);

    void X2(boolean z);

    String getInviteMode();

    HashMap<String, String> h1(String str);

    boolean isMatching();
}
