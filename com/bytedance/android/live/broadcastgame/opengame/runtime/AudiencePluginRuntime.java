package com.bytedance.android.live.broadcastgame.opengame.runtime;

import X.AbstractC1465510o8A;
import X.C1463530o4y;
import X.C1465030o7O;
import X.C1465310o7q;
import X.C1465480o87;
import X.C1465500o89;
import X.C1465760o8Z;
import X.C1465930o8q;
import X.C1466010o8y;
import X.C1466120o99;
import X.C1929207aJ;
import X.C1929307aK;
import X.C785600Ul1;
import X.C828130WTw;
import X.InterfaceC1162704Zy;
import X.InterfaceC1465150o7a;
import X.InterfaceC1465420o81;
import X.RunnableC1465470o86;
import X.RunnableC785750UlG;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.channel.receiver.helper.ImAlignHelper;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudExecutor;
import com.bytedance.android.live.broadcastgame.opengame.message.BaseAnchorMessageReceiver;
import com.bytedance.android.live.broadcastgame.opengame.network.outer.GamePlayApi;
import com.bytedance.android.live.broadcastgame.opengame.openapi.AudienceOpenApiImpl;
import com.bytedance.android.live.broadcastgame.opengame.service.AudienceMiniGameIntroCardService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.event.SendCommentResult;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS31S0100100_2;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AudiencePluginRuntime extends OpenApiSupportPluginRuntime {
    public C1466010o8y u;
    public final C1465480o87 v;

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.OpenApiSupportPluginRuntime, X.InterfaceC1466590o9u
    public final void launch() {
        InterfaceC1162704Zy<C828130WTw> interfaceC1162704ZyLl1;
        C828130WTw value;
        super.launch();
        C1929207aJ.w.getClass();
        C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
        if (c1929207aJLIZ != null && (interfaceC1162704ZyLl1 = c1929207aJLIZ.ll1()) != null && (value = interfaceC1162704ZyLl1.getValue()) != null) {
            LJIL(value);
        }
    }

    @Override // X.AbstractC1465400o7z, X.InterfaceC1466590o9u
    public final void start() {
        C1465310o7q.LJFF("AudiencePluginRuntime", "ready to start, init audience open api");
        LJIILLIIL().LJFF(new AudienceOpenApiImpl(LJIIZILJ(), LJIJI(), (CloudExecutor) this.q.getValue()));
        super.start();
        if (this.l) {
            Object obj = LJIIZILJ().getParams().get("is_debug");
            if (!(obj instanceof Boolean)) {
                obj = null;
            }
            if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                LJIIIZ(null);
            }
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.OpenApiSupportPluginRuntime, X.InterfaceC1466590o9u
    public final void stop() {
        InterfaceC1162704Zy<C828130WTw> interfaceC1162704ZyLl1;
        super.stop();
        if (LJIIZILJ().getPluginType() == PluginType.LYNX || LJIIZILJ().getPluginType() == PluginType.SONIC_GAME) {
            AudienceMiniGameIntroCardService.LIZ((AudienceMiniGameIntroCardService) LJIIZILJ().getService(AudienceMiniGameIntroCardService.class), false, true, 1);
        }
        C1929207aJ.w.getClass();
        C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
        if (c1929207aJLIZ != null && (interfaceC1162704ZyLl1 = c1929207aJLIZ.ll1()) != null) {
            interfaceC1162704ZyLl1.setValue(null);
        }
        ((C1465760o8Z) LJIJI()).LJFF();
        C1466010o8y c1466010o8y = this.u;
        if (c1466010o8y == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameMessageChannel");
            c1466010o8y = null;
        }
        c1466010o8y.LIZ.LIZIZ();
        C1465930o8q c1465930o8q = c1466010o8y.LJI;
        c1465930o8q.LIZIZ = null;
        c1465930o8q.LIZ = null;
        C1466120o99 c1466120o99 = c1466010o8y.LJII;
        synchronized (c1466120o99) {
            c1466120o99.LIZ.clear();
        }
        c1466010o8y.LIZLLL.LIZIZ();
        c1466010o8y.LJFF.LJ();
        this.v.LIZ(null);
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.OpenApiSupportPluginRuntime
    public void onEventEnter(AbstractC1465510o8A pluginEvent) {
        Intrinsics.checkNotNullParameter(pluginEvent, "pluginEvent");
        super.onEventEnter(pluginEvent);
        if (pluginEvent instanceof C1465500o89) {
            C1465480o87 c1465480o87 = this.v;
            c1465480o87.LIZIZ = true;
            Runnable runnable = c1465480o87.LIZ;
            if (runnable != null) {
                runnable.run();
            }
            c1465480o87.LIZ(null);
        }
    }

    @Override // X.AbstractC1465400o7z, X.InterfaceC1465010o7M
    public final void passMessage(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.passMessage(data);
        if (data instanceof C828130WTw) {
            LJIL((C828130WTw) data);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.OpenApiSupportPluginRuntime, X.InterfaceC1465010o7M
    public final void LJIIIZ(Map<String, String> map) {
        C1465310o7q.LJFF("AudiencePluginRuntime", "show plugin if boot info is not null, boot info: ", LJIIZILJ().getPluginInfo().LJ);
        this.v.LIZ(new RunnableC1465470o86(this, map));
    }

    @Override // X.AbstractC1465400o7z
    public final PluginContext LJIILIIL(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Context context = this.b;
        DataCenter dataCenter = this.c;
        InterfaceC1465150o7a interfaceC1465150o7a = this.f;
        C1466010o8y c1466010o8y = this.u;
        if (c1466010o8y == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameMessageChannel");
            c1466010o8y = null;
        }
        return new PluginContext(context, dataCenter, interfaceC1465150o7a, this, c1466010o8y, LJIILJJIL(), params, this.e, false, null);
    }

    public final void LJIL(C828130WTw c828130WTw) {
        String str;
        if (LJIIZILJ().getPluginType() == PluginType.LYNX || LJIIZILJ().getPluginType() == PluginType.SONIC_GAME) {
            Object obj = LJIIZILJ().getPluginInfo().LIZLLL.get("OPEN_APP_ICON_URL");
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                str = "";
            }
            if (c828130WTw.LIZ) {
                ((AudienceMiniGameIntroCardService) LJIIZILJ().getService(AudienceMiniGameIntroCardService.class)).LIZIZ(C828130WTw.LIZ(c828130WTw, str, LJIIZILJ().getPluginInfo().LIZJ(), LJIIZILJ().getPluginInfo().LJI, 0, 3829));
            } else {
                AudienceMiniGameIntroCardService.LIZ((AudienceMiniGameIntroCardService) LJIIZILJ().getService(AudienceMiniGameIntroCardService.class), false, false, 3);
            }
        }
    }

    public final void LJJ(long j) {
        C1466010o8y c1466010o8y = this.u;
        if (c1466010o8y == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameMessageChannel");
            c1466010o8y = null;
        }
        Iterator it = ((ArrayList) c1466010o8y.LJIIIIZZ).iterator();
        while (it.hasNext()) {
            ImAlignHelper imAlignHelper = (ImAlignHelper) ((BaseAnchorMessageReceiver) it.next()).c.getValue();
            C785600Ul1 c785600Ul1 = (C785600Ul1) imAlignHelper.LIZJ.getValue();
            if (j == 0) {
                c785600Ul1.getClass();
            } else {
                c785600Ul1.LIZJ = j;
                c785600Ul1.LIZIZ = System.currentTimeMillis();
            }
            while (!((AbstractCollection) imAlignHelper.LIZLLL.getValue()).isEmpty()) {
                RunnableC785750UlG runnableC785750UlG = (RunnableC785750UlG) ((PriorityQueue) imAlignHelper.LIZLLL.getValue()).peek();
                if (runnableC785750UlG.a.LIZ() <= j) {
                    Intrinsics.checkNotNull(runnableC785750UlG);
                    ((PriorityQueue) imAlignHelper.LIZLLL.getValue()).remove(runnableC785750UlG);
                    QmiHandler.removeCallbacks2(imAlignHelper.LIZIZ, runnableC785750UlG);
                    imAlignHelper.LIZ.invoke(runnableC785750UlG.a);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudiencePluginRuntime(Context context, long j, DataCenter dataCenter, C1465030o7O gameIMManager, InterfaceC1465150o7a interfaceC1465150o7a) {
        super(context, dataCenter, j, false, interfaceC1465150o7a, gameIMManager);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(gameIMManager, "gameIMManager");
        this.v = new C1465480o87();
    }

    @Override // X.InterfaceC1465010o7M
    public final void LJIIIIZZ(String schema, PluginType pluginType, Map<String, ? extends Object> params, boolean z, InterfaceC1465420o81 interfaceC1465420o81) {
        String str;
        Long l;
        long jLongValue;
        long jLongValue2;
        String str2;
        Long l2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(pluginType, "pluginType");
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get(Constants.APP_ID);
        C1463530o4y c1463530o4y = null;
        if ((obj instanceof String) && (str = (String) obj) != null) {
            Object obj2 = params.get("game_id");
            if (obj2 instanceof Long) {
                l = (Long) obj2;
            } else {
                l = null;
            }
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            Object obj3 = params.get("conn_id");
            if ((obj3 instanceof Long) && (l2 = (Long) obj3) != null) {
                jLongValue2 = l2.longValue();
            } else {
                jLongValue2 = -1;
            }
            Object obj4 = params.get(Constants.EXTRA_KEY_APP_VERSION);
            if (!(obj4 instanceof String) || (str2 = (String) obj4) == null) {
                str2 = "";
            }
            DataCenter dataCenter = this.c;
            Intrinsics.checkNotNull(dataCenter);
            Room room = (Room) dataCenter.get("data_room", (String) new Room());
            Object obj5 = params.get("game");
            if (obj5 instanceof C1463530o4y) {
                c1463530o4y = (C1463530o4y) obj5;
            }
            if (room.getRoomId() == 0) {
                if (interfaceC1465420o81 != null) {
                    interfaceC1465420o81.onStartFailed("room is null");
                    return;
                }
                return;
            }
            C1465030o7O c1465030o7O = this.n;
            Intrinsics.checkNotNull(room);
            this.u = new C1466010o8y(str, jLongValue2, c1465030o7O, room);
            Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(SendCommentResult.class);
            final AFLambdaS380S0000000_22 aFLambdaS380S0000000_22 = AFLambdaS380S0000000_22.get$arr$(31);
            Disposable disposableSubscribe = observableLIZIZ.filter(new Predicate(aFLambdaS380S0000000_22) { // from class: X.0o88
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS380S0000000_22, "function");
                    this.a = aFLambdaS380S0000000_22;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj6) {
                    return ((Boolean) this.a.invoke(obj6)).booleanValue();
                }
            }).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS31S0100100_2(this, jLongValue2, 2), 288));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.a.LIZ(disposableSubscribe);
            this.k = interfaceC1465420o81;
            if (c1463530o4y != null) {
                c1463530o4y.LIZ();
            }
            LJIJJ(jLongValue, str, str2, schema, pluginType, params, z);
            Disposable disposableSubscribe2 = ((GamePlayApi) LiveClient.get().getService(GamePlayApi.class)).fetchCollectStatus(str, Long.valueOf(jLongValue)).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 624), 288), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(118), 288));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            this.a.LIZ(disposableSubscribe2);
        }
    }
}
