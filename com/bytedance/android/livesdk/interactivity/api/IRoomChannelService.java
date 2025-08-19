package com.bytedance.android.livesdk.interactivity.api;

import X.C078W;
import X.C1579190r5W;
import X.InterfaceC1578960r59;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import X.InterfaceC1580870r8E;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.RoomChannelService")
/* loaded from: classes34.dex */
public interface IRoomChannelService extends IService {
    C078W createChatChannelLandscapeToolbarBehavior(RoomContext roomContext, DataCenter dataCenter, InterfaceC1579000r5D interfaceC1579000r5D);

    LiveWidget createChatChannelLandscapeWidget(long j);

    InterfaceC1580870r8E createChatChannelLinkServiceManager(RoomContext roomContext, Context context);

    InterfaceC1579000r5D createChatChannelManager(RoomContext roomContext, DataCenter dataCenter, Context context, C1579190r5W c1579190r5W);

    InterfaceC1578960r59 createChatChannelPage(InterfaceC1579180r5V interfaceC1579180r5V);

    Class<? extends LiveRecyclableWidget> getChannelCommentWidget();

    Class<? extends LiveRecyclableWidget> getChannelEmptyWidget();

    Class<? extends LiveRecyclableWidget> getChannelInviteWidget();

    Class<? extends LiveRecyclableWidget> getChannelLinkFloatViewWidget();

    Class<? extends LiveRecyclableWidget> getChannelLinkLandscapeFloatViewWidget();

    Class<? extends LiveRecyclableWidget> getChannelLinkStatusWidget(boolean z);

    Widget getChatChannelAtmosphereWidget();

    Class<? extends LiveRecyclableWidget> getChatChannelIMEmojiAnimWidget();

    Class<? extends Widget> getChatChannelServiceWidget();

    Class<? extends LiveWidget> getChatChannelWidget();
}
