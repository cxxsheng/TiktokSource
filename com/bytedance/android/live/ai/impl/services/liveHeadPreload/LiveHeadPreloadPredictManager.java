package com.bytedance.android.live.ai.impl.services.liveHeadPreload;

import X.C2359291HGy;
import X.C630990OiE;
import X.C910330Zgi;
import X.C910390Zgo;
import X.C911390ZiQ;
import X.InterfaceC595702Dw;
import X.InterfaceC911610Zim;
import X.InterfaceC912590ZkM;
import X.InterfaceC912780Zkf;
import X.RunnableC910350Zgk;
import X.RunnableC910370Zgm;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.Calendar;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveHeadPreloadPredictManager implements InterfaceC911610Zim, InterfaceC912780Zkf, IRoomLifecycleObserverAdapter, InterfaceC595702Dw {
    public static final LiveHeadPreloadPredictManager a;
    public static final Lazy b;
    public static final Lazy c;
    public static volatile JSONObject d;
    public static volatile Bundle e;
    public static volatile Long f;
    public static volatile Room g;
    public static volatile boolean h;
    public static volatile long i;
    public static volatile long j;
    public static volatile boolean k;
    public static final RunnableC910350Zgk l;

    /* renamed from: m, reason: collision with root package name */
    public static final RunnableC910370Zgm f5558m;

    @Override // com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter
    public final void onRoomBackground() {
    }

    public static C910330Zgi LJFF() {
        return (C910330Zgi) b.getValue();
    }

    public final boolean LJII() {
        int iLJFF = LJFF().LJFF();
        int iLJ = LJFF().LJ() + 1;
        int iLJ2 = LJ();
        if (iLJFF <= iLJ2 && iLJ2 < iLJ) {
            return true;
        }
        return false;
    }

    public final void LJIIIZ() {
        boolean z = C911390ZiQ.LIZ;
        C911390ZiQ.LIZLLL("LAI-LiveHeadPreloadPredictManager", "resetParams()");
        g = null;
        d = null;
        f = null;
        j = 0L;
        i = 0L;
        e = null;
        h = false;
        k = false;
    }

    public static int LJ() {
        Calendar calendar = Calendar.getInstance();
        C630990OiE.LIZ.getClass();
        calendar.setTimeInMillis(C630990OiE.LIZIZ + System.currentTimeMillis());
        return (calendar.get(11) * 60) + calendar.get(12);
    }

    static {
        InterfaceC912590ZkM featureManager;
        LiveHeadPreloadPredictManager liveHeadPreloadPredictManager = new LiveHeadPreloadPredictManager();
        a = liveHeadPreloadPredictManager;
        b = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(150));
        c = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(149));
        l = RunnableC910350Zgk.a;
        f5558m = RunnableC910370Zgm.a;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJIILLIIL(liveHeadPreloadPredictManager, CollectionsKt__CollectionsJVMKt.listOf("video_play_end"));
        }
    }

    public final void LJIIJ(String str) {
        if (LJFF().LJI()) {
            ToastUtil.centerToast(str);
        }
    }

    public static String LIZLLL(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("aweme_params")) == null || (strOptString = jSONObjectOptJSONObject.optString("enter_from_merge")) == null) {
            return "";
        }
        return strOptString;
    }

    public static String LJI(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("aweme_params")) == null || (strOptString = jSONObjectOptJSONObject.optString("id")) == null) {
            return "";
        }
        return strOptString;
    }

    @Override // X.InterfaceC911610Zim
    public final void LIZ(InferResponse inferResponse) {
        PredictResultStrategy predictPreloadResult;
        if (inferResponse.LIZ && (inferResponse instanceof C910390Zgo) && h) {
            LiveHeadPreloadPredictResultStrategy liveHeadPreloadPredictResultStrategy = ((C910390Zgo) inferResponse).LJFF;
            Boolean boolValueOf = null;
            if (liveHeadPreloadPredictResultStrategy != null) {
                predictPreloadResult = liveHeadPreloadPredictResultStrategy.getPredictPreloadResult();
            } else {
                predictPreloadResult = null;
            }
            boolean z = C911390ZiQ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("predict completed: ");
            if (predictPreloadResult != null) {
                boolValueOf = Boolean.valueOf(predictPreloadResult.getValue());
            }
            sb.append(boolValueOf);
            C911390ZiQ.LIZ("LAI-LiveHeadPreloadPredictManager", StringBuilderCache.release(sb));
            if (predictPreloadResult != null && predictPreloadResult.getValue()) {
                i = predictPreloadResult.getDuration();
                if (g == null) {
                    C911390ZiQ.LIZIZ("LAI-LiveHeadPreloadPredictManager", "room is null when onCompleted");
                }
                GlobalHandler.LIZIZ().postDelayed(l, predictPreloadResult.getStartTime());
                return;
            }
            LJIIIIZZ("predict not preload");
        }
    }

    public final void LIZIZ(String str) {
        IPullStreamService iPullStreamService;
        boolean z = C911390ZiQ.LIZ;
        C911390ZiQ.LIZLLL("LAI-LiveHeadPreloadPredictManager", "doReleaseStream: release stream");
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), l);
        if (f != null && (iPullStreamService = (IPullStreamService) ServiceManager.getService(IPullStreamService.class)) != null) {
            Long l2 = f;
            Intrinsics.checkNotNull(l2);
            ILivePlayerClient livePlayerClient = iPullStreamService.getLivePlayerClient(l2.longValue(), e);
            if (livePlayerClient != null) {
                livePlayerClient.stop();
                livePlayerClient.release();
                if (j > 0) {
                    i = Math.min(System.currentTimeMillis() - j, i);
                    LiveHeadPreloadPredictManager liveHeadPreloadPredictManager = a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("release_");
                    sb.append(str);
                    liveHeadPreloadPredictManager.LJIIIIZZ(StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("release: ");
                    sb2.append(str);
                    liveHeadPreloadPredictManager.LJIIJ(StringBuilderCache.release(sb2));
                }
            }
        }
        LJIIIZ();
    }

    public final void LJIIIIZZ(String str) {
        String string;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("type", str);
        Long l2 = f;
        if (l2 != null) {
            string = l2.toString();
        } else {
            string = null;
        }
        pairArr[1] = TuplesKt.to("room_id", string);
        pairArr[2] = TuplesKt.to("enter_from_merge", LIZLLL(d));
        pairArr[3] = TuplesKt.to("video_id", LJI(d));
        pairArr[4] = TuplesKt.to("stream_duration", String.valueOf(i));
        pairArr[5] = TuplesKt.to("cur_minute", String.valueOf(LJ()));
        iLiveLoggerLIZLLL.sendLog("livesdk_liveai_live_head_preload", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
    }

    @Override // com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter
    public final void LJL(IRoom room) {
        ILivePlayerClient livePlayerClient;
        Intrinsics.checkNotNullParameter(room, "room");
        if (f != null) {
            long id = room.getId();
            Long l2 = f;
            if (l2 != null && id == l2.longValue()) {
                if (j > 0) {
                    i = Math.min(System.currentTimeMillis() - j, i);
                }
                IPullStreamService iPullStreamService = (IPullStreamService) ServiceManager.getService(IPullStreamService.class);
                if (iPullStreamService != null && (livePlayerClient = iPullStreamService.getLivePlayerClient(room.getId(), e)) != null) {
                    livePlayerClient.setPreplayShow(1);
                }
                LJIIIIZZ("reuse");
                LJIIJ("reuse");
                boolean z = C911390ZiQ.LIZ;
                C911390ZiQ.LIZ("LAI-LiveHeadPreloadPredictManager", "onRoomEnter: stream reuse");
                LJIIIZ();
                k = true;
            }
        }
    }

    @Override // com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter
    public final void onRoomExit(long j2, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        k = false;
    }

    @Override // X.InterfaceC912780Zkf
    public final void LIZJ(Object obj, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual(name, "video_play_end") && TextUtils.equals(String.valueOf(obj), LJI(d))) {
            if (!k) {
                boolean z = C911390ZiQ.LIZ;
                C911390ZiQ.LIZ("LAI-LiveHeadPreloadPredictManager", "doReleaseStream video_play_end");
                LIZIZ("video_play_end");
                return;
            }
            LJIIJ("video_play_end & liveHeadClicked");
        }
    }

    @Override // X.InterfaceC595702Dw
    public void onEvent(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (h && !k && Intrinsics.areEqual(eventName, "livesdk_handle_room") && TextUtils.equals(params.get("room_id"), String.valueOf(f))) {
            k = true;
            QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), f5558m);
        }
    }
}
