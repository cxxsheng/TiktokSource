package X;

import Y.AConsumerS0S0200200_22;
import Y.AConsumerS109S0100000_22;
import Y.AConsumerS1S0300200_22;
import Y.AConsumerS4S0100100_22;
import android.os.Bundle;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.room.RoomEnterInfo;
import com.bytedance.android.livesdk.chatroom.room.api.RoomManagementRetrofitApi;
import com.bytedance.android.livesdk.chatroom.room.backend.LiveRoomBackendUtils;
import com.bytedance.android.livesdk.chatroom.room.core.config.LiveStartRoomOptUtils;
import com.bytedance.android.livesdk.config.LIVE_BACKEND_COMPATIBLE_OPTIMIZE;
import com.bytedance.android.livesdk.config.LIVE_CHUNK_BACKEND_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_ROOM_BACKEND;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.livesdk.room.utils.RoomEnterInfoExtKt;
import com.bytedance.android.livesdk.utils.EnterOptimizeUtil;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.BackendItem;
import com.bytedance.android.livesdkapi.model.ErrorBackendGeneratedData;
import com.bytedance.qmi.handler.base.QmiHandler;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZyX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921380ZyX extends AbstractC919550Zva implements WeakHandler.IHandler {
    public final long b;
    public final WeakHandler c;
    public Disposable d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;
    public final Bundle i;
    public final String j;
    public final String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public BackendGeneratedData f2696m;

    @Override // X.AbstractC919550Zva
    public final BackendGeneratedData LIZ() {
        return this.f2696m;
    }

    @Override // X.AbstractC919550Zva
    public final long LIZIZ() {
        return this.b;
    }

    @Override // X.AbstractC919550Zva
    public final boolean LIZJ() {
        return this.e;
    }

    @Override // X.AbstractC919550Zva
    public final void LJ() {
        this.f2696m = null;
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = null;
        this.e = false;
        this.f = true;
        QmiHandler.removeCallbacksAndMessages2(this.c, null);
    }

    @Override // X.AbstractC919550Zva
    public final void LIZLLL() {
        Disposable disposableSubscribe;
        String str;
        IBackendHandler shelfInfoBackendHandler;
        IHostLiveLocalLife iHostLiveLocalLife;
        List<IBackendHandler> roomBackendHandlers;
        IBackendHandler featureBackendHandler;
        List<IBackendHandler> backendHandlers;
        if (LIVE_ROOM_BACKEND.INSTANCE.getValue().getEnable() && LIVE_BACKEND_COMPATIBLE_OPTIMIZE.INSTANCE.getValue().booleanValue()) {
            this.f = false;
            IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService != null && (backendHandlers = iRoomModuleService.getBackendHandlers()) != null) {
                Iterator<T> it = backendHandlers.iterator();
                while (it.hasNext()) {
                    LiveRoomBackendUtils.LIZ.tryToRegisterBackendServiceWithSettings((IBackendHandler) it.next());
                }
            }
            Iterator<T> it2 = ((InterfaceC921420Zyb) C1486650ogG.LIZJ(InterfaceC921420Zyb.class)).getRoomBackendHandlers().iterator();
            while (it2.hasNext()) {
                LiveRoomBackendUtils.LIZ.tryToRegisterBackendServiceWithSettings((IBackendHandler) it2.next());
            }
            IDynamicStrategyService iDynamicStrategyService = (IDynamicStrategyService) ServiceManager.getService(IDynamicStrategyService.class);
            if (iDynamicStrategyService != null && (featureBackendHandler = iDynamicStrategyService.getFeatureBackendHandler()) != null) {
                LiveRoomBackendUtils.LIZ.tryToRegisterBackendServiceWithSettings(featureBackendHandler);
            }
            if (EnterOptimizeUtil.LIZ(this.i, this.k, this.j) && (iHostLiveLocalLife = (IHostLiveLocalLife) ServiceManager.getService(IHostLiveLocalLife.class)) != null && (roomBackendHandlers = iHostLiveLocalLife.getRoomBackendHandlers()) != null) {
                Iterator<T> it3 = roomBackendHandlers.iterator();
                while (it3.hasNext()) {
                    LiveRoomBackendUtils.LIZ.tryToRegisterBackendServiceWithSettings((IBackendHandler) it3.next());
                }
            }
            IMiddlewareOpenPlatformAudienceService iMiddlewareOpenPlatformAudienceService = (IMiddlewareOpenPlatformAudienceService) ServiceManager.getService(IMiddlewareOpenPlatformAudienceService.class);
            if (iMiddlewareOpenPlatformAudienceService != null && (shelfInfoBackendHandler = iMiddlewareOpenPlatformAudienceService.getShelfInfoBackendHandler()) != null) {
                LiveRoomBackendUtils.LIZ.tryToRegisterBackendServiceWithSettings(shelfInfoBackendHandler);
            }
            LiveRoomBackendUtils liveRoomBackendUtils = LiveRoomBackendUtils.LIZ;
            liveRoomBackendUtils.updateApiStartTimestamp(this.b, System.currentTimeMillis());
            this.i.putLong("live_backend_roomid", this.b);
            this.e = true;
            if (LIVE_CHUNK_BACKEND_ENABLE.INSTANCE.getValue().booleanValue()) {
                C921520Zyl c921520Zyl = C921520Zyl.a;
                long j = this.b;
                String str2 = this.j;
                String str3 = this.k;
                String str4 = this.l;
                String strCreateEnterRoomBizParams = liveRoomBackendUtils.createEnterRoomBizParams(this.i);
                Bundle bundle = this.i;
                WeakHandler weakHandler = this.c;
                if (weakHandler == null) {
                    c921520Zyl.getClass();
                    disposableSubscribe = null;
                } else {
                    c921520Zyl.getClass();
                    Map<String, String> mapLJ = C921520Zyl.LJ(str2, str3, str4, bundle);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    HashMap map = new HashMap();
                    if (C442650HHg.LIZIZ()) {
                        str = "1.0";
                    } else {
                        str = "enable";
                    }
                    mapLJ.put("chunk_sleep_ms", new SSettingKey<Integer>() { // from class: X.04U7
                    }.getValue().toString());
                    disposableSubscribe = ((RoomManagementRetrofitApi) C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class)).backendRoomV2(str, j, strCreateEnterRoomBizParams, mapLJ).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS1S0300200_22(c921520Zyl, j, weakHandler, map, jCurrentTimeMillis, 0), new AConsumerS109S0100000_22(weakHandler, 266));
                }
            } else {
                C921520Zyl c921520Zyl2 = C921520Zyl.a;
                long j2 = this.b;
                String str5 = this.j;
                String str6 = this.k;
                String str7 = this.l;
                String strCreateEnterRoomBizParams2 = liveRoomBackendUtils.createEnterRoomBizParams(this.i);
                Bundle bundle2 = this.i;
                WeakHandler weakHandler2 = this.c;
                if (weakHandler2 == null) {
                    c921520Zyl2.getClass();
                    disposableSubscribe = null;
                } else {
                    c921520Zyl2.getClass();
                    disposableSubscribe = ((RoomManagementRetrofitApi) C919980ZwH.LIZ().getService(RoomManagementRetrofitApi.class)).backendRoom(j2, strCreateEnterRoomBizParams2, C921520Zyl.LJ(str5, str6, str7, bundle2)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS0S0200200_22(System.currentTimeMillis(), new HashMap(), j2, weakHandler2, 0), new AConsumerS4S0100100_22(j2, weakHandler2, 3));
                }
            }
            this.d = disposableSubscribe;
        }
    }

    public final void LJFF(BackendGeneratedData backendGeneratedData) {
        InterfaceC919580Zvd interfaceC919580Zvd;
        if (backendGeneratedData instanceof ErrorBackendGeneratedData) {
            if (this.f2696m != null) {
                return;
            }
            if (this.f2696m == null) {
                this.f2696m = backendGeneratedData;
                if (backendGeneratedData != null && (interfaceC919580Zvd = this.a) != null) {
                    interfaceC919580Zvd.LIZ(backendGeneratedData);
                    return;
                }
                return;
            }
        }
        if (this.f2696m == null) {
            BackendGeneratedData backendGeneratedData2 = new BackendGeneratedData();
            backendGeneratedData2.logId = backendGeneratedData.logId;
            backendGeneratedData2.traceId = backendGeneratedData.traceId;
            backendGeneratedData2.requestType = backendGeneratedData.requestType;
            this.f2696m = backendGeneratedData2;
            InterfaceC919580Zvd interfaceC919580Zvd2 = this.a;
            if (interfaceC919580Zvd2 != null) {
                interfaceC919580Zvd2.LIZ(backendGeneratedData2);
            }
        }
        BackendGeneratedData backendGeneratedData3 = this.f2696m;
        if (backendGeneratedData3 != null) {
            backendGeneratedData3.roomId = backendGeneratedData.roomId;
            backendGeneratedData3.now = backendGeneratedData.now;
            backendGeneratedData3.localBackendResponseTimeStamp = backendGeneratedData.localBackendResponseTimeStamp;
        }
        Map<Class<?>, BackendItem> backendItemMap = backendGeneratedData.getBackendItemMap();
        Intrinsics.checkNotNullExpressionValue(backendItemMap, "getBackendItemMap(...)");
        for (Map.Entry<Class<?>, BackendItem> entry : backendItemMap.entrySet()) {
            BackendGeneratedData backendGeneratedData4 = this.f2696m;
            if (backendGeneratedData4 != null) {
                backendGeneratedData4.setBackendItem(entry.getKey(), entry.getValue());
            }
            C921400ZyZ c921400ZyZLIZIZ = C921400ZyZ.LIZIZ();
            Class<?> key = entry.getKey();
            BackendItem value = entry.getValue();
            C921580Zyr c921580Zyr = (C921580Zyr) ((HashMap) c921400ZyZLIZIZ.LIZ).get(key);
            if (c921580Zyr == null) {
                c921580Zyr = new C921580Zyr();
                ((HashMap) c921400ZyZLIZIZ.LIZ).put(key, c921580Zyr);
            }
            ObservableEmitter<BackendItem> observableEmitter = c921580Zyr.LIZIZ;
            if (observableEmitter != null) {
                observableEmitter.onNext(value);
                c921580Zyr.LIZLLL = true;
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        boolean z;
        InterfaceC919580Zvd interfaceC919580Zvd;
        if (message != null && message.what == 40) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Object obj = message.obj;
            if ((obj instanceof BackendGeneratedData) && !this.f) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.model.BackendGeneratedData");
                BackendGeneratedData backendGeneratedData = (BackendGeneratedData) obj;
                this.f2696m = backendGeneratedData;
                if (backendGeneratedData != null && (interfaceC919580Zvd = this.a) != null) {
                    interfaceC919580Zvd.LIZ(backendGeneratedData);
                }
                this.e = false;
                return;
            }
        }
        this.h++;
        this.e = false;
        if (message != null) {
            if (message.what == 41) {
                Object obj2 = message.obj;
                if ((obj2 instanceof BackendGeneratedData) && !this.f) {
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.model.BackendGeneratedData");
                    LJFF((BackendGeneratedData) obj2);
                }
            }
            if (message != null) {
                if (message.what == 42) {
                    Object obj3 = message.obj;
                    if ((obj3 instanceof Integer) && !this.f) {
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                        this.g = ((Integer) obj3).intValue();
                    }
                }
                if (message.what == 42) {
                    Object obj4 = message.obj;
                    if ((obj4 instanceof BackendGeneratedData) && !this.f) {
                        this.g = this.h;
                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.model.BackendGeneratedData");
                        LJFF((BackendGeneratedData) obj4);
                    }
                }
                if (message.what == 43) {
                    Object obj5 = message.obj;
                    if ((obj5 instanceof BackendGeneratedData) && !this.f) {
                        this.g = this.h;
                        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.model.BackendGeneratedData");
                        LJFF((BackendGeneratedData) obj5);
                    }
                }
            }
        }
        if (this.h == this.g) {
            BackendGeneratedData backendGeneratedData2 = this.f2696m;
            if (backendGeneratedData2 != null) {
                backendGeneratedData2.hasDataAllEmitted = true;
            }
            C921400ZyZ.LIZIZ().LIZ();
        }
    }

    public C921380ZyX(long j, RoomEnterInfo enterInfo) {
        String liveReason;
        Intrinsics.checkNotNullParameter(enterInfo, "enterInfo");
        this.b = j;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "BackendRoomController_<init>_mHandler");
        this.c = weakHandler;
        this.i = enterInfo.getEnterArgs();
        String enterType = enterInfo.getEnterType();
        Intrinsics.checkNotNullExpressionValue(enterType, "<get-enterType>(...)");
        this.j = enterType;
        this.k = RoomEnterInfoExtKt.makeEnterRoomSource(enterInfo);
        if (LiveStartRoomOptUtils.enablePreEnterRoom()) {
            liveReason = enterInfo.getLiveReason();
        } else {
            liveReason = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class).getMap().get("live_reason");
        }
        this.l = liveReason;
    }
}
