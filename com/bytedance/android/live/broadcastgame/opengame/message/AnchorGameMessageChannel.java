package com.bytedance.android.live.broadcastgame.opengame.message;

import X.AbstractC1466160o9D;
import X.C04YG;
import X.C0ATV;
import X.C0ATW;
import X.C0ATX;
import X.C0ATY;
import X.C0ATZ;
import X.C0AZH;
import X.C1428370nAG;
import X.C1462970o44;
import X.C1464280o6B;
import X.C1465030o7O;
import X.C1465310o7q;
import X.C1465780o8b;
import X.C1465830o8g;
import X.C1465920o8p;
import X.C1465930o8q;
import X.C1466030o90;
import X.C1466040o91;
import X.C1466090o96;
import X.C1466110o98;
import X.C1466130o9A;
import X.C1466150o9C;
import X.C1929407aL;
import X.C267350ATa;
import X.C267360ATb;
import X.C267440ATj;
import X.C267450ATk;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1390105Pk;
import X.InterfaceC1465010o7M;
import X.InterfaceC1466200o9H;
import X.InterfaceC639450Ovs;
import Y.AConsumerS115S0100000_28;
import Y.AFunctionS463S0100000_30;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcastgame.api.interactgame.GameLaunchSource;
import com.bytedance.android.live.broadcastgame.channel.ContinuousTimeTicker;
import com.bytedance.android.live.broadcastgame.opengame.network.AnchorGameNetApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.network.model.OpenPlatformRespExtra;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AnchorGameMessageChannel implements InterfaceC1466200o9H {
    public static final /* synthetic */ int LJIILIIL = 0;
    public final /* synthetic */ C1428370nAG LIZ;
    public final InterfaceC639450Ovs LIZIZ;
    public final C1465030o7O LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final long LJFF;
    public final C1464280o6B LJI;
    public final InterfaceC1465010o7M LJII;
    public final C1466030o90 LJIIIIZZ;
    public final C1465780o8b LJIIIZ;
    public final Lazy LJIIJ;
    public boolean LJIIJJI;
    public final C1465930o8q LJIIL;

    public final void LIZIZ() {
        this.LIZ.LIZIZ();
        this.LJIIIIZZ.LJ();
        this.LIZJ.LIZIZ();
        this.LJIIJJI = true;
        UtilityKotlinExtentionsKt.LJIIZILJ(5000L, false, false, new ALambdaS859S0100000_28(this, 8));
    }

    @Override // X.InterfaceC1466200o9H
    public final <T extends InterfaceC1390105Pk> Observable<T> LIZ(Class<T> messageType) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        return this.LJIIIIZZ.LJI(messageType);
    }

    public final void LIZJ(C1465830o8g c1465830o8g, Function3<? super Boolean, ? super String, ? super Boolean, Unit> function3) {
        Disposable disposableSubscribe;
        Observable<C1466150o9C> observableLJFF = this.LJIIIIZZ.LJFF(c1465830o8g);
        if (observableLJFF != null && (disposableSubscribe = observableLJFF.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS503S0200000_30(this, (AnchorGameMessageChannel) function3, (Function3<? super Boolean, ? super String, ? super Boolean, Unit>) 63), 4), new AConsumerS115S0100000_28((Function1) new ALambdaS253S0300000_30(this, (AnchorGameMessageChannel) function3, (Function3<? super Boolean, ? super String, ? super Boolean, Unit>) c1465830o8g, (C1465830o8g) 18), 4))) != null) {
            this.LIZ.LIZ(disposableSubscribe);
        }
    }

    public final void LIZLLL(long j, Integer num) throws JSONException {
        InterfaceC1162204Zt<GameLaunchSource> interfaceC1162204ZtNl1;
        GameLaunchSource value;
        C1462970o44.P.getClass();
        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
        if (c1462970o44LIZ != null && (interfaceC1162204ZtNl1 = c1462970o44LIZ.nl1()) != null && (value = interfaceC1162204ZtNl1.getValue()) != null && value.getSource() == GameLaunchSource.GamePromote.getSource()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Constants.APP_ID, this.LIZLLL);
        jSONObject.put("id", j);
        ((ContinuousTimeTicker) this.LJIIJ.getValue()).LIZ(1000L, new ALambdaS253S0300000_30(jSONObject, this, num, 19));
    }

    public AnchorGameMessageChannel(InterfaceC639450Ovs liveStream, C1465030o7O gameIMManager, String appId, String appVersion, long j, C1464280o6B c1464280o6B, InterfaceC1465010o7M pluginRuntime) {
        DataCenter value;
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1;
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        Intrinsics.checkNotNullParameter(gameIMManager, "gameIMManager");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(pluginRuntime, "pluginRuntime");
        this.LIZ = new C1428370nAG();
        this.LIZIZ = liveStream;
        this.LIZJ = gameIMManager;
        this.LIZLLL = appId;
        this.LJ = appVersion;
        this.LJFF = j;
        this.LJI = c1464280o6B;
        this.LJII = pluginRuntime;
        C1466030o90 c1466030o90 = new C1466030o90();
        this.LJIIIIZZ = c1466030o90;
        this.LJIIIZ = new C1465780o8b();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(5));
        C1465930o8q c1465930o8q = new C1465930o8q();
        this.LJIIL = c1465930o8q;
        C1465310o7q.LJFF("AnchorGameMessageChannel", "init AnchorGameMessageChannel");
        IMessageManager iMessageManagerLIZ = gameIMManager.LIZ(true);
        IMessageManager iMessageManager = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyYl1 = roomContextLIZLLL.yl1()) != null) {
            value = interfaceC1162704ZyYl1.getValue();
            if (value != null) {
                iMessageManager = (IMessageManager) value.get("data_message_manager", (String) null);
            }
        } else {
            value = null;
        }
        c1466030o90.LIZLLL(C1465830o8g.class, new AbstractC1466160o9D<C1465830o8g>() { // from class: X.0o8z
            @Override // X.AbstractC1466160o9D
            public final Observable LIZ(InterfaceC1390105Pk interfaceC1390105Pk) throws JSONException {
                GameLaunchSource value2;
                boolean z;
                int i;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtMl1;
                InterfaceC1162304Zu interfaceC1162304Zu;
                InterfaceC1162204Zt<GameLaunchSource> interfaceC1162204ZtNl1;
                C1465830o8g message = (C1465830o8g) interfaceC1390105Pk;
                Intrinsics.checkNotNullParameter(message, "message");
                C1462970o44.P.getClass();
                C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
                if (c1462970o44LIZ == null || (interfaceC1162204ZtNl1 = c1462970o44LIZ.nl1()) == null || (value2 = interfaceC1162204ZtNl1.getValue()) == null) {
                    value2 = GameLaunchSource.Panel;
                }
                long source = value2.getSource();
                Gson gson = GsonHelper.get();
                message.getClass();
                String json = GsonProtectorUtils.toJson(gson, (Object) null);
                C1462970o44 c1462970o44LIZ2 = C1929407aL.LIZ();
                if (c1462970o44LIZ2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1462970o44LIZ2.B.LIZ(c1462970o44LIZ2, C1462970o44.Q[11])) != null) {
                    interfaceC1162304Zu.setValue(Boolean.TRUE);
                }
                Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                AnchorGameNetApi anchorGameNetApi = (AnchorGameNetApi) C1458540nwv.LIZ().LIZ(AnchorGameNetApi.class);
                long j2 = message.LIZIZ;
                String str = message.LIZ;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(message.LIZ());
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                Intrinsics.checkNotNull(json);
                boolean z2 = message.LJIJ;
                C1462970o44 c1462970o44LIZ3 = C1929407aL.LIZ();
                if (c1462970o44LIZ3 != null && (interfaceC1162204ZtMl1 = c1462970o44LIZ3.ml1()) != null && interfaceC1162204ZtMl1.getValue().booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
                JSONObject jSONObject = new JSONObject();
                if (z) {
                    i = 1;
                } else {
                    i = 2;
                }
                jSONObject.put("display_status", i);
                jSONObject.put("status", 1);
                jSONObject.put("open_url", message.LJII);
                jSONObject.put(Constants.APP_ID, message.LIZ);
                jSONObject.put("save_time", System.currentTimeMillis() / 1000);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "toString(...)");
                JSONObject jSONObject2 = message.LJJI;
                if (jSONObject2 == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                Observable<C1430760nE7<C1474060oLx, OpenPlatformRespExtra>> observableSendAppStart = anchorGameNetApi.sendAppStart(j2, str, source, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, z2, json, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                return observableSendAppStart.compose(new C945080aal()).map(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(110), 12));
            }
        });
        c1466030o90.LIZLLL(C1466110o98.class, new AbstractC1466160o9D<C1466110o98>() { // from class: X.0o93
            @Override // X.AbstractC1466160o9D
            public final Observable LIZ(InterfaceC1390105Pk interfaceC1390105Pk) {
                C1466110o98 message = (C1466110o98) interfaceC1390105Pk;
                Intrinsics.checkNotNullParameter(message, "message");
                Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                Observable<C1430760nE7<Object, OpenPlatformRespExtra>> observableSendMessageToAudience = ((AnchorGameNetApi) C1458540nwv.LIZ().LIZ(AnchorGameNetApi.class)).sendMessageToAudience(message.LIZIZ, message.LIZ, message.LJ, message.LJI, message.LJFF, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(message.LIZ()));
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                return observableSendMessageToAudience.compose(new C945080aal()).map(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(107), 12));
            }
        });
        c1466030o90.LIZLLL(C1465920o8p.class, new AbstractC1466160o9D<C1465920o8p>() { // from class: X.0o92
            @Override // X.AbstractC1466160o9D
            public final Observable LIZ(InterfaceC1390105Pk interfaceC1390105Pk) {
                C1465920o8p message = (C1465920o8p) interfaceC1390105Pk;
                Intrinsics.checkNotNullParameter(message, "message");
                Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                Observable<C1430760nE7<Object, OpenPlatformRespExtra>> observableSendStatusMessage = ((AnchorGameNetApi) C1458540nwv.LIZ().LIZ(AnchorGameNetApi.class)).sendStatusMessage(message.LIZIZ, message.LIZ, message.LJ, message.LJFF, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(message.LIZ()));
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                return observableSendStatusMessage.compose(new C945080aal()).map(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(109), 12));
            }
        });
        c1466030o90.LIZJ(C1466130o9A.class, new C1466040o91(iMessageManagerLIZ));
        c1466030o90.LIZJ(C0ATZ.class, new C0ATW(iMessageManagerLIZ));
        c1466030o90.LIZJ(C267350ATa.class, new C0ATV(iMessageManagerLIZ));
        c1466030o90.LIZJ(C267360ATb.class, new C0ATX(iMessageManagerLIZ));
        c1466030o90.LIZJ(C0AZH.class, new C0ATY(iMessageManagerLIZ));
        c1466030o90.LIZIZ(c1465930o8q);
        if (value != null && iMessageManager != null) {
            c1466030o90.LIZJ(InterfaceC1390105Pk.class, new C1466090o96(iMessageManager, j, true, value));
        }
        c1466030o90.LIZJ(C267450ATk.class, new C267440ATj(iMessageManager));
    }
}
