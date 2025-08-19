package X;

import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.broadcast.minigame.BroadcastMiniGameInternalService;
import com.bytedance.android.live.broadcast.minigame.MiniGameStartLiveViewModel;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.message.model.GiftMessage;
import com.bytedance.android.livesdk.utils.RoomMessageParams;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.minigame.MiniGameMessageType;
import com.bytedance.android.livesdkapi.minigame.IMessage;
import com.bytedance.android.livesdkapi.minigame.IMessageModule;
import com.bytedance.android.livesdkapi.minigame.MessageClickListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nvJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457540nvJ implements IMessageModule, InterfaceC1447170nea, OnMessageListener {
    public final MiniGameStartLiveViewModel a;
    public final Room b;
    public final C1448300ngP c;
    public final TransmitHandler d;
    public final C1DHJ e;
    public final List<InterfaceC1457590nvO> f;
    public com.bytedance.android.livesdkapi.minigame.OnMessageListener g;
    public final C1457550nvK h;

    @Override // X.InterfaceC1447170nea
    public final IMessageManager LJIIL() {
        return this.e;
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IMessageModule
    public final MessageClickListener getMessageClickListener() {
        return this.h;
    }

    public static MiniGameMessageType LIZIZ(int i) {
        if (i == MessageType.CHAT.getIntType()) {
            return MiniGameMessageType.CHAT;
        }
        if (i == MessageType.GIFT.getIntType()) {
            return MiniGameMessageType.GIFT;
        }
        if (i == MessageType.GIFT_GROUP.getIntType()) {
            return MiniGameMessageType.GIFT_GROUP;
        }
        if (i == MessageType.REMIND.getIntType()) {
            return MiniGameMessageType.REMIND;
        }
        if (i == MessageType.CONTROL.getIntType()) {
            return MiniGameMessageType.CONTROL;
        }
        if (i == MessageType.MEMBER.getIntType()) {
            return MiniGameMessageType.MEMBER;
        }
        if (i == MessageType.FANS_CLUB.getIntType()) {
            return MiniGameMessageType.FANS_CLUB;
        }
        if (i == MessageType.ROOM.getIntType()) {
            return MiniGameMessageType.ROOM;
        }
        if (i == MessageType.SOCIAL.getIntType()) {
            return MiniGameMessageType.SOCIAL;
        }
        if (i == MessageType.LIKE_MESSAGE.getIntType()) {
            return MiniGameMessageType.LIKE;
        }
        return MiniGameMessageType.CHAT;
    }

    public final void LIZ(String str) {
        C2359291HGy.LIZLLL().sendLog("livesdk_circusee_alarm_msg_close", MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_id", this.a.getRoom().getValue().getOwnerUserIdString()), TuplesKt.to("room_id", this.a.getRoom().getValue().getIdStr()), TuplesKt.to("mini_game_id", this.a.dl1().getValue().getGameId()), TuplesKt.to("game_name", this.a.dl1().getValue().getName()), TuplesKt.to("msg_type", str)), new Object[0]);
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IMessageModule
    public final void setMessageListener(com.bytedance.android.livesdkapi.minigame.OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
        this.e.startMessage();
        boolean z = !Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        String name = ThreadMethodProxy.currentThread().getName();
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start query message, isMain=");
        sb.append(z);
        sb.append(", name=");
        sb.append(name);
        String strRelease = StringBuilderCache.release(sb);
        liveTraceLoggerInst.getClass();
        AbstractC212611182c.LIZ("ttlive_msg", strRelease);
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [X.0nvK] */
    public C1457540nvJ(BroadcastMiniGameInternalService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        Context context = service.c;
        this.a = service.LIZIZ();
        final Room value = service.LIZIZ().getRoom().getValue();
        this.b = value;
        this.c = (C1448300ngP) service.getPushStream();
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "MessageModule_<init>_handler");
        this.d = transmitHandler;
        RoomMessageParams.Builder builder = new RoomMessageParams.Builder();
        builder.setRoomId(value.getId());
        builder.setAnchor(true);
        builder.setMedia(false);
        builder.setRoomTag("timor_game");
        User owner = value.getOwner();
        String idStr = (owner == null || (idStr = owner.getIdStr()) == null) ? "0" : idStr;
        builder.LIZIZ = idStr;
        UserIdCompat.CC.toAwemeUserId(idStr);
        C1DHJ c1dhjLIZ = C1407680mct.LIZ(context, builder.build());
        Intrinsics.checkNotNullExpressionValue(c1dhjLIZ, "config(...)");
        this.e = c1dhjLIZ;
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        c1dhjLIZ.addMessageListener(MessageType.CHAT.getIntType(), this);
        c1dhjLIZ.addMessageListener(MessageType.GIFT.getIntType(), this);
        c1dhjLIZ.addMessageListener(MessageType.GIFT_GROUP.getIntType(), this);
        c1dhjLIZ.addMessageListener(MessageType.REMIND.getIntType(), this);
        c1dhjLIZ.addMessageListener(MessageType.CONTROL.getIntType(), this);
        c1dhjLIZ.addMessageListener(MessageType.MEMBER.getIntType(), this);
        c1dhjLIZ.addMessageListener(MessageType.FANS_CLUB.getIntType(), this);
        c1dhjLIZ.addMessageListener(MessageType.ROOM.getIntType(), this);
        c1dhjLIZ.addMessageListener(MessageType.SOCIAL.getIntType(), this);
        c1dhjLIZ.addMessageListener(MessageType.LIKE_MESSAGE.getIntType(), this);
        arrayList.add(new InterfaceC1457590nvO(value) { // from class: X.0nvh
            public final Room LIZ;

            {
                Intrinsics.checkNotNullParameter(value, "room");
                this.LIZ = value;
            }

            @Override // X.InterfaceC1457590nvO
            public final boolean LIZ(AbstractC1587520rIx<?> textMessage) {
                ILiteGiftProtocol gift;
                Intrinsics.checkNotNullParameter(textMessage, "textMessage");
                T t2 = textMessage.LIZIZ;
                if (t2 != 0 && t2.isCurrentRoom(this.LIZ.getId())) {
                    if (Intrinsics.areEqual(t2.getMessageMethod(), "WebcastGiftMessage")) {
                        GiftMessage giftMessage = (GiftMessage) t2;
                        boolean zIsBannedInChat = giftMessage.isBannedInChat();
                        if (giftMessage.getClientGiftSource() == 1 || (giftMessage.getClientGiftSource() == 0 && C1457800nvj.LIZ.getValue().booleanValue() && giftMessage.getGift() != null)) {
                            gift = giftMessage.getGift();
                        } else {
                            gift = ((IGiftServiceExternal) ServiceManager.LJIIJ(IGiftServiceExternal.class)).findLiteGiftById(giftMessage.getGiftId());
                        }
                        if (gift != null) {
                            if (gift.getRepeat() && giftMessage.getRepeatEnd() == 0) {
                                zIsBannedInChat = true;
                            }
                            if (gift.getType() == 11) {
                            }
                        }
                        return zIsBannedInChat;
                    }
                    return false;
                }
                return true;
            }
        });
        this.h = new MessageClickListener() { // from class: X.0nvK
            @Override // com.bytedance.android.livesdkapi.minigame.MessageClickListener
            public final void onMessageClick(IMessage msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.getMessageType() == MiniGameMessageType.REMIND.getCode()) {
                    int messageSubType = msg.getMessageSubType();
                    if (messageSubType != 2) {
                        if (messageSubType != 3) {
                            if (messageSubType != 4) {
                                if (messageSubType != 15) {
                                    if (messageSubType == 16) {
                                        this.LIZ.LIZ("reform_done");
                                        return;
                                    }
                                    return;
                                } else {
                                    ((C940080aSh) ((IMiddlewareRoomService) ServiceManager.LJIIJ(IRoomService.class)).roomInteractService()).LIZIZ(this.LIZ.b.getId(), null);
                                    return;
                                }
                            }
                            this.LIZ.LIZ("warn");
                            return;
                        }
                        this.LIZ.LIZ("reform_done");
                        return;
                    }
                    this.LIZ.LIZ("reform");
                    ((C940080aSh) ((IMiddlewareRoomService) ServiceManager.LJIIJ(IRoomService.class)).roomInteractService()).LIZIZ(this.LIZ.b.getId(), null);
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0120  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(final com.ss.ugc.live.sdk.message.data.IMessage r12) {
        /*
            Method dump skipped, instructions count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1457540nvJ.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }
}
