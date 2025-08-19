package X;

import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.jsbridge.base.PaidLinkMicApplyParamModel;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.google.gson.JsonObject;
import java.util.List;

/* renamed from: X.0C3I, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0C3I extends InterfaceC271200AdH {
    void LIZ(Context context, String str);

    void LIZIZ(C07ED c07ed);

    boolean LIZJ(String str, boolean z);

    C0CAV LIZLLL();

    boolean LJ(String str, boolean z);

    int LJIIJJI();

    void LJIIL(boolean z);

    void O(int i, int i2, boolean z, boolean z2, int i3, PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo paidLinkMicApplyPaidLinkmicDiscountInfo);

    void P(int i);

    void Q(Context context, IRoom iRoom, InterfaceC270610AcK interfaceC270610AcK);

    void S(String str);

    boolean T(String str, boolean z);

    void U();

    void V(C04YE c04ye);

    boolean W(String str);

    boolean X();

    boolean Y(User user);

    void Z();

    C0C8F a0(FragmentManager fragmentManager, InterfaceC639450Ovs interfaceC639450Ovs, RadioStateCallback radioStateCallback);

    void audioStageUpdateSeatLocation(List<C0Q36> list);

    void b0();

    C0C8F createVoiceChatRoomGuestWidget(RadioStateCallback radioStateCallback, InterfaceC314220CDh interfaceC314220CDh);

    void finishAudioTalk(String str);

    String getFunctionType();

    JsonObject getLinkmicAreaFrameInfo();

    JsonObject getLinkmicSeatListInfo();

    JsonObject getTopLeftSeatFrameInfo();

    InterfaceC639450Ovs guestLiveStream();

    boolean isEngineOn();

    boolean isKtvOn();

    boolean isSelfVoiceChatRoomAudience();

    void ktvApply(KtvMusic ktvMusic, String str, LinkApplyType linkApplyType, int i, InterfaceC270600AcJ interfaceC270600AcJ);

    boolean ktvWillAutoSilenceSelf();

    void openEmojiDialog(String str, String str2);

    void switchVoiceSceneWithCheck(Context context, String str);
}
