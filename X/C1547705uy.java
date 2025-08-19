package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.chatroom.widget.unionlive.UnionGuestBottomNoticeDialog;
import com.bytedance.android.livesdk.chatroom.widget.unionlive.anchor.AnchorUnionLiveDataContext;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05uy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1547705uy extends MiddlewareRoomWidget implements OnMessageListener {
    public UnionGuestBottomNoticeDialog a;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        IMessageManager iMessageManager;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        IMessageManager iMessageManager;
        RoomContext roomContext;
        InterfaceC1702406ep<InterfaceC1646006Pv> interfaceC1702406epYn1;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        if (this.dataContext != null) {
            AnchorUnionLiveDataContext anchorUnionLiveDataContext = new AnchorUnionLiveDataContext();
            anchorUnionLiveDataContext.cl1(this.dataCenter);
            C1627510sLS c1627510sLS = this.dataContext;
            if ((c1627510sLS instanceof RoomContext) && (roomContext = (RoomContext) c1627510sLS) != null && (interfaceC1702406epYn1 = roomContext.Yn1()) != null) {
                interfaceC1702406epYn1.LIZLLL(anchorUnionLiveDataContext);
            }
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.addMessageListener(MessageType.ROOM_UNION_LIVE_MESSAGE.getWsMethod(), this);
            iMessageManager.addMessageListener(MessageType.UNION_LIVE_NOTICE_MESSAGE.getWsMethod(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        String messageMethod;
        FragmentActivity fragmentActivityIi;
        if (iMessage == null || (messageMethod = iMessage.getMessageMethod()) == null) {
            messageMethod = "";
        }
        if (Intrinsics.areEqual(messageMethod, MessageType.ROOM_UNION_LIVE_MESSAGE.getWsMethod())) {
            C1654906Tg.LIZIZ(this.dataCenter, iMessage);
            return;
        }
        if (!Intrinsics.areEqual(messageMethod, MessageType.UNION_LIVE_NOTICE_MESSAGE.getWsMethod()) || !(iMessage instanceof C1870407Ed)) {
            return;
        }
        C1870407Ed c1870407Ed = (C1870407Ed) iMessage;
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext());
        if (interfaceC1540405tnLIZIZ == null) {
            return;
        }
        if (!interfaceC1540405tnLIZIZ.LP0() && !interfaceC1540405tnLIZIZ.isAudiencePortrait()) {
            return;
        }
        UnionGuestBottomNoticeDialog unionGuestBottomNoticeDialog = this.a;
        if (unionGuestBottomNoticeDialog != null) {
            unionGuestBottomNoticeDialog.dismiss();
            this.a = null;
        }
        InterfaceC1540405tn interfaceC1540405tnLIZIZ2 = C1572805z1.LIZIZ(getComponentContext());
        if (interfaceC1540405tnLIZIZ2 == null || (fragmentActivityIi = interfaceC1540405tnLIZIZ2.ii()) == null) {
            return;
        }
        UnionGuestBottomNoticeDialog unionGuestBottomNoticeDialog2 = new UnionGuestBottomNoticeDialog(fragmentActivityIi, c1870407Ed);
        this.a = unionGuestBottomNoticeDialog2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(unionGuestBottomNoticeDialog2);
    }
}
