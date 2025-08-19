package com.bytedance.android.live.messagewindow.business.widget;

import X.AbstractC1625090sHY;
import X.C06NX;
import X.C07YC;
import X.C1624910sHG;
import X.C1624930sHI;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.liveinteract.api.chatroom.interact.LiveInRoomVideoChangeEvent;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.VideoTalkRoomEvent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.ALambdaS916S0100000_32;

/* loaded from: classes34.dex */
public final class VideoOrLinkShellCardWidget extends LiveRecyclableWidget implements Observer<KVData> {
    public AbstractC1625090sHY a;
    public AbstractC1625090sHY b;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        AbstractC1625090sHY abstractC1625090sHY = this.a;
        if (abstractC1625090sHY != null) {
            Ig(abstractC1625090sHY);
        }
        AbstractC1625090sHY abstractC1625090sHY2 = this.b;
        if (abstractC1625090sHY2 != null) {
            Ig(abstractC1625090sHY2);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    public static void Ig(AbstractC1625090sHY abstractC1625090sHY) {
        if (abstractC1625090sHY.isShowing()) {
            abstractC1625090sHY.dismiss();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C1624910sHG c1624910sHGLIZIZ;
        C06NX c06nxCardBuilder;
        C1624930sHI c1624930sHILIZ;
        C06NX c06nxCardBuilder2;
        C1624930sHI c1624930sHILIZ2;
        if (!C07YC.LIZJ()) {
            return;
        }
        IMsgWindowService iMsgWindowService = (IMsgWindowService) ServiceManager.getService(IMsgWindowService.class);
        C1624910sHG c1624910sHGLIZIZ2 = null;
        if (iMsgWindowService != null && (c06nxCardBuilder2 = iMsgWindowService.cardBuilder()) != null && (c1624930sHILIZ2 = c06nxCardBuilder2.LIZ(new ALambdaS916S0100000_32(this, 24))) != null) {
            c1624910sHGLIZIZ = c1624930sHILIZ2.LIZIZ();
        } else {
            c1624910sHGLIZIZ = null;
        }
        this.a = c1624910sHGLIZIZ;
        IMsgWindowService iMsgWindowService2 = (IMsgWindowService) ServiceManager.getService(IMsgWindowService.class);
        if (iMsgWindowService2 != null && (c06nxCardBuilder = iMsgWindowService2.cardBuilder()) != null && (c1624930sHILIZ = c06nxCardBuilder.LIZ(new ALambdaS916S0100000_32(this, 25))) != null) {
            c1624910sHGLIZIZ2 = c1624930sHILIZ.LIZIZ();
        }
        this.b = c1624910sHGLIZIZ2;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_interact_player_view_change", this);
            dataCenter.observe("cmd_video_talkroom_state_change", this);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != -1130046128) {
                if (iHashCode == -261927283 && key.equals("cmd_video_talkroom_state_change")) {
                    if (kVData != null) {
                        Object data = kVData.getData();
                        if (!(data instanceof VideoTalkRoomEvent)) {
                            data = null;
                        }
                        VideoTalkRoomEvent videoTalkRoomEvent = (VideoTalkRoomEvent) data;
                        if (videoTalkRoomEvent != null && videoTalkRoomEvent.what == 0) {
                            AbstractC1625090sHY abstractC1625090sHY = this.a;
                            if (abstractC1625090sHY != null && (!abstractC1625090sHY.isShowing())) {
                                abstractC1625090sHY.show();
                                return;
                            }
                            return;
                        }
                    }
                    AbstractC1625090sHY abstractC1625090sHY2 = this.a;
                    if (abstractC1625090sHY2 == null) {
                        return;
                    }
                    Ig(abstractC1625090sHY2);
                    return;
                }
                return;
            }
            if (!key.equals("cmd_interact_player_view_change") || kVData == null) {
                return;
            }
            Object data2 = kVData.getData();
            if (!(data2 instanceof LiveInRoomVideoChangeEvent)) {
                data2 = null;
            }
            LiveInRoomVideoChangeEvent liveInRoomVideoChangeEvent = (LiveInRoomVideoChangeEvent) data2;
            if (liveInRoomVideoChangeEvent == null) {
                return;
            }
            if (liveInRoomVideoChangeEvent.isOn()) {
                AbstractC1625090sHY abstractC1625090sHY3 = this.b;
                if (abstractC1625090sHY3 == null || !(!abstractC1625090sHY3.isShowing())) {
                    return;
                }
                abstractC1625090sHY3.show();
                return;
            }
            AbstractC1625090sHY abstractC1625090sHY4 = this.b;
            if (abstractC1625090sHY4 == null) {
                return;
            }
            Ig(abstractC1625090sHY4);
        }
    }
}
