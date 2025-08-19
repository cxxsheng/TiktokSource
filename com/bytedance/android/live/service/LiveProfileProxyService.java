package com.bytedance.android.live.service;

import X.AbstractC1461890o2K;
import X.C0BZZ;
import X.C1455290nrg;
import X.C1461940o2P;
import X.C1478510oT8;
import X.C1478550oTC;
import X.C1478790oTa;
import X.C1484500ocn;
import X.C1484510oco;
import X.C1484520ocp;
import X.C1484530ocq;
import X.C1484540ocr;
import X.C1484550ocs;
import X.C1484560oct;
import X.C1484570ocu;
import X.C1484580ocv;
import X.C1484590ocw;
import X.C1484610ocy;
import X.C903580ZQb;
import X.InterfaceC1472050oIi;
import X.InterfaceC500720Jdb;
import X.InterfaceC953630aoY;
import X.InterfaceC954720aqJ;
import X.InterfaceC954730aqK;
import X.InterfaceC954750aqM;
import X.InterfaceC954770aqO;
import X.InterfaceC955060aqr;
import X.InterfaceC955630arm;
import X.InterfaceC955680arr;
import X.InterfaceC956550atG;
import X.InterfaceC956560atH;
import X.InterfaceC956570atI;
import X.InterfaceC956580atJ;
import X.InterfaceC956600atL;
import X.InterfaceC956620atN;
import X.InterfaceC956650atQ;
import X.InterfaceC957520aup;
import X.InterfaceC957560aut;
import X.InterfaceC957570auu;
import X.InterfaceC957670av4;
import X.InterfaceC957800avH;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.profile.api.service.ILiveProfileProxyService;
import com.bytedance.android.live.proxy.BroadcastServiceProxy;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.test.network.TestHttpClient;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdkapi.model.PlayerExtraRenderInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.retrofit2.Retrofit;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class LiveProfileProxyService implements ILiveProfileProxyService {
    public final Lazy saaSAdapterServiceCache$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(375));

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC956600atL getSaaSAdapterService() {
        return null;
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC956650atQ getBackToRoomDataUtils() {
        return new InterfaceC956650atQ() { // from class: X.0ocz
            @Override // X.InterfaceC956650atQ
            public final void LIZ() {
            }
        };
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC956570atI getInteractLogUtils() {
        return new InterfaceC956570atI() { // from class: X.0ZzB
            @Override // X.InterfaceC956570atI
            public final String getCurrentPlayModes() {
                return C295200Bat.LIZ();
            }

            @Override // X.InterfaceC956570atI
            public final void o5(Map<String, String> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C295200Bat.LIZIZ(params);
            }
        };
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC1472050oIi getLiveCommonConstants() {
        return new InterfaceC1472050oIi() { // from class: X.0oIh
            @Override // X.InterfaceC1472050oIi
            public final String LIZ() {
                return C1812906we.LIZ("obj/live-android/live_profile_like_digg_anim.webp");
            }
        };
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC957570auu getLiveRoomEventParamUtils() {
        return new InterfaceC957570auu() { // from class: X.0avF
            @Override // X.InterfaceC957570auu
            public final void handleLiveAdExtraData(JSONObject jSONObject) {
                LiveRoomEventParamUtils.handleLiveAdExtraData(jSONObject);
            }
        };
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC956580atJ getAudienceGameContext() {
        return new C1455290nrg();
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC954770aqO getIBroadcastService() {
        return new BroadcastServiceProxy();
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public C0BZZ getIHostCommerceServiceLive() {
        return new C1484500ocn();
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC957560aut getIHostGameCP() {
        return new C1484520ocp();
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC955680arr getIHostLiveLocalLife() {
        return new C1484540ocr();
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC956550atG getIInteractService() {
        return new C1478510oT8();
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC957670av4 getIKtvService() {
        return new C1484580ocv();
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC955060aqr getILiveOntologyInfoManager() {
        return new C1484530ocq();
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC955630arm getILiveVideoFloatWindowService() {
        return new C1484510oco();
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC954730aqK getIMediaLinkOutService() {
        return new C1484560oct();
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC956620atN getIMicRoomService() {
        return new C1484590ocw();
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC953630aoY getIPkAudienceLinkOutServiceProxy() {
        return new C1484550ocs();
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC954720aqJ getLinkPlayerState() {
        return new C1478550oTC();
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC956560atH getLiveSdkLogUtil() {
        return new C1484570ocu();
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC954750aqM getMultiAnchorOutService() {
        return new InterfaceC954750aqM() { // from class: X.0aqT
            @Override // X.InterfaceC954750aqM
            public final boolean LIZ(String str) {
                C175I multiAnchorService = ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getMultiAnchorService();
                if (multiAnchorService != null && multiAnchorService.LIZ(str)) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC957800avH getRoomServiceProxy() {
        return new C1478790oTa();
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public InterfaceC957520aup getVrUtils() {
        return new C1484610ocy();
    }

    private final InterfaceC956600atL getSaaSAdapterServiceCache() {
        return (InterfaceC956600atL) this.saaSAdapterServiceCache$delegate.getValue();
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public boolean isShelfInfoNotNull() {
        AbstractC1461890o2K.d.getClass();
        if (C1461940o2P.LIZIZ() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public String getPlayerUgcRoomUser() {
        ILivePlayerClient iLivePlayerClientPlayer;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        PlayerExtraRenderInfo playerExtraRenderInfoLIZIZ;
        C903580ZQb c903580ZQb;
        ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer = LivePlatformPlayerManager.INSTANCE.curRoomPlayer();
        if (iLivePlatformPlayerCurRoomPlayer != null && (iLivePlayerClientPlayer = iLivePlatformPlayerCurRoomPlayer.player()) != null && (iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClientPlayer.extraRenderController()) != null && (playerExtraRenderInfoLIZIZ = iLivePlayerExtraRenderControllerExtraRenderController.LIZIZ()) != null && (c903580ZQb = playerExtraRenderInfoLIZIZ.LIZLLL) != null) {
            return c903580ZQb.LIZ;
        }
        return null;
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public Disposable registerLiveEventEnd(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(LiveEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(action, (Function0<Unit>) 1014), 441));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public <T> T getTestHttpClientService(Class<T> clz) {
        Retrofit retrofit;
        Object objCreate;
        Intrinsics.checkNotNullParameter(clz, "clz");
        Lazy lazy = TestHttpClient.LIZ;
        Lazy lazy2 = TestHttpClient.LIZ;
        if (!((ConcurrentHashMap) lazy2.getValue()).contains(clz) && (retrofit = (Retrofit) TestHttpClient.LIZJ.getValue()) != null && (objCreate = retrofit.create(clz)) != null) {
            ((ConcurrentHashMap) lazy2.getValue()).putIfAbsent(clz, objCreate);
        }
        T t2 = (T) ((ConcurrentHashMap) lazy2.getValue()).get(clz);
        if (t2 == null) {
            return (T) LiveClient.get().getService(clz);
        }
        return t2;
    }

    @Override // com.bytedance.android.live.profile.api.service.ILiveProfileProxyService
    public void hsLiveAdMocServiceLogEvent(boolean z, String event, String label, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : extra.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null && value != null) {
                linkedHashMap.put(key, value);
            }
        }
        ((InterfaceC500720Jdb) ServiceManager.LJIIJ(InterfaceC500720Jdb.class)).logEvent(z, event, label, linkedHashMap);
    }
}
