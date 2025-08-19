package com.bytedance.android.livesdk.livead;

import X.C04OK;
import X.C0BVS;
import X.C0BVT;
import X.C1461050o0y;
import X.C1606010rmm;
import X.C1637570sbg;
import X.C1HOL;
import X.C1HOM;
import X.C1HON;
import X.C1HOO;
import X.C2331661G8r;
import X.C2331671G8s;
import X.C2336151GPy;
import X.C2388441IVb;
import X.C941030aUE;
import X.C945080aal;
import X.C945150aas;
import X.InterfaceC1485280oe3;
import Y.AConsumerS138S0100000_51;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livehostapi.business.depend.livead.model.StampSensitiveResponse;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.config.LIVE_MINI_APP_USE_MESSAGE;
import com.bytedance.android.livesdk.floatview.IFloatWindowManager;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class LiveMiniAppService implements ILiveMiniAppService {
    public boolean miniAppShow;

    @Override // com.bytedance.android.livehostapi.business.depend.livead.IMiddlewareLiveMiniAppService
    public boolean getMiniAppActivityState() {
        return this.miniAppShow;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public boolean supportMiniApp() {
        return LiveFlavorUtils.isDouyin;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public void closeFloatWindow() {
        C2388441IVb c2388441IVb = VideoFloatWindowManager.f;
        IFloatWindowManager.DefaultImpls.hideFloatWindow$default(C04OK.LIZ(), false, 1, null);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Map<String, String> getCurrentRoomInfo() {
        Room currentRoom;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
        if (iLiveRoomService != null) {
            currentRoom = iLiveRoomService.getCurrentRoom();
        } else {
            currentRoom = null;
        }
        HashMap map = new HashMap();
        String str = "0";
        if (currentRoom == null) {
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
                str = currentUserIdStr;
            }
            map.put("anchor_id", str);
            return map;
        }
        String strValueOf = String.valueOf(currentRoom.getId());
        if (strValueOf != null) {
            str = strValueOf;
        }
        map.put("room_id", str);
        map.put("anchor_id", currentRoom.getOwnerUserIdString());
        return map;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public void setMiniAppActivityStatue(boolean z) {
        this.miniAppShow = z;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public void updateCommerceCount(int i) {
        if (LIVE_MINI_APP_USE_MESSAGE.INSTANCE.getValue().booleanValue()) {
            ((IHostCommerceServiceLive) ServiceManager.LJIIJ(IHostCommerceServiceLive.class)).notifyPromotionNum(i);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public void changeLiveStreamStatus(int i) {
        if (i != 0) {
            if (i == 1) {
                RxBus.LIZJ().LIZ(new LiveEvent(42));
                return;
            }
            return;
        }
        RxBus.LIZJ().LIZ(new LiveEvent(32));
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Disposable hasChangeCoverAuth(C1HOO<C0BVT> callback) {
        String hostDomain;
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        IHostLiveAd iHostLiveAdLJIILIIL = C1606010rmm.LIZIZ.LJIILIIL();
        if (iHostLiveAdLJIILIIL == null || (hostDomain = iHostLiveAdLJIILIIL.getHostDomain()) == null) {
            hostDomain = "";
        }
        sb.append(hostDomain);
        sb.append("/aweme/v1/microapp/webcast/auth/");
        Observable<C0BVT> observableCheckMiniappAuthList = ((ILiveMiniAppApi) LiveClient.get().getService(ILiveMiniAppApi.class)).checkMiniappAuthList(StringBuilderCache.release(sb));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableCheckMiniappAuthList.compose(new C945080aal()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(callback, (C1HOO<StampSensitiveResponse>) 38), 15), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(callback, (C1HOO<StampSensitiveResponse>) 39), 15));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Disposable deleteStamp(C2331661G8r data, C1HOO<C0BVS> callback) {
        String hostDomain;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        IHostLiveAd iHostLiveAdLJIILIIL = C1606010rmm.LIZIZ.LJIILIIL();
        if (iHostLiveAdLJIILIIL == null || (hostDomain = iHostLiveAdLJIILIIL.getHostDomain()) == null) {
            hostDomain = "";
        }
        sb.append(hostDomain);
        sb.append("/webcast/stamp/delete/");
        String strRelease = StringBuilderCache.release(sb);
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), data.LIZIZ());
        ILiveMiniAppApi iLiveMiniAppApi = (ILiveMiniAppApi) LiveClient.get().getService(ILiveMiniAppApi.class);
        String strValueOf = String.valueOf(data.LIZ());
        Intrinsics.checkNotNull(json);
        Observable<C941030aUE<C0BVS>> observableFilter = iLiveMiniAppApi.deleteStamp(strRelease, strValueOf, json).filter(new C2336151GPy(AFLambdaS388S0000000_30.get$arr$(318)));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableFilter.compose(new C945080aal()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(callback, (C1HOO<StampSensitiveResponse>) 36), 15), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(callback, (C1HOO<StampSensitiveResponse>) 37), 15));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Disposable saveStamp(C2331671G8s data, C1HOO<Object> callback) {
        String hostDomain;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), data.LIZIZ());
        StringBuilder sb = StringBuilderCache.get();
        IHostLiveAd iHostLiveAdLJIILIIL = C1606010rmm.LIZIZ.LJIILIIL();
        if (iHostLiveAdLJIILIIL == null || (hostDomain = iHostLiveAdLJIILIIL.getHostDomain()) == null) {
            hostDomain = "";
        }
        sb.append(hostDomain);
        sb.append("/webcast/stamp/save/");
        String strRelease = StringBuilderCache.release(sb);
        ILiveMiniAppApi iLiveMiniAppApi = (ILiveMiniAppApi) LiveClient.get().getService(ILiveMiniAppApi.class);
        String strValueOf = String.valueOf(data.LIZ());
        Intrinsics.checkNotNull(json);
        Observable<C941030aUE<Object>> observableFilter = iLiveMiniAppApi.saveStamp(strRelease, strValueOf, json).filter(new C2336151GPy((AnonymousClass1) new Function1<C941030aUE<Object>, Boolean>() { // from class: com.bytedance.android.livesdk.livead.LiveMiniAppService.saveStamp.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(C941030aUE<Object> c941030aUE) {
                boolean z;
                C941030aUE<Object> response = c941030aUE;
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.data != null) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableFilter.compose(new C945080aal()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(callback, (C1HOO<StampSensitiveResponse>) 40), 15), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(callback, (C1HOO<StampSensitiveResponse>) 41), 15));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Disposable searchStamp(C1HON request, C1HOO<Object> callback) {
        String hostDomain;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        IHostLiveAd iHostLiveAdLJIILIIL = C1606010rmm.LIZIZ.LJIILIIL();
        if (iHostLiveAdLJIILIIL == null || (hostDomain = iHostLiveAdLJIILIIL.getHostDomain()) == null) {
            hostDomain = "";
        }
        sb.append(hostDomain);
        sb.append("/webcast/stamp/search/");
        Observable<C941030aUE<Object>> observableFilter = ((ILiveMiniAppApi) LiveClient.get().getService(ILiveMiniAppApi.class)).searchStamp(StringBuilderCache.release(sb), request.LIZIZ(), request.LIZ()).filter(new C2336151GPy((C2428051) new Function1<C941030aUE<Object>, Boolean>() { // from class: com.bytedance.android.livesdk.livead.LiveMiniAppService.searchStamp.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(C941030aUE<Object> c941030aUE) {
                boolean z;
                C941030aUE<Object> response = c941030aUE;
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.data != null) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableFilter.compose(new C945080aal()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(callback, (C1HOO<StampSensitiveResponse>) 42), 15), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(callback, (C1HOO<StampSensitiveResponse>) 43), 15));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Disposable selectStamp(C1HOL data, C1HOO<Object> callback) {
        String hostDomain;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        IHostLiveAd iHostLiveAdLJIILIIL = C1606010rmm.LIZIZ.LJIILIIL();
        if (iHostLiveAdLJIILIIL == null || (hostDomain = iHostLiveAdLJIILIIL.getHostDomain()) == null) {
            hostDomain = "";
        }
        sb.append(hostDomain);
        sb.append("/webcast/stamp/selection/");
        Observable<C941030aUE<Object>> observableFilter = ((ILiveMiniAppApi) LiveClient.get().getService(ILiveMiniAppApi.class)).selectStamp(StringBuilderCache.release(sb), data.LIZLLL(), data.LIZJ(), data.LIZ(), data.LIZIZ()).filter(new C2336151GPy((C2428061) new Function1<C941030aUE<Object>, Boolean>() { // from class: com.bytedance.android.livesdk.livead.LiveMiniAppService.selectStamp.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(C941030aUE<Object> c941030aUE) {
                boolean z;
                C941030aUE<Object> response = c941030aUE;
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.data != null) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableFilter.compose(new C945080aal()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(callback, (C1HOO<StampSensitiveResponse>) 44), 15), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(callback, (C1HOO<StampSensitiveResponse>) 45), 15));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Disposable updateStamp(C1HOM data, C1HOO<C0BVS> callback) {
        String hostDomain;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        IHostLiveAd iHostLiveAdLJIILIIL = C1606010rmm.LIZIZ.LJIILIIL();
        if (iHostLiveAdLJIILIIL == null || (hostDomain = iHostLiveAdLJIILIIL.getHostDomain()) == null) {
            hostDomain = "";
        }
        sb.append(hostDomain);
        sb.append("/webcast/stamp/status/update/");
        Observable<C941030aUE<C0BVS>> observableFilter = ((ILiveMiniAppApi) LiveClient.get().getService(ILiveMiniAppApi.class)).updateStamp(StringBuilderCache.release(sb), String.valueOf(data.LIZ()), data.LIZLLL(), data.LIZIZ(), data.LIZJ()).filter(new C2336151GPy(AFLambdaS388S0000000_30.get$arr$(319)));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableFilter.compose(new C945080aal()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(callback, (C1HOO<StampSensitiveResponse>) 46), 15), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(callback, (C1HOO<StampSensitiveResponse>) 47), 15));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Disposable uploadImage(String filePath, C1HOO<C1461050o0y> callback) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        File file = new File(filePath);
        if (!file.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("avatar file don't exists in path ");
            sb.append(filePath);
            new Exception(StringBuilderCache.release(sb));
            callback.onError();
            return null;
        }
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        multipartTypedOutput.addPart("file", new TypedFile("multipart/form-data", file));
        Maybe<C941030aUE<C945150aas>> maybeFilter = ((ILiveMiniAppApi) LiveClient.get().getService(ILiveMiniAppApi.class)).uploadAvatar(multipartTypedOutput).filter(new C2336151GPy(AFLambdaS369S0000000_15.get$arr$(257)));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return maybeFilter.LJI(new C945080aal()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(callback, (C1HOO<StampSensitiveResponse>) 48), 15), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(callback, (C1HOO<StampSensitiveResponse>) 49), 15));
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService
    public Disposable checkSensitiveTitle(Integer num, String str, C1HOO<StampSensitiveResponse> callback) {
        String hostDomain;
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        IHostLiveAd iHostLiveAdLJIILIIL = C1606010rmm.LIZIZ.LJIILIIL();
        if (iHostLiveAdLJIILIIL == null || (hostDomain = iHostLiveAdLJIILIIL.getHostDomain()) == null) {
            hostDomain = "";
        }
        sb.append(hostDomain);
        sb.append("/webcast/stamp/check/");
        Observable<C941030aUE<StampSensitiveResponse>> observableFilter = ((ILiveMiniAppApi) LiveClient.get().getService(ILiveMiniAppApi.class)).checkStamp(StringBuilderCache.release(sb), num, str).filter(new C2336151GPy(AFLambdaS388S0000000_30.get$arr$(317)));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableFilter.compose(new C945080aal()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(callback, (C1HOO<StampSensitiveResponse>) 34), 15), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(callback, (C1HOO<StampSensitiveResponse>) 35), 15));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
