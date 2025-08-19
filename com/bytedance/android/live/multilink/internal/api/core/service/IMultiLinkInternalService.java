package com.bytedance.android.live.multilink.internal.api.core.service;

import X.C0C8F;
import X.C0C8G;
import X.C0CDL;
import X.InterfaceC314220CDh;
import X.InterfaceC314490CEi;
import X.InterfaceC639450Ovs;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.multilink.external.api.core.service.IMultiLinkExternalService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;

@ServiceLookup("com.bytedance.android.live.multilink.impl.MultiLinkGlobalService")
/* loaded from: classes52.dex */
public interface IMultiLinkInternalService extends IMultiLinkExternalService, IService, InterfaceC314490CEi {
    C0C8F createVoiceAnchorContainerWidget(FragmentManager fragmentManager, InterfaceC639450Ovs interfaceC639450Ovs, RadioStateCallback radioStateCallback);

    C0C8F createVoiceGuestContainerWidget(RadioStateCallback radioStateCallback, InterfaceC314220CDh interfaceC314220CDh);

    C0C8G getMultiLinkComponentService();

    void registerInRoomService(C0CDL c0cdl);

    void unregisterInRoomService();
}
