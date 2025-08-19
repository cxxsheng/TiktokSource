package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.AbstractC1554105w0;
import X.C04OP;
import X.C1481430oXq;
import X.C1558105we;
import X.C1633706Lc;
import X.C2463709eK;
import X.InterfaceC1537605tL;
import X.InterfaceC1540405tn;
import X.InterfaceC1554905w8;
import X.InterfaceC1572905z2;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livesdk.chatroom.game.GameAbsInteractionDelegate;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class GameDelegateWidget extends MiddlewareRoomWidget implements Observer<KVData>, InterfaceC1537605tL, OnMessageListener {
    public GameAbsInteractionDelegate a;
    public InterfaceC1554905w8 b;
    public InterfaceC1540405tn c;
    public final CompositeDisposable d = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        IHostGameCP iHostGameCP;
        long roomId;
        Room room;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        IMessageManager iMessageManager;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        this.d.dispose();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (iMessageManager = (IMessageManager) dataCenter2.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this);
        }
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZIZ(InterfaceC1537605tL.class);
        }
        GameAbsInteractionDelegate gameAbsInteractionDelegate = this.a;
        if (gameAbsInteractionDelegate != null) {
            gameAbsInteractionDelegate.LIZJ();
        }
        this.a = null;
        InterfaceC1540405tn interfaceC1540405tn = this.c;
        if (interfaceC1540405tn != null && !interfaceC1540405tn.LP0() && (iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class)) != null) {
            InterfaceC1540405tn interfaceC1540405tn2 = this.c;
            if (interfaceC1540405tn2 != null && (room = interfaceC1540405tn2.getRoom()) != null) {
                roomId = room.getRoomId();
            } else {
                roomId = 0;
            }
            iHostGameCP.LLLLZLLLI(roomId);
        }
        this.b = null;
        this.c = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.framework.widget.GameDelegateWidget.onCreate():void");
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Room room;
        if (iMessage instanceof C2463709eK) {
            C2463709eK c2463709eK = (C2463709eK) iMessage;
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && c2463709eK.isCurrentRoom(room.getId()) && C1558105we.LIZ.getValue().LIZ() != 0 && c2463709eK.b >= 1) {
                this.dataCenter.lambda$put$1("data_game_download_message", c2463709eK);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        C04OP c04op;
        int iIntValue;
        String str;
        KVData kVData = (KVData) obj;
        InterfaceC1540405tn interfaceC1540405tn = this.c;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0()) {
            Room room = null;
            if (kVData != null && (key = kVData.getKey()) != null) {
                int iHashCode = key.hashCode();
                if (iHashCode != -1836833765) {
                    if (iHashCode == 1631824572 && key.equals("cmd_video_orientation_changed")) {
                        kVData.getData();
                        return;
                    }
                    return;
                }
                if (!key.equals("cmd_widget_loaded") || (c04op = (C04OP) kVData.getData()) == null || c04op.LIZ) {
                    return;
                }
                GameAbsInteractionDelegate gameAbsInteractionDelegate = this.a;
                if (gameAbsInteractionDelegate != null) {
                    gameAbsInteractionDelegate.LIZ();
                }
                InterfaceC1540405tn interfaceC1540405tn2 = this.c;
                if (interfaceC1540405tn2 == null || !interfaceC1540405tn2.Pr0()) {
                    return;
                }
                if (((Boolean) this.dataCenter.get("data_current_is_preview", (String) Boolean.FALSE)).booleanValue()) {
                    Object obj2 = this.dataCenter.get("data_current_unique_id_preview", (String) 0);
                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                    iIntValue = ((Number) obj2).intValue();
                    str = "PREVIEW";
                } else {
                    Object obj3 = this.dataCenter.get("room_controller_unique_key", (String) 0);
                    Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                    iIntValue = ((Number) obj3).intValue();
                    str = "DEFAULT";
                }
                IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
                if (iHostGameCP == null) {
                    return;
                }
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null) {
                    room = DataCenterExtensionsKt.room(dataCenter);
                }
                iHostGameCP.LLD(context, room, iIntValue, str);
            }
        }
    }

    @Override // X.InterfaceC1537605tL
    public final boolean Dz(AbstractC1554105w0 abstractC1554105w0, C1481430oXq c1481430oXq) {
        GameAbsInteractionDelegate gameAbsInteractionDelegate = this.a;
        if (gameAbsInteractionDelegate != null) {
            return gameAbsInteractionDelegate.LIZIZ(abstractC1554105w0, c1481430oXq);
        }
        return false;
    }
}
