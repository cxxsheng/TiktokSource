package com.bytedance.android.live.multilink.voicechat.api.service;

import X.InterfaceC314220CDh;
import X.InterfaceC639450Ovs;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.ies.sdk.widgets.Widget;

@ServiceLookup("com.bytedance.android.live.multilink.voicechat.impl.MultiLinkVoiceChatService")
/* loaded from: classes52.dex */
public interface IMultiLinkVoiceService extends IService {
    Widget createVoiceChatRoomAnchorWidget(FragmentManager fragmentManager, InterfaceC639450Ovs interfaceC639450Ovs, RadioStateCallback radioStateCallback, int i, int i2);

    Widget createVoiceChatRoomGuestWidget(RadioStateCallback radioStateCallback, InterfaceC314220CDh interfaceC314220CDh);
}
