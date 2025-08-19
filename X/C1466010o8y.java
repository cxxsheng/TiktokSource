package X;

import Y.AFunctionS463S0100000_30;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.opengame.message.BaseAnchorMessageReceiver;
import com.bytedance.android.live.broadcastgame.opengame.network.AudienceGameNetApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.network.model.OpenPlatformRespExtra;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.OpenGameAnchorMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0o8y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466010o8y implements InterfaceC1466200o9H {
    public final /* synthetic */ C1428370nAG LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final C1465030o7O LIZLLL;
    public final Room LJ;
    public final C1466030o90 LJFF;
    public final C1465930o8q LJI;
    public final C1466120o99 LJII;
    public final List<BaseAnchorMessageReceiver<?>> LJIIIIZZ;

    @Override // X.InterfaceC1466200o9H
    public final <T extends InterfaceC1390105Pk> Observable<T> LIZ(Class<T> messageType) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        return this.LJFF.LJI(messageType);
    }

    public C1466010o8y(String appId, long j, C1465030o7O gameIMManager, Room room) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(gameIMManager, "gameIMManager");
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZ = new C1428370nAG();
        this.LIZIZ = appId;
        this.LIZJ = j;
        this.LIZLLL = gameIMManager;
        this.LJ = room;
        C1466030o90 c1466030o90 = new C1466030o90();
        this.LJFF = c1466030o90;
        C1465930o8q c1465930o8q = new C1465930o8q();
        this.LJI = c1465930o8q;
        C1466120o99 c1466120o99 = new C1466120o99();
        this.LJII = c1466120o99;
        ArrayList arrayList = new ArrayList();
        this.LJIIIIZZ = arrayList;
        C1465310o7q.LJFF("AudienceGameMessageChannel", "init AudienceGameMessageChannel");
        c1466030o90.LIZLLL(C1466130o9A.class, new AbstractC1466160o9D<C1466130o9A>() { // from class: X.0o94
            @Override // X.AbstractC1466160o9D
            public final Observable LIZ(InterfaceC1390105Pk interfaceC1390105Pk) throws JSONException {
                C1466130o9A message = (C1466130o9A) interfaceC1390105Pk;
                Intrinsics.checkNotNullParameter(message, "message");
                Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                AudienceGameNetApi audienceGameNetApi = (AudienceGameNetApi) C1458540nwv.LIZ().LIZ(AudienceGameNetApi.class);
                long j2 = message.LIZIZ;
                String str = message.LIZ;
                String str2 = message.LIZLLL;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Constants.APP_ID, message.LIZ);
                jSONObject.put("room_id", message.LIZIZ);
                jSONObject.put("conn_id", message.LIZJ);
                Observable<C1430760nE7<Object, OpenPlatformRespExtra>> observableSendMessageToAnchor = audienceGameNetApi.sendMessageToAnchor(j2, str, str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable map = observableSendMessageToAnchor.compose(new C945080aal()).map(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(108), 13));
                Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                return map;
            }
        });
        c1466030o90.LIZIZ(c1465930o8q);
        c1466030o90.LIZIZ(c1466120o99);
        c1465930o8q.LIZ = appId;
        c1465930o8q.LIZIZ = Long.valueOf(j);
        IMessageManager value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, room.getRoomId(), 1);
        if (roomContextLIZLLL != null && (interfaceC1702406epLJIIL = roomContextLIZLLL.LJIIL()) != null) {
            value = interfaceC1702406epLJIIL.getValue();
        }
        final IMessageManager iMessageManagerLIZ = gameIMManager.LIZ(false);
        BaseAnchorMessageReceiver<C1466110o98> baseAnchorMessageReceiver = new BaseAnchorMessageReceiver<C1466110o98>(iMessageManagerLIZ) { // from class: X.0o95
            @Override // com.bytedance.android.live.broadcastgame.opengame.message.BaseAnchorMessageReceiver
            public final int LIZIZ() {
                return MessageType.OPEN_GAME_ANCHOR_MESSAGE.getIntType();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(iMessageManagerLIZ);
                Intrinsics.checkNotNullParameter(iMessageManagerLIZ, "messageManager");
            }

            @Override // com.bytedance.android.live.broadcastgame.opengame.message.BaseAnchorMessageReceiver
            public final boolean LIZLLL(IMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
                if ((message instanceof OpenGameAnchorMessage) && ((OpenGameAnchorMessage) message).b == 2) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.broadcastgame.opengame.message.BaseAnchorMessageReceiver
            public final Long LIZJ(IMessage message) {
                String str;
                Intrinsics.checkNotNullParameter(message, "message");
                Long lValueOf = null;
                if ((message instanceof OpenGameAnchorMessage) && (str = ((OpenGameAnchorMessage) message).d) != null) {
                    try {
                        lValueOf = Long.valueOf(LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str).optLong("time_stamp"));
                        return lValueOf;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.mes.bas19", "gtista8", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                return lValueOf;
            }

            @Override // com.bytedance.android.live.broadcastgame.opengame.message.BaseAnchorMessageReceiver
            public final C1466110o98 LJ(IMessage message) {
                String str;
                Intrinsics.checkNotNullParameter(message, "message");
                if ((message instanceof OpenGameAnchorMessage) && (str = ((OpenGameAnchorMessage) message).d) != null) {
                    try {
                        JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str);
                        String strOptString = rawSeiJsonObject.optString(Constants.APP_ID, "");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        return new C1466110o98(rawSeiJsonObject.optLong("room_id", 0L), rawSeiJsonObject.optLong("seq", 0L), strOptString, ((OpenGameAnchorMessage) message).c, "", rawSeiJsonObject.optLong("conn_id", 0L), ((OpenGameAnchorMessage) message).b);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.mes.anc76", "unpacme", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
                return null;
            }
        };
        arrayList.add(baseAnchorMessageReceiver);
        c1466030o90.LIZJ(C1466110o98.class, baseAnchorMessageReceiver);
        c1466030o90.LIZJ(C1389905Pi.class, new C0ATU(iMessageManagerLIZ));
        c1466030o90.LIZJ(C267450ATk.class, new C267440ATj(value));
    }
}
