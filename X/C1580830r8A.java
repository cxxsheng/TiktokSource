package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdk.interactivity.chatchannel.link.ChannelLinkStatusWidget;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r8A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580830r8A extends ChatChannelWidget {
    public View q;
    public long r = -1;
    public ChannelLinkStatusWidget s;

    /* renamed from: t, reason: collision with root package name */
    public C1578570r4W f3451t;
    public C1577100r29 u;

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38d2;
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelWidget, com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        super.onUnload();
        enableSubWidgetManager();
        ChannelLinkStatusWidget channelLinkStatusWidget = this.s;
        if (channelLinkStatusWidget != null) {
            this.subWidgetManager.unload(channelLinkStatusWidget);
        }
        enableSubWidgetManager();
        C1578570r4W c1578570r4W = this.f3451t;
        if (c1578570r4W != null) {
            this.subWidgetManager.unload(c1578570r4W);
        }
        enableSubWidgetManager();
        C1577100r29 c1577100r29 = this.u;
        if (c1577100r29 != null) {
            this.subWidgetManager.unload(c1577100r29);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        super.onInit(objArr);
        this.q = findViewById(R.id.ov__res_0x7f0a6347);
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelWidget
    public final Long Jg(Object[] objArr) {
        long j = this.r;
        if (j > -1) {
            this.r = -1L;
            return Long.valueOf(j);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        super.onLoad(objArr);
        enableSubWidgetManager();
        if (this.s == null) {
            this.s = new ChannelLinkStatusWidget();
            this.subWidgetManager.load(R.id.ov__res_0x7f0a6347, this.s);
        }
        enableSubWidgetManager();
        if (this.f3451t == null) {
            this.f3451t = new C1578570r4W();
            this.subWidgetManager.load(R.id.dcj, this.f3451t);
        }
        enableSubWidgetManager();
        if (this.u == null) {
            this.u = new C1577100r29();
            this.subWidgetManager.load(R.id.comment_container, this.u);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelWidget
    public final void th(Context context, long j, InterfaceC1579180r5V chatChannel, InterfaceC1579000r5D chatManager) {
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
}
