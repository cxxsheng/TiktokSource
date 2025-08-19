package X;

import Y.AConsumerS91S0100000_3;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.ApmTraceEvent;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.model.ConnectPage;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.live.api.RoomStateApi;
import com.bytedance.android.livesdk.message.model.ControlMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS129S1100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.060l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15800060l extends RoomManageWidget {
    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget
    public final void Lg() {
        RxBus.LIZJ().LIZ(new LiveEvent(45));
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget
    public final void zh() {
        InterfaceC1525505rO interfaceC1525505rO = this.e;
        if (interfaceC1525505rO != null) {
            interfaceC1525505rO.setIllegalStatus(false);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        if (!this.k.isDisposed()) {
            this.k.dispose();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget
    public final void Bh() {
        Room room = getRoom();
        if (room != null && room.getStatus() == 3) {
            ControlMessage controlMessageLIZ = C2572909vw.LIZ(room.getId());
            IMessageManager iMessageManagerLJ = C1461740o25.LJ(this.dataCenter);
            if (iMessageManagerLJ != null) {
                Intrinsics.checkNotNull(controlMessageLIZ);
                C1588460rKT.LIZLLL(controlMessageLIZ, PSMessageAction.SYSTEM);
                iMessageManagerLJ.insertMessage(controlMessageLIZ, true);
            }
            RxBus.LIZJ().LIZ(new ApmTraceEvent("roomStatus", "enter api"));
        }
    }

    public final void Fh() {
        InterfaceC1525505rO interfaceC1525505rO = this.e;
        if (interfaceC1525505rO != null) {
            interfaceC1525505rO.setIllegalStatus(true);
        }
        InterfaceC1525505rO interfaceC1525505rO2 = this.e;
        if (interfaceC1525505rO2 != null) {
            C1551605vb c1551605vb = C1551605vb.LIZ;
            interfaceC1525505rO2.LLLILZLLLI(c1551605vb.getValue().LIZJ(), c1551605vb.getValue().LIZ(), c1551605vb.getValue().LIZIZ());
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget
    public final void Ch() {
        EnterRoomExtra roomExtra;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && (roomExtra = interfaceC1540405tn.getRoomExtra()) != null) {
            Boolean bool = (Boolean) this.dataCenter.get("data_connect_page_shown", (String) Boolean.FALSE);
            ConnectPage connectPage = roomExtra.mConnectPage;
            if (!bool.booleanValue() && connectPage != null && !TextUtils.isEmpty(connectPage.schema)) {
                this.dataCenter.lambda$put$1("data_connect_page_shown", Boolean.TRUE);
                try {
                    ILiveService liveService = TTLiveService.getLiveService();
                    if (liveService != null) {
                        liveService.handleSchema(getContext(), Uri.parse(connectPage.schema));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.ui.fra1.w.r.AudienceRoomManageWidget", "tryOpenConnectPage", "java/lang/Throwable", ProfileManager.VERSION);
                    ALogger.throwable(6, "enter_room_connect_page", "failed to open uri $uriString", th);
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        Room room;
        User owner;
        super.onResume();
        if (Intrinsics.areEqual(C15805060q.LIZ.getValue(), Boolean.TRUE) && (room = getRoom()) != null && (owner = room.getOwner()) != null) {
            String userId = owner.getUserId();
            Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
            String idStr = owner.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
            Disposable disposableSubscribe = ((RoomStateApi) LiveClient.get().getService(RoomStateApi.class)).checkUserLiveStatus(userId, "195", null, null, null, null, null, "inner_interval", null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS129S1100000_3(idStr, this, 10), 314), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(371), 314));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.k);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget
    public final void th() {
        boolean zBooleanValue;
        IRoomOthersData roomOthers;
        Long mv;
        Boolean bool;
        super.th();
        Room room = getRoom();
        if (room == null) {
            return;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_broadcast_pause_state_new", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (room.getRoomOthers() != null && room.getMosaicStatus() == 1 && (roomOthers = room.getRoomOthers()) != null && (mv = roomOthers.getMV()) != null && mv.longValue() == 2 && this.e != null && C1551605vb.LIZ.getValue().LIZLLL()) {
            Ah(true, "under mosaic status.");
            if (room.isLiveTypeAudio()) {
                UIUtils.setViewVisibility(this.c, 0);
                return;
            } else {
                Fh();
                UIUtils.setViewVisibility(this.d, 0);
                return;
            }
        }
        if (room.getMosaicStatus() != 1 && !zBooleanValue) {
            return;
        }
        Ah(true, "under mosaic status.");
        if (room.isLiveTypeAudio()) {
            UIUtils.setViewVisibility(this.c, 0);
        } else {
            UIUtils.setViewVisibility(this.d, 0);
        }
    }

    public static void Hh(boolean z) {
        int linkMode;
        HashMap map = new HashMap();
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            linkMode = iInteractService.getLinkMode();
        } else {
            linkMode = 0;
        }
        if (!C270180Abd.LIZ(linkMode, 32) && !C270180Abd.LIZ(linkMode, 8)) {
            if (C270180Abd.LIZ(linkMode, 2)) {
                map.put("interact_function", "audience_connect");
            } else if (C270180Abd.LIZ(linkMode, 4) || C270180Abd.LIZ(linkMode, 64)) {
                map.put("interact_function", "anchor_connect");
            }
        } else {
            map.put("interact_function", "chat_room");
        }
        if (z) {
            map.put("anchor_status", "suspend");
        } else {
            map.put("anchor_status", "background");
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_suspend_reminder_show", map, C274780Aj3.class, Room.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget
    public final void Kg(final C1481430oXq remindMessage) {
        IRoomOthersData roomOthers;
        FrameLayout frameLayoutIy0;
        Intrinsics.checkNotNullParameter(remindMessage, "remindMessage");
        final Room room = getRoom();
        if (room == null) {
            return;
        }
        InterfaceC1558805wl interfaceC1558805wl = this.b;
        if (interfaceC1558805wl != null && (frameLayoutIy0 = interfaceC1558805wl.Iy0()) != null) {
            TimonTransmit.android_view_View_post(frameLayoutIy0, new Runnable() { // from class: X.05w1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (room.isLiveTypeAudio()) {
                        AnchorPauseTipsView anchorPauseTipsView = this.c;
                        if (anchorPauseTipsView != null && anchorPauseTipsView.getVisibility() == 0) {
                            return;
                        }
                        UIUtils.setViewVisibility(this.c, 0);
                        return;
                    }
                    if (this.d == null) {
                        return;
                    }
                    if (C1551605vb.LIZ.getValue().LIZLLL()) {
                        C1481430oXq c1481430oXq = remindMessage;
                        if (c1481430oXq.c >= 2 && c1481430oXq.b == 2) {
                            C15800060l c15800060l = this;
                            if (c15800060l.e != null) {
                                c15800060l.Fh();
                            }
                        }
                    }
                    View view = this.d;
                    if (view == null) {
                        return;
                    }
                    view.setVisibility(0);
                }
            });
        }
        Ah(true, "by live illegal block");
        if (C1551605vb.LIZ.getValue().LIZLLL() && room.getRoomOthers() != null && remindMessage.c >= 2 && remindMessage.b == 2 && (roomOthers = room.getRoomOthers()) != null) {
            roomOthers.setMV(2L);
        }
        room.setMosaicStatus(1);
        AbstractC1554105w0 abstractC1554105w0Jg = Jg();
        if (abstractC1554105w0Jg != null) {
            abstractC1554105w0Jg.LIZ(remindMessage);
        }
        this.dataCenter.lambda$put$1("cmd_force_close_linkin", Boolean.TRUE);
    }

    public final void Ih(boolean z) {
        int iLJIIIIZZ;
        C0C3F videoTalkService;
        AnchorPauseTipsView anchorPauseTipsView = this.c;
        if (anchorPauseTipsView == null) {
            return;
        }
        Integer num = (Integer) this.dataCenter.get("data_link_state", (String) 0);
        ViewGroup.LayoutParams layoutParams = anchorPauseTipsView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
        if (c1593530rSeLIZ != null) {
            layoutParams2.bottomMargin = ((c1593530rSeLIZ.hl1().getValue().intValue() + c1593530rSeLIZ.gl1().getValue().intValue()) - C1621630sBy.LIZJ(74)) / 2;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (videoTalkService = iInteractService.getVideoTalkService()) != null) {
            iLJIIIIZZ = videoTalkService.LJIIIIZZ();
        } else {
            iLJIIIIZZ = 0;
        }
        layoutParams2.rightMargin = C1621630sBy.LIZJ(iLJIIIIZZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(anchorPauseTipsView, layoutParams2);
        Intrinsics.checkNotNull(num);
        if (!C270180Abd.LIZ(num.intValue(), 8) && !C15802060n.LIZJ() && !C15802060n.LIZ() && !C15802060n.LIZIZ() && !C15802060n.LIZLLL()) {
            UIUtils.setViewVisibility(anchorPauseTipsView, 0);
            if (z) {
                Ah(true, "receive pause control msg by anchor suspend.");
            } else {
                Ah(true, "receive pause control msg by anchor background.");
            }
        }
        Hh(z);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget
    public final void vh(ControlMessage message) {
        Text displayText;
        Intrinsics.checkNotNullParameter(message, "message");
        boolean z = false;
        this.f = false;
        AbstractC1554105w0 abstractC1554105w0Jg = Jg();
        if (abstractC1554105w0Jg != null) {
            abstractC1554105w0Jg.LIZIZ(2);
        }
        this.dataCenter.lambda$put$1("data_broadcast_pause_state_new", Boolean.FALSE);
        Room room = getRoom();
        if (room != null) {
            if (room.getMosaicStatus() == 0) {
                Ah(false, "receive resume control msg.");
                UIUtils.setViewVisibility(this.c, 8);
                UIUtils.setViewVisibility(this.d, 8);
                if (this.dataCenter != null) {
                    BroadcastPauseEvent broadcastPauseEvent = new BroadcastPauseEvent();
                    broadcastPauseEvent.LIZ = 3;
                    this.dataCenter.lambda$put$1("data_broadcast_pause_state", broadcastPauseEvent);
                    ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                    if (iLinkServiceExternal != null) {
                        iLinkServiceExternal.notifyPauseStatus(broadcastPauseEvent.LIZ);
                    }
                }
                RxBus.LIZJ().LIZ(new LiveEvent(31));
                final ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(this, 531);
                CommonMessageData baseMessage = message.getBaseMessage();
                if (baseMessage != null && (displayText = baseMessage.getDisplayText()) != null) {
                    AnonymousClass0671.LIZ.getClass();
                    C1596210rWy.LIZIZ.LJ(displayText, null, new C15812060x(0.0f), new InterfaceC1596470rXO() { // from class: X.0685
                        @Override // X.InterfaceC1596470rXO
                        public final void LIZ(IImageModel model) {
                            Intrinsics.checkNotNullParameter(model, "model");
                        }

                        @Override // X.InterfaceC1596470rXO
                        public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                            Intrinsics.checkNotNullParameter(spannable, "spannable");
                            Intrinsics.checkNotNullParameter(info, "info");
                            Function1<String, Unit> function1 = aLambdaS887S0100000_3;
                            String string = spannable.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            function1.invoke(string);
                        }
                    });
                    return;
                }
                Room room2 = getRoom();
                if (room2 != null && room2.isMediaRoom()) {
                    z = true;
                }
                String actionString = message.getActionString(z);
                Intrinsics.checkNotNullExpressionValue(actionString, "getActionString(...)");
                aLambdaS887S0100000_3.invoke(actionString);
                return;
            }
            Ah(true, "receive resume control msg but on mosaic status.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x010f  */
    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uh(com.bytedance.android.livesdk.message.model.ControlMessage r9) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15800060l.uh(com.bytedance.android.livesdk.message.model.ControlMessage):void");
    }
}
