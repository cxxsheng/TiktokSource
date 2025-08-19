package com.bytedance.android.live.pk.audience;

import X.C0C3Y;
import X.C0CLP;
import X.InterfaceC317170COq;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerBattleConnectContent;

/* loaded from: classes52.dex */
public interface IMultiPkAudienceLinkOutService extends IService {
    void addPkGuestListener(InterfaceC317170COq interfaceC317170COq);

    C0CLP createRtcData();

    Object getGuestLinkViewNew();

    Object getLiveVideoClientFactory();

    C0C3Y getPkLinkUserInfoCenter();

    boolean handleInteractClick();

    void invite(long j, String str, String str2, int i, long j2);

    boolean isRealHasAudienceBeforePk();

    boolean isRtcEngineOn();

    void kickOut(String str, String str2, String str3);

    void onFirstRemoteVideoSend();

    void permit(ILinkPlayerInfoBridge iLinkPlayerInfoBridge);

    void setLinkerContentMap(ILinkerBattleConnectContent iLinkerBattleConnectContent);

    void setRevGuestManagerData(C0CLP c0clp, Object obj);

    void showInviteAndPermitDialog();

    void unLoadOtherWidget(int i);
}
