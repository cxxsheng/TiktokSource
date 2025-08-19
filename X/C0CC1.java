package X;

import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import com.bytedance.android.livesdk.message.model.KtvMusic;

/* renamed from: X.0CC1, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0CC1 extends InterfaceC314030CCo {
    public static final C0CC0 LJIIJJI = C0CC0.LIZ;

    void cancelApply(C04YE<Boolean> c04ye, boolean z, String str);

    void checkAndApply(int i, String str, int i2, LinkMatchType linkMatchType, String str2, String str3);

    void checkAndApply(int i, String str, int i2, String str2);

    void checkAndReply(long j, String str, String str2, int i);

    void disconnect(int i, boolean z, boolean z2, boolean z3, InterfaceC311570C3c interfaceC311570C3c);

    C0CDJ getLinkVideoClient();

    C0CBT getLinkmicReturnRoomParams();

    int getSelfSilenceType();

    InterfaceC639450Ovs guestLiveStream();

    boolean interceptCloseRoom(Runnable runnable, boolean z);

    boolean isInvited();

    void ktvApply(KtvMusic ktvMusic, String str, LinkApplyType linkApplyType, int i, InterfaceC270600AcJ interfaceC270600AcJ);

    void onClickToolbar(int i);

    void onSei(String str, C0C61 c0c61);

    void showFollowGuideDialog(boolean z, C07ED c07ed);

    void showInviteDialog(boolean z, String str, int i);

    void tryAutoFastMatch();

    void tryFastMatch(String str);
}
