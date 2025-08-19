package com.bytedance.android.livesdk.interactivity.api;

import X.C078W;
import X.C1578550r4U;
import X.C1579190r5W;
import X.C1580690r7w;
import X.C1580810r88;
import X.C1586460rHF;
import X.InterfaceC1578960r59;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import X.InterfaceC1580870r8E;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.chatchannel.link.ChannelLinkStatusSingleTabWidget;
import com.bytedance.android.livesdk.interactivity.chatchannel.link.ChannelLinkStatusWidget;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelManager;
import com.bytedance.android.livesdk.interactivity.chatchannel.toolbar.ChatChannelLandscapeToolbarBehavior;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelAtmosphereWidget;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelCommentWidget;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelIMEmojiAnimWidget;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelInviteButtonWidget;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelLinkFloatViewWidget;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelLinkLandscapeFloatViewWidget;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.invite.ChannelEmptyWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class RoomChannelService implements IRoomChannelService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomChannelService
    public Class<? extends LiveRecyclableWidget> getChannelCommentWidget() {
        return ChatChannelCommentWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomChannelService
    public Class<? extends LiveRecyclableWidget> getChannelEmptyWidget() {
        return ChannelEmptyWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomChannelService
    public Class<? extends LiveRecyclableWidget> getChannelInviteWidget() {
        return ChatChannelInviteButtonWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomChannelService
    public Class<? extends LiveRecyclableWidget> getChannelLinkFloatViewWidget() {
        return ChatChannelLinkFloatViewWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomChannelService
    public Class<? extends LiveRecyclableWidget> getChannelLinkLandscapeFloatViewWidget() {
        return ChatChannelLinkLandscapeFloatViewWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomChannelService
    public Class<? extends LiveRecyclableWidget> getChatChannelIMEmojiAnimWidget() {
        return ChatChannelIMEmojiAnimWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomChannelService
    public Class<? extends Widget> getChatChannelServiceWidget() {
        return C1578550r4U.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomChannelService
    public Class<? extends LiveWidget> getChatChannelWidget() {
        return C1580810r88.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomChannelService
    public Widget getChatChannelAtmosphereWidget() {
        return new ChatChannelAtmosphereWidget();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomChannelService
    public LiveWidget createChatChannelLandscapeWidget(long j) {
        return new C1580810r88() { // from class: X.0r89
            public C1578570r4W o;
            public C1577100r29 p;

            @Override // X.C1580810r88, com.bytedance.ies.sdk.widgets.Widget
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d38d3;
            }

            @Override // X.C1580810r88, com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // X.C1580810r88, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
            public final void onUnload() {
                super.onUnload();
                enableSubWidgetManager();
                C1578570r4W c1578570r4W = this.o;
                if (c1578570r4W != null) {
                    this.subWidgetManager.unload(c1578570r4W);
                }
                enableSubWidgetManager();
                C1577100r29 c1577100r29 = this.p;
                if (c1577100r29 != null) {
                    this.subWidgetManager.unload(c1577100r29);
                }
            }

            @Override // X.C1580810r88, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
            public final void onInit(Object[] objArr) {
                super.onInit(objArr);
            }

            @Override // X.C1580810r88, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
            public final void onLoad(Object[] objArr) {
                super.onLoad(objArr);
                enableSubWidgetManager();
                if (this.o == null) {
                    this.o = new C1578570r4W();
                    this.subWidgetManager.load(R.id.dcj, this.o);
                }
                enableSubWidgetManager();
                if (this.p == null) {
                    this.p = new C1577100r29();
                    this.subWidgetManager.load(R.id.comment_container, this.p);
                }
            }

            @Override // X.C1580810r88
            public final void Kg(Context context, long j2, InterfaceC1579180r5V chatChannel, InterfaceC1579000r5D chatManager) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
                Intrinsics.checkNotNullParameter(chatManager, "chatManager");
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter == null) {
                    return;
                }
                dataCenter.lambda$put$1("cmd_chat_channel_close_landscape_dialog", Boolean.TRUE);
                MainThreadPostUtils.LIZJ(C04R6.a, 200L);
            }
        };
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomChannelService
    public Class<? extends LiveRecyclableWidget> getChannelLinkStatusWidget(boolean z) {
        if (z) {
            return ChannelLinkStatusWidget.class;
        }
        return ChannelLinkStatusSingleTabWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomChannelService
    public InterfaceC1578960r59 createChatChannelPage(InterfaceC1579180r5V chatChannel) {
        Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
        return new C1586460rHF(chatChannel);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomChannelService
    public InterfaceC1580870r8E createChatChannelLinkServiceManager(RoomContext roomContext, Context context) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1580690r7w(roomContext, context);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomChannelService
    public C078W createChatChannelLandscapeToolbarBehavior(RoomContext roomContext, DataCenter dataCenter, InterfaceC1579000r5D manager) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(manager, "manager");
        return new ChatChannelLandscapeToolbarBehavior(roomContext, dataCenter, manager);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IRoomChannelService
    public InterfaceC1579000r5D createChatChannelManager(RoomContext roomContext, DataCenter dataCenter, Context context, C1579190r5W config) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        return new ChatChannelManager(roomContext, dataCenter, context, config);
    }
}
