package com.bytedance.android.live.ai.impl.services.innerPredict.business;

import X.AbstractC911030Zhq;
import X.C599802Fl;
import X.C911160Zi3;
import X.C911390ZiQ;
import X.C911800Zj5;
import X.InterfaceC911610Zim;
import X.InterfaceC912590ZkM;
import X.RunnableC911810Zj6;
import com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy;
import com.bytedance.android.live.ai.impl.services.AlgorithmServiceRegistry;
import com.bytedance.android.live.ai.impl.utils.FeatureUtils;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class InnerFirstRoomSlidePredictManager implements IRoomLifecycleObserverAdapter, InterfaceC911610Zim {
    public static Long b;
    public static WeakReference<IRoom> d;
    public static int e;
    public static final InnerFirstRoomSlidePredictManager a = new InnerFirstRoomSlidePredictManager();
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(144));
    public static final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(145));

    @Override // X.InterfaceC911610Zim
    public final void LIZ(InferResponse inferResponse) {
    }

    @Override // com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter
    public final void onRoomBackground() {
        LIZIZ().getClass();
    }

    public static C911800Zj5 LIZIZ() {
        return (C911800Zj5) c.getValue();
    }

    public final void LIZLLL(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!LIZIZ().LIZJ()) {
            return;
        }
        Map<Class<? extends AbstractC911030Zhq>, CoreStrategy<? extends AbstractC911030Zhq, ? extends InferResponse>> map = AlgorithmServiceRegistry.LIZ;
        AlgorithmServiceRegistry.LIZ(new C911160Zi3(String.valueOf(System.currentTimeMillis()), LIZJ(params), this));
    }

    public final JSONObject LIZJ(JSONObject jSONObject) throws JSONException {
        IRoom iRoom;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            JSONObject jSONObjectPutOpt = jSONObject.putOpt("predict_type", LIZIZ().LJ()).putOpt("enter_room_timestamp", b).putOpt("predict_count", Integer.valueOf(e)).putOpt("start_predict_timestamp", Long.valueOf(System.currentTimeMillis()));
            String str = FeatureUtils.a;
            WeakReference<IRoom> weakReference = d;
            if (weakReference != null) {
                iRoom = weakReference.get();
            } else {
                iRoom = null;
            }
            jSONObjectPutOpt.putOpt("room_params", FeatureUtils.LIZLLL(iRoom)).putOpt("user_params", FeatureUtils.LJ()).putOpt("ab_params", C599802Fl.LIZIZ(LIZIZ().LIZ()));
            return jSONObject;
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.ser.inn7.bu.inn16", "gpre7p", "org/json/JSONException", ProfileManager.VERSION);
            boolean z = C911390ZiQ.LIZ;
            C911390ZiQ.LIZIZ("LAI-InnerFirstRoomSlidePredictManager", "get params failed");
            return jSONObject;
        }
    }

    @Override // com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter
    public final void LJL(IRoom room) {
        InterfaceC912590ZkM featureManager;
        Intrinsics.checkNotNullParameter(room, "room");
        if (!LIZIZ().LIZJ()) {
            return;
        }
        if (b == null) {
            List<Integer> listLIZIZ = LIZIZ().LIZIZ();
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            int iIntValue = -1;
            if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                iIntValue = ((Number) featureManager.getFeature("inner_room_index", -1)).intValue();
            }
            if (listLIZIZ != null && (!listLIZIZ.isEmpty()) && !listLIZIZ.contains(Integer.valueOf(iIntValue))) {
                boolean z = C911390ZiQ.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("not in allowed room index list, curIndex: ");
                sb.append(iIntValue);
                sb.append(", allowedPredictRoomIndexList: ");
                sb.append(listLIZIZ);
                C911390ZiQ.LIZLLL("LAI-InnerFirstRoomSlidePredictManager", StringBuilderCache.release(sb));
                return;
            }
        }
        b = Long.valueOf(System.currentTimeMillis());
        d = new WeakReference<>(room);
    }

    @Override // com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter
    public final void onRoomExit(long j, String userId) {
        Long l;
        InterfaceC912590ZkM featureManager;
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (LIZIZ().LIZJ() && (l = b) != null) {
            l.longValue();
            b = null;
            e = 0;
            d = null;
            QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), (RunnableC911810Zj6) f.getValue());
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("live_inner_predict_result_");
                sb.append(LIZIZ().LJ());
                featureManager.removeFeature(StringBuilderCache.release(sb));
                featureManager.removeFeature("predict_will_glissade");
            }
        }
    }
}
