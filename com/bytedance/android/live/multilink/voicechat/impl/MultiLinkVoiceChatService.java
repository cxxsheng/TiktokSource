package com.bytedance.android.live.multilink.voicechat.impl;

import X.InterfaceC314220CDh;
import X.InterfaceC639450Ovs;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.multilink.voicechat.api.service.IMultiLinkVoiceService;
import com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomAnchorWidget;
import com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomGuestWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class MultiLinkVoiceChatService implements IMultiLinkVoiceService {
    public MultiLinkVoiceChatService() {
        ServiceManager.registerService(IMultiLinkVoiceService.class, this);
    }

    @Override // com.bytedance.android.live.multilink.voicechat.api.service.IMultiLinkVoiceService
    public Widget createVoiceChatRoomGuestWidget(RadioStateCallback radioStateCallback, InterfaceC314220CDh liveCycleCallback) {
        Intrinsics.checkNotNullParameter(liveCycleCallback, "liveCycleCallback");
        return new MultiLinkVoiceChatRoomGuestWidget(radioStateCallback, liveCycleCallback);
    }

    @Override // com.bytedance.android.live.multilink.voicechat.api.service.IMultiLinkVoiceService
    public Widget createVoiceChatRoomAnchorWidget(FragmentManager fragmentManager, InterfaceC639450Ovs liveStream, RadioStateCallback radioStateCallback, int i, int i2) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        return new MultiLinkVoiceChatRoomAnchorWidget(fragmentManager, liveStream, radioStateCallback, i, i2);
    }
}
