package X;

import com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy;
import com.bytedance.android.live.ai.impl.services.AlgorithmServiceRegistry;
import com.bytedance.android.live.ai.impl.services.innerPredict.business.GiftShowPredictManager;
import com.bytedance.android.live.ai.impl.services.innerPredict.business.InnerFirstRoomSlidePredictManager;
import com.bytedance.android.live.ai.impl.utils.FeatureUtils;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Zj4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C911790Zj4 implements IRoomLifecycleObserverAdapter, InterfaceC912220Zjl {
    public static final C911790Zj4 a;
    public static final List<String> b;

    @Override // com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter
    public final void onRoomBackground() {
        InnerFirstRoomSlidePredictManager.a.onRoomBackground();
    }

    static {
        C911790Zj4 c911790Zj4 = new C911790Zj4();
        a = c911790Zj4;
        b = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"inner_first_room_slide", "gift_show"});
        C912500ZkD.LIZ().LIZIZ("aweme_live_inner_first_room_exit", c911790Zj4);
    }

    @Override // X.InterfaceC912220Zjl
    public final JSONObject onMessage(JSONObject jSONObject) {
        return onMessage("", jSONObject);
    }

    @Override // com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter
    public final void LJL(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        InnerFirstRoomSlidePredictManager.a.LJL(room);
    }

    @Override // com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter
    public final void onRoomExit(long j, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        InnerFirstRoomSlidePredictManager.a.onRoomExit(j, userId);
    }

    public final boolean LIZ(final JSONObject params, final InterfaceC910970Zhk interfaceC910970Zhk) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!b.contains(params.optString("predict_type"))) {
            return false;
        }
        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0Zj3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                IRoom iRoom;
                try {
                    JSONObject jSONObjectPutOpt = params.putOpt("start_predict_timestamp", Long.valueOf(System.currentTimeMillis()));
                    String str = FeatureUtils.a;
                    Object objOpt = params.opt("room_params");
                    if (objOpt instanceof IRoom) {
                        iRoom = (IRoom) objOpt;
                    } else {
                        iRoom = null;
                    }
                    jSONObjectPutOpt.putOpt("room_params", FeatureUtils.LIZLLL(iRoom)).putOpt("user_params", FeatureUtils.LJ());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.inn7.InnerPredictManager$predict$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZIZ("LAI-InnerPredictManager", "get params failed");
                }
                String strOptString = params.optString("predict_type");
                List<String> list = C911790Zj4.b;
                if (Intrinsics.areEqual(strOptString, list.get(0))) {
                    InnerFirstRoomSlidePredictManager.a.LIZLLL(params);
                    return;
                }
                if (!Intrinsics.areEqual(strOptString, list.get(1))) {
                    return;
                }
                GiftShowPredictManager giftShowPredictManager = GiftShowPredictManager.a;
                JSONObject params2 = params;
                InterfaceC910970Zhk interfaceC910970Zhk2 = interfaceC910970Zhk;
                Intrinsics.checkNotNullParameter(params2, "params");
                Lazy lazy = GiftShowPredictManager.c;
                if (!((C911770Zj2) lazy.getValue()).LIZIZ()) {
                    return;
                }
                GiftShowPredictManager.b.put(Long.valueOf(params2.optLong("start_predict_timestamp")), new WeakReference<>(interfaceC910970Zhk2));
                params2.putOpt("ab_params", C599802Fl.LIZIZ(((C911770Zj2) lazy.getValue()).LIZ()));
                Map<Class<? extends AbstractC911030Zhq>, CoreStrategy<? extends AbstractC911030Zhq, ? extends InferResponse>> map = AlgorithmServiceRegistry.LIZ;
                AlgorithmServiceRegistry.LIZ(new C911160Zi3(String.valueOf(System.currentTimeMillis()), params2, giftShowPredictManager));
            }
        });
        return true;
    }

    @Override // X.InterfaceC912220Zjl
    public final JSONObject onMessage(String methodName, JSONObject jSONObject) throws JSONException {
        String strOptString;
        boolean z;
        ConcurrentHashMap<String, Object> concurrentHashMapLJI;
        InterfaceC912590ZkM featureManager;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        if (jSONObject != null) {
            strOptString = jSONObject.optString("predict_type");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, "inner_first_room_slide")) {
            InnerFirstRoomSlidePredictManager innerFirstRoomSlidePredictManager = InnerFirstRoomSlidePredictManager.a;
            if (InnerFirstRoomSlidePredictManager.LIZIZ().LIZJ()) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    boolean z2 = false;
                    if (jSONObject != null && jSONObject.optBoolean("live_feature_manager")) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                            concurrentHashMapLJI = featureManager.LJI(true);
                        } else {
                            concurrentHashMapLJI = null;
                        }
                        jSONObject2.putOpt("live_feature_manager", C599802Fl.LIZIZ(concurrentHashMapLJI));
                    }
                    if (jSONObject != null && jSONObject.optBoolean("predict_params")) {
                        z2 = true;
                    }
                    if (z2) {
                        jSONObject2.putOpt("predict_params", innerFirstRoomSlidePredictManager.LIZJ(null));
                    }
                    return jSONObject2;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.inn7.bu.inn16", "ome", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z3 = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZIZ("LAI-InnerFirstRoomSlidePredictManager", "onMessage:");
                }
            }
        }
        return null;
    }
}
