package com.bytedance.android.live.ai.impl.services.liveProfileCardPreload;

import X.C599802Fl;
import X.C910210ZgW;
import X.C911390ZiQ;
import X.C935280aKx;
import X.C935350aL4;
import X.InterfaceC911610Zim;
import X.InterfaceC912220Zjl;
import X.InterfaceC912590ZkM;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy;
import com.bytedance.android.live.ai.impl.services.AlgorithmServiceRegistry;
import com.bytedance.android.live.ai.impl.services.liveProfileCardPreload.ProfileCardPreloadPredictManager;
import com.bytedance.android.live.ai.impl.utils.FeatureUtils;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class ProfileCardPreloadPredictManager implements InterfaceC911610Zim, InterfaceC912220Zjl {
    public static final ProfileCardPreloadPredictManager a = new ProfileCardPreloadPredictManager();
    public static final boolean b;
    public static final Map<String, Object> c;

    @Override // X.InterfaceC911610Zim
    public final void LIZ(InferResponse inferResponse) {
    }

    static {
        C910210ZgW c910210ZgW = C910210ZgW.LIZ;
        b = c910210ZgW.getValue().LIZIZ();
        c = c910210ZgW.getValue().LIZ();
    }

    @Override // X.InterfaceC912220Zjl
    public final JSONObject onMessage(JSONObject jSONObject) {
        return onMessage("", jSONObject);
    }

    public final void LIZJ(final JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!b) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.0Zgp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<Class<? extends AbstractC911030Zhq>, CoreStrategy<? extends AbstractC911030Zhq, ? extends InferResponse>> map = AlgorithmServiceRegistry.LIZ;
                AlgorithmServiceRegistry.LIZ(new AbstractC911030Zhq(String.valueOf(System.currentTimeMillis()), ProfileCardPreloadPredictManager.a.LIZIZ(params)) { // from class: X.0Zgq
                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        ProfileCardPreloadPredictManager callback = ProfileCardPreloadPredictManager.a;
                        Intrinsics.checkNotNullParameter(token, "token");
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        super(token, callback, "aweme_live_profile_card_preload", params);
                    }
                });
            }
        };
        C935280aKx c935280aKx = C935280aKx.LIZ;
        C935350aL4.LIZ("ProfileCardPreloadPredictManager", runnable, new ALambdaS837S0100000_6(runnable, 15));
    }

    public final JSONObject LIZIZ(JSONObject jSONObject) throws JSONException {
        IRoom iRoom;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            JSONObject jSONObjectPutOpt = jSONObject.putOpt("start_predict_timestamp", Long.valueOf(System.currentTimeMillis()));
            String str = FeatureUtils.a;
            Object objOpt = jSONObject.opt("room_params");
            if (objOpt instanceof IRoom) {
                iRoom = (IRoom) objOpt;
            } else {
                iRoom = null;
            }
            jSONObjectPutOpt.putOpt("room_params", FeatureUtils.LIZLLL(iRoom)).putOpt("user_params", FeatureUtils.LJ()).putOpt("ab_params", C599802Fl.LIZIZ(c));
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.liv138.pro93", "gpre7p", "org/json/JSONException", ProfileManager.VERSION);
            boolean z = C911390ZiQ.LIZ;
            C911390ZiQ.LIZIZ("ProfileCardPreloadPredictManager", "get params failed");
            return jSONObject;
        }
    }

    @Override // X.InterfaceC912220Zjl
    public final JSONObject onMessage(String methodName, JSONObject jSONObject) throws JSONException {
        boolean z;
        ConcurrentHashMap<String, Object> concurrentHashMapLJI;
        InterfaceC912590ZkM featureManager;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        if (!b) {
            return null;
        }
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
                jSONObject2.putOpt("predict_params", LIZIZ(null));
            }
            return jSONObject2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.liv138.pro93", "ome", "java/lang/Exception", ProfileManager.VERSION);
            boolean z3 = C911390ZiQ.LIZ;
            C911390ZiQ.LIZIZ("ProfileCardPreloadPredictManager", "onMessage:");
            return null;
        }
    }
}
