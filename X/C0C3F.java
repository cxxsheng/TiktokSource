package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.jsbridge.base.PaidLinkMicApplyParamModel;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomAnchorWidget;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomGuestWidget;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Pair;

/* renamed from: X.0C3F, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0C3F extends InterfaceC271200AdH {
    public static final C666360PyB LIZ = new C666360PyB();

    void LIZ(Context context, String str);

    void LIZIZ(C07ED c07ed);

    boolean LIZJ(String str, boolean z);

    C0CAV LIZLLL();

    boolean LJ(String str, boolean z);

    void LJFF(String str);

    MultiLinkVideoTalkRoomGuestWidget LJI(InterfaceC314220CDh interfaceC314220CDh);

    C294900BaP LJII();

    int LJIIIIZZ();

    boolean LJIIIZ(String str, boolean z);

    void LJIIJ(LinkApplyType linkApplyType, String str);

    void LJIILIIL();

    boolean LJIILJJIL(User user, boolean z);

    void LJIILL(AnonymousClass1750 anonymousClass1750);

    boolean LJIILLIIL();

    Observable<Boolean> LJIIZILJ();

    C06A1 LJIJ();

    boolean LJIJI();

    int LJIJJ(boolean z);

    void LJIJJLI(C04YE c04ye);

    Pair<Boolean, Long> LJIL(String str);

    MultiLinkVideoTalkRoomAnchorWidget LJJ(InterfaceC316240CLb interfaceC316240CLb, InterfaceC639450Ovs interfaceC639450Ovs);

    void LJJI(int i, int i2, boolean z, boolean z2, int i3, PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo paidLinkMicApplyPaidLinkmicDiscountInfo);

    void LJJIFFI(String str);

    void LJJII(String str, int i, LinkApplyType linkApplyType, InterfaceC270600AcJ interfaceC270600AcJ);

    boolean LJJIII(String str, boolean z);

    void LJJIIJ();

    String LJJIIJZLJL();

    int LJJIIZ();

    void LJJIIZI(Context context, IRoom iRoom, InterfaceC270610AcK interfaceC270610AcK);

    C666360PyB LJJIJ();

    int LJJIJIIJI();

    void LJJZZIII();

    void LLLF();

    BehaviorSubject<Boolean> Ng();

    void R(View view);

    boolean finishVideoTalk(String str);

    void forceReverseCamera();

    JsonObject getLinkmicAreaFrameInfo();

    JsonObject getLinkmicSeatListInfo();

    boolean isRtcEngineOn();

    void openEmojiDialog(String str, String str2);
}
