package com.bytedance.android.live.liveinteract.plantform.base;

import X.C0CAI;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfo;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import java.util.List;
import java.util.Map;

/* loaded from: classes52.dex */
public interface ILinkUserInfoCenter<T extends ILinkUserInfo> {

    /* loaded from: classes51.dex */
    public interface IUserWaitingInfoCallback {
        void onGetWaitingInfo(IWaitingListUser iWaitingListUser);
    }

    void A(List<? extends IAnchorLinkUserBridge> list, ClientUIInfo clientUIInfo, long j, String str);

    void B(C0CAI<T> c0cai);

    List<T> C();

    void D();

    void E();

    void F(List<? extends IAnchorLinkUserBridge> list, ClientUIInfo clientUIInfo, long j, String str, Map<Long, ? extends IRoomLinkerContentBridge> map);

    boolean G(String str);

    IBaseUser H(String str);

    void I();

    int J(int i);

    void K(C0CAI<T> c0cai);

    void L(boolean z);

    List<T> LIZ();

    void LIZIZ();

    int LIZJ();

    int LIZLLL(String str);

    void M(String str);

    List<T> N();

    IBaseUser O(String str);

    long P();

    List<LinkmicPositionItem> Q();

    Boolean R();

    ILinkPlayerInfoBridge S(String str, String str2);

    void detach();

    List<T> getOnlineUserList();

    void onEnterBackground();

    void onEnterForeground();

    String y(String str);

    ILinkPlayerInfoBridge z(String str, String str2);
}
