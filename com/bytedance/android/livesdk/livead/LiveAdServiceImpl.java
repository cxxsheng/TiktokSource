package com.bytedance.android.livesdk.livead;

import X.C04YG;
import X.C1423990n3C;
import X.C1461040o0x;
import X.C1461060o0z;
import X.C1461070o10;
import X.C1606010rmm;
import X.C1637570sbg;
import X.C277080Aml;
import X.C293360BVb;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1414720moF;
import Y.AConsumerS117S0100000_30;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.commerce.LiveAdViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class LiveAdServiceImpl implements ILiveAdService {
    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService
    public boolean canShowLiveAdCardWindow() {
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService
    public boolean canShowLiveAdLandingPageDialogFragment() {
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService
    public void clearAdParamsInLiveContainer() {
        C1423990n3C.LIZ = null;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService
    public HashMap<String, String> initLiveParamsBeforeOpenMiniApp() {
        InterfaceC1162204Zt<Room> room;
        Room value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        HashMap<String, String> mapLJ = C277080Aml.LJ(value);
        mapLJ.put(Scene.SCENE_SERVICE, "025001");
        mapLJ.put("enterFrom", "ad");
        return mapLJ;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService
    public JSONObject getCurrentRoomInfo(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            return new JSONObject(((LiveAdViewModel) ViewModelProviders.of(activity).get(LiveAdViewModel.class)).Yk1().getValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv175.liv603", "gcuroi", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService
    public Disposable commitCardRemove(C1461060o0z cardSwitchRequest, InterfaceC1414720moF<C293360BVb> callback) {
        String hostDomain;
        Intrinsics.checkNotNullParameter(cardSwitchRequest, "cardSwitchRequest");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        IHostLiveAd iHostLiveAdLJIILIIL = C1606010rmm.LIZIZ.LJIILIIL();
        if (iHostLiveAdLJIILIIL == null || (hostDomain = iHostLiveAdLJIILIIL.getHostDomain()) == null) {
            hostDomain = "";
        }
        sb.append(hostDomain);
        sb.append("/aweme/v1/commerce/webcast/card/remove/all/");
        Observable<C293360BVb> observableCommitCardSwitch = ((ILiveAdApi) LiveClient.get().getService(ILiveAdApi.class)).commitCardSwitch(StringBuilderCache.release(sb), cardSwitchRequest.LIZIZ(), cardSwitchRequest.LIZ());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableCommitCardSwitch.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(callback, (InterfaceC1414720moF<C293360BVb>) 1155), 531), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(callback, (InterfaceC1414720moF<C293360BVb>) 1156), 531));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService
    public Disposable getCardCount(C1461070o10 cardCountRequest, InterfaceC1414720moF<C1461040o0x> callback) {
        String hostDomain;
        Intrinsics.checkNotNullParameter(cardCountRequest, "cardCountRequest");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        IHostLiveAd iHostLiveAdLJIILIIL = C1606010rmm.LIZIZ.LJIILIIL();
        if (iHostLiveAdLJIILIIL == null || (hostDomain = iHostLiveAdLJIILIIL.getHostDomain()) == null) {
            hostDomain = "";
        }
        sb.append(hostDomain);
        sb.append("/aweme/v1/commerce/webcast/card/count/");
        Observable<C1461040o0x> cardCount = ((ILiveAdApi) LiveClient.get().getService(ILiveAdApi.class)).getCardCount(StringBuilderCache.release(sb), cardCountRequest.LIZIZ(), cardCountRequest.LIZ());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = cardCount.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(callback, (InterfaceC1414720moF<C293360BVb>) 1157), 531), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(callback, (InterfaceC1414720moF<C293360BVb>) 1158), 531));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService
    public void putAdParamsToLiveContainer(JSONObject adParams, String enterFrom, String roomId) {
        Intrinsics.checkNotNullParameter(adParams, "adParams");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        C1423990n3C.LIZIZ = enterFrom;
        C1423990n3C.LIZJ = roomId;
        C1423990n3C.LIZ = adParams;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService
    public void updateCurrentRoomInfo(FragmentActivity activity, String key, Object value) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        JSONObject currentRoomInfo = getCurrentRoomInfo(activity);
        if (currentRoomInfo != null) {
            currentRoomInfo.put(key, value);
        }
        LiveAdViewModel liveAdViewModel = (LiveAdViewModel) ViewModelProviders.of(activity).get(LiveAdViewModel.class);
        if (currentRoomInfo != null) {
            liveAdViewModel.Yk1().setValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(currentRoomInfo));
        }
    }
}
