package X;

import android.content.Context;
import android.view.SurfaceView;
import com.bytedance.android.live.browser.jsbridge.base.PaidLinkMicApplyParamModel;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* renamed from: X.0Bu0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC307050Bu0 {
    public static final C307650Buy T3 = C307650Buy.LIZ;

    GuestLinkManager Gh();

    C309570By4 LJJIJIIJI();

    void LL(Context context, IRoom iRoom, int i, InterfaceC270610AcK interfaceC270610AcK);

    int LLILLIZIL();

    void LLLIZZ();

    void LLLLLLJ(long j, String str, String str2, int i, int i2);

    void LLLLZI(int i, int i2, String str, LinkApplyType linkApplyType);

    void O(int i, int i2, boolean z, boolean z2, int i3, PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo paidLinkMicApplyPaidLinkmicDiscountInfo);

    void T4(C04YE<Boolean> c04ye, boolean z, boolean z2);

    void disconnect();

    void gd(String str);

    ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserCenter();

    InterfaceC639450Ovs getLiveStream();

    void i(SurfaceView surfaceView);

    boolean isCurrentLinkPaid();

    boolean isEngineOn();

    void j2(int i, int i2, String str);

    SurfaceView t();
}
