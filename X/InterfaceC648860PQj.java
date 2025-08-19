package X;

import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.0PQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC648860PQj extends C0CF1 {
    public static final C314320CDr LLLIIIL = C314320CDr.LIZ;

    void G(C0CL2 c0cl2);

    void LJJLIIIIJ(String str);

    void LJJLL(String str, String str2, boolean z);

    void LJJZ(String str, String str2);

    void LLFZ(boolean z, boolean z2, C07ED c07ed);

    InterfaceC648870PQk LLJJIII();

    void LLJJL(C0CL2 c0cl2);

    void T5(String str);

    void We(String str);

    void cancelApply(C04YE<Boolean> c04ye, boolean z, String str);

    void checkAndApply(int i, String str, int i2, String str2);

    void checkAndReply(long j, String str, String str2, int i);

    void disconnect(int i, boolean z, boolean z2, boolean z3, InterfaceC311570C3c interfaceC311570C3c);

    Object getRealTimeChorusMicManager();

    Pair<String, Map<String, Map<String, List<Object>>>> getRoomWrdsListenerData();

    int getSelfSilenceType();

    InterfaceC639450Ovs guestLiveStream();

    void ktvApply(KtvMusic ktvMusic, String str, LinkApplyType linkApplyType, int i, InterfaceC270600AcJ interfaceC270600AcJ);

    void onSei(String str, C0C61 c0c61);

    void sd();

    void xb();
}
