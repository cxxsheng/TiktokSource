package com.bytedance.android.livesdk.banner;

import X.C04OR;
import X.C1519305qO;
import X.C1614780s0v;
import X.C1614800s0x;
import X.C1614820s0z;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C1689206ch;
import X.C1795406tp;
import X.C274780Aj3;
import X.C923240a1X;
import X.C936980aNh;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1613830rzO;
import X.InterfaceC1684206bt;
import X.InterfaceC1702406ep;
import X.InterfaceC1927907a6;
import X.InterfaceC918970Zue;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.base.model.message.IInRoomBannerRefreshMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.activity.BannerFullMonitor;
import com.bytedance.android.live.core.backend.BackendSwitchConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.api.IBannerServiceApi;
import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdk.gift.model.IBannerInRoom;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.BackendItem;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS132S0101000_32;
import kotlin.jvm.internal.ALambdaS15S0101100_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class InRoomBannerManager implements OnMessageListener, InterfaceC1684206bt, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int g = 0;
    public long a;
    public boolean b;
    public final BehaviorSubject<C1614780s0v> c;
    public LifecycleOwner d;
    public int e;
    public Disposable f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(this.a, null);
        if (interfaceC1613830rzOLIZJ != null && (interfaceC1702406epLJIIL = interfaceC1613830rzOLIZJ.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.removeMessageListener(this);
        }
        this.d = null;
        ALogger.i("LiveByteSync", "unregister rx bus");
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(this.a, null);
        if (interfaceC1613830rzOLIZJ != null && (interfaceC1702406epLJIIL = interfaceC1613830rzOLIZJ.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.addMessageListener(MessageType.IN_ROOM_BANNER_REFRESH_MESSAGE.getWsMethod(), this);
        }
        ALogger.i("LiveByteSync", "register rx bus");
        this.f = RxBus.LIZJ().LIZIZ(C1614820s0z.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 148), 106));
    }

    public InRoomBannerManager(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = -1L;
        BehaviorSubject<C1614780s0v> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.c = behaviorSubjectCreate;
        this.d = lifecycleOwner;
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    public static void LJ(long j) {
        InterfaceC1591810rPs interfaceC1591810rPsLJFF;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtG2;
        if (!C04OR.LIZ.getValue().LJIIIIZZ && (interfaceC1591810rPsLJFF = C1689206ch.LJFF(j, null)) != null && (interfaceC1162204ZtG2 = interfaceC1591810rPsLJFF.G2()) != null) {
            long jLongValue = interfaceC1162204ZtG2.getValue().longValue();
            if (jLongValue > 0) {
                MiddlewareLiveLogger.inst().sendLog("livesdk_backend_banner_monitor", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("user_time_from_enter", String.valueOf(System.currentTimeMillis() - jLongValue))), IRoom.class, C274780Aj3.class);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        String messageMethod;
        if (iMessage != null) {
            messageMethod = iMessage.getMessageMethod();
        } else {
            messageMethod = null;
        }
        if (TextUtils.equals(messageMethod, C1614800s0x.LIZ) && (iMessage instanceof IInRoomBannerRefreshMessage)) {
            if (((IInRoomBannerRefreshMessage) iMessage).b <= 0) {
                return;
            }
            ((InterfaceC918970Zue) Observable.just(1).delay(new Random().nextInt((int) r5.b), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, iMessage, 40), 106)).as(C1634230sWI.LJFF(this.d))).LIZIZ();
        }
    }

    @Override // X.InterfaceC1684206bt
    public final Observable LIZ(int i, long j) {
        return LJFF(i, Long.valueOf(j));
    }

    public final Observable LJFF(int i, Long l) {
        BehaviorSubject<C1614780s0v> behaviorSubject = this.c;
        final ALambdaS132S0101000_32 aLambdaS132S0101000_32 = new ALambdaS132S0101000_32(l, i, 3);
        Observable<C1614780s0v> observableFilter = behaviorSubject.filter(new Predicate(aLambdaS132S0101000_32) { // from class: X.0s0w
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS132S0101000_32, "function");
                this.a = aLambdaS132S0101000_32;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
        return observableFilter;
    }

    @Override // X.InterfaceC1684206bt
    public final void LIZIZ(Context context, IBannerInRoom banner) {
        IBaseUser currentUser;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(banner, "banner");
        int actionType = banner.getActionType();
        if (actionType != 1) {
            if (actionType != 2) {
                if (actionType != 3) {
                    UrlBuilder urlBuilder = new UrlBuilder(banner.getSchemaUrl());
                    urlBuilder.addParam(MiPushMessage.KEY_TITLE, banner.getTitle());
                    Uri uri = Uri.parse(urlBuilder.build());
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, uri);
                    return;
                }
                ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).buildFullScreenWebPage(context, banner.getSchemaUrl()).setTitle(banner.getTitle()).jump();
                return;
            }
            UrlBuilder urlBuilder2 = new UrlBuilder(banner.getSchemaUrl());
            IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
            if (iMiddlewareUserCenterUser != null && (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) != null) {
                urlBuilder2.addParam("is_first_consume", String.valueOf(C1795406tp.LIZ(currentUser)));
            }
            RxBus.LIZJ().LIZ(new C1519305qO(urlBuilder2.build()));
            return;
        }
        UrlBuilder urlBuilder3 = new UrlBuilder(banner.getSchemaUrl());
        urlBuilder3.addParam(MiPushMessage.KEY_TITLE, banner.getTitle());
        Uri uri2 = Uri.parse(urlBuilder3.build());
        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, uri2);
    }

    public static void LJII(int i, long j, Throwable th) {
        BannerFullMonitor.BannerType bannerType;
        String localizedMessage;
        if (i != 1) {
            if (i != 5) {
                bannerType = BannerFullMonitor.BannerType.OTHER;
            } else {
                bannerType = BannerFullMonitor.BannerType.TOP_RIGHT;
            }
        } else {
            bannerType = BannerFullMonitor.BannerType.BOTTOM_RIGHT;
        }
        String message = null;
        if (th != null) {
            localizedMessage = th.getLocalizedMessage();
        } else {
            localizedMessage = null;
        }
        String strValueOf = String.valueOf(j);
        if (th != null) {
            message = th.getMessage();
        }
        BannerFullMonitor.LIZIZ(-1, localizedMessage, strValueOf, bannerType, message);
    }

    public final void LIZLLL(int i, long j, boolean z) {
        IBannerServiceApi iBannerServiceApi;
        int i2;
        InterfaceC1927907a6 interfaceC1927907a6LJIIIIZZ = C936980aNh.LJIIIIZZ();
        if (interfaceC1927907a6LJIIIIZZ == null || (iBannerServiceApi = (IBannerServiceApi) interfaceC1927907a6LJIIIIZZ.getService(IBannerServiceApi.class)) == null) {
            iBannerServiceApi = (IBannerServiceApi) LiveClient.get().getService(IBannerServiceApi.class);
        }
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        Observable<C941030aUE<BannerInRoomCollection>> observableQueryLiveRoomBanner = iBannerServiceApi.queryLiveRoomBanner(j, i2, this.e);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC918970Zue) observableQueryLiveRoomBanner.compose(new C945080aal()).as(C1634230sWI.LJFF(this.d))).LIZJ(new AConsumerS119S0100000_32((Function1) new ALambdaS15S0101100_32(this, j, i, 0), 106), new AConsumerS119S0100000_32((Function1) new ALambdaS15S0101100_32(this, i, j, 1), 106));
    }

    public static Observable LIZJ(final InRoomBannerManager inRoomBannerManager, final long j, final boolean z) {
        IBannerServiceApi iBannerServiceApi;
        Boolean value;
        int i;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyLJJI;
        BackendSwitchConfig value2;
        ILiveRoomBackendUtils liveRoomBackendUtils;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyLJJI2;
        final int i2 = 0;
        if (j == inRoomBannerManager.a) {
            return inRoomBannerManager.LJFF(0, Long.valueOf(j));
        }
        inRoomBannerManager.a = j;
        inRoomBannerManager.b = z;
        InterfaceC1927907a6 interfaceC1927907a6LJIIIIZZ = C936980aNh.LJIIIIZZ();
        if (interfaceC1927907a6LJIIIIZZ == null || (iBannerServiceApi = (IBannerServiceApi) interfaceC1927907a6LJIIIIZZ.getService(IBannerServiceApi.class)) == null) {
            iBannerServiceApi = (IBannerServiceApi) LiveClient.get().getService(IBannerServiceApi.class);
        }
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(inRoomBannerManager.a, null);
        if (interfaceC1613830rzOLIZJ != null && (interfaceC1162704ZyLJJI2 = interfaceC1613830rzOLIZJ.LJJI()) != null) {
            value = interfaceC1162704ZyLJJI2.getValue();
        } else {
            value = null;
        }
        if (!z && (value2 = LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue()) != null && value2.getBanner() && !Intrinsics.areEqual(value, Boolean.TRUE)) {
            IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService != null && (liveRoomBackendUtils = iRoomModuleService.getLiveRoomBackendUtils()) != null) {
                final IBannerServiceApi iBannerServiceApi2 = iBannerServiceApi;
                final IBannerServiceApi iBannerServiceApi3 = iBannerServiceApi;
                ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils, j, null, BannerInRoomCollection.class, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.banner.InRoomBannerManager$fetch$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                        this.this$0.LJI(iBannerServiceApi2, j, z, i2, false);
                        return Unit.INSTANCE;
                    }
                }, null, new Function3<BannerInRoomCollection, BackendGeneratedData, BackendItem, Unit>() { // from class: com.bytedance.android.livesdk.banner.InRoomBannerManager$fetch$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(BannerInRoomCollection bannerInRoomCollection, BackendGeneratedData backendGeneratedData, BackendItem backendItem) throws JSONException {
                        String logId;
                        BannerInRoomCollection bannerInRoomCollection2 = bannerInRoomCollection;
                        BackendGeneratedData backendGeneratedData2 = backendGeneratedData;
                        BackendItem backendItem2 = backendItem;
                        if (bannerInRoomCollection2 != null) {
                            InRoomBannerManager inRoomBannerManager2 = this.this$0;
                            long j2 = j;
                            int i3 = i2;
                            if (backendGeneratedData2 != null) {
                                logId = backendGeneratedData2.logId;
                                Intrinsics.checkNotNullExpressionValue(logId, "logId");
                            } else {
                                logId = "";
                            }
                            if (backendItem2 != null) {
                                logId = backendItem2.logId;
                                Intrinsics.checkNotNullExpressionValue(logId, "logId");
                            }
                            if (logId.length() > 0) {
                                inRoomBannerManager2.c.onNext(new C1614780s0v(logId, j2, bannerInRoomCollection2, i3));
                                InRoomBannerManager.LJ(j2);
                            }
                        } else {
                            this.this$0.LJI(iBannerServiceApi3, j, z, i2, false);
                        }
                        return Unit.INSTANCE;
                    }
                }, null, inRoomBannerManager.d, null, false, false, false, 3664, null);
            }
            i = 0;
        } else {
            i = 0;
            inRoomBannerManager.LJI(iBannerServiceApi, j, z, 0, true);
        }
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ2 = C1689206ch.LIZJ(inRoomBannerManager.a, null);
        if (interfaceC1613830rzOLIZJ2 != null && (interfaceC1162704ZyLJJI = interfaceC1613830rzOLIZJ2.LJJI()) != null) {
            interfaceC1162704ZyLJJI.setValue(Boolean.TRUE);
        }
        return inRoomBannerManager.LJFF(i, Long.valueOf(j));
    }

    public final void LJI(IBannerServiceApi iBannerServiceApi, final long j, boolean z, final int i, final boolean z2) throws JSONException {
        int i2;
        boolean zBooleanValue;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyLJJI;
        Boolean value;
        if (iBannerServiceApi == null) {
            return;
        }
        if (!z) {
            IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService != null && iRoomModuleService.getLiveRoomBackendMonitor() != null) {
                String roomId = String.valueOf(j);
                InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(this.a, null);
                if (interfaceC1613830rzOLIZJ != null && (interfaceC1162704ZyLJJI = interfaceC1613830rzOLIZJ.LJJI()) != null && (value = interfaceC1162704ZyLJJI.getValue()) != null) {
                    zBooleanValue = value.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                if (LiveInfraSettingKeys.LIVE_BACKEND_TASK_CONFIG.getValue().LIZJ()) {
                    JSONObject jSONObject = new JSONObject();
                    BaseMonitor.LJIILJJIL(jSONObject, "stack_trace", C923240a1X.LJIIZILJ());
                    BaseMonitor.LJIILJJIL(jSONObject, "room_id", roomId);
                    BaseMonitor.LJIILLIIL(jSONObject, "has_init", zBooleanValue);
                    LiveTracingMonitor.LIZLLL("ttlive_banner_backend_fail", LiveTracingMonitor.EventModule.BANNER, LiveTracingMonitor.EventType.SERVER_API_CALL, null, null, jSONObject);
                }
            }
            i2 = 1;
        } else {
            i2 = 2;
        }
        Observable<C941030aUE<BannerInRoomCollection>> observableQueryLiveRoomBanner = iBannerServiceApi.queryLiveRoomBanner(j, i2, this.e);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC918970Zue) observableQueryLiveRoomBanner.compose(new C945080aal()).as(C1634230sWI.LJFF(this.d))).LIZJ(new AConsumerS119S0100000_32((Function1) new Function1<C941030aUE<BannerInRoomCollection>, Unit>() { // from class: com.bytedance.android.livesdk.banner.InRoomBannerManager$queryBannerRequest$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<BannerInRoomCollection> c941030aUE) {
                C941030aUE<BannerInRoomCollection> c941030aUE2 = c941030aUE;
                BehaviorSubject<C1614780s0v> behaviorSubject = this.this$0.c;
                String str = c941030aUE2.logId;
                long j2 = j;
                BannerInRoomCollection data = c941030aUE2.data;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                behaviorSubject.onNext(new C1614780s0v(str, j2, data, i));
                if (z2) {
                    InRoomBannerManager inRoomBannerManager = this.this$0;
                    long j3 = j;
                    inRoomBannerManager.getClass();
                    InRoomBannerManager.LJ(j3);
                }
                return Unit.INSTANCE;
            }
        }, 106), new AConsumerS119S0100000_32((Function1) new ALambdaS15S0101100_32(this, i, j, 2), 106));
    }
}
