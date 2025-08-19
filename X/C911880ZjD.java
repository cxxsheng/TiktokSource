package X;

import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy;
import com.bytedance.android.live.ai.impl.services.AlgorithmServiceRegistry;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZjD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C911880ZjD implements InterfaceC911610Zim, InterfaceC912220Zjl {
    public static final C911880ZjD a = new C911880ZjD();
    public static ScheduledFuture<?> b;
    public static final C911440ZiV c;
    public static volatile long d;
    public static volatile long e;
    public static String f;
    public static String g;
    public static final RunnableC911890ZjE h;

    @Override // X.InterfaceC911610Zim
    public final void LIZ(InferResponse inferResponse) {
    }

    static {
        C911440ZiV value = C911580Zij.LIZ.getValue();
        c = value;
        e = value.LJFF();
        f = "else";
        g = "timer";
        h = RunnableC911890ZjE.a;
    }

    public final void LIZJ() {
        final JSONObject jSONObject;
        if (System.currentTimeMillis() - d < c.LJ()) {
            return;
        }
        d = System.currentTimeMillis();
        String audienceType = f;
        String str = g;
        Intrinsics.checkNotNullParameter(audienceType, "audienceType");
        try {
            jSONObject = new JSONObject().put("type", audienceType).putOpt("trigger_event", str);
            if (Intrinsics.areEqual(audienceType, "anchor")) {
                Intrinsics.checkNotNull(jSONObject);
                LIZIZ(jSONObject);
            }
            Intrinsics.checkNotNull(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ai.im.ser.liv163.liv306", "bup", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            jSONObject = new JSONObject();
        }
        Map<Class<? extends AbstractC911030Zhq>, CoreStrategy<? extends AbstractC911030Zhq, ? extends InferResponse>> map = AlgorithmServiceRegistry.LIZ;
        final String strValueOf = String.valueOf(System.currentTimeMillis());
        AlgorithmServiceRegistry.LIZ(new AbstractC911030Zhq(strValueOf, jSONObject, this) { // from class: X.0Zi7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(strValueOf, this, C911190Zi6.LIZ, jSONObject, false);
                Intrinsics.checkNotNullParameter(strValueOf, "token");
                Intrinsics.checkNotNullParameter(jSONObject, "params");
                Intrinsics.checkNotNullParameter(this, "callback");
            }
        });
    }

    @Override // X.InterfaceC912220Zjl
    public final JSONObject onMessage(JSONObject jSONObject) {
        return onMessage("", jSONObject);
    }

    public static void LIZIZ(JSONObject jSONObject) throws JSONException {
        InterfaceC912590ZkM featureManager;
        InterfaceC639450Ovs pushLiveStream;
        LiveCore liveCore;
        Object feature;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        Object feature2 = null;
        if (iFeatureService != null) {
            featureManager = iFeatureService.getFeatureManager();
        } else {
            featureManager = null;
        }
        IPushStreamService iPushStreamService = (IPushStreamService) ServiceManager.getService(IPushStreamService.class);
        if (iPushStreamService != null && (pushLiveStream = iPushStreamService.getPushLiveStream()) != null && (liveCore = pushLiveStream.getLiveCore()) != null) {
            if (featureManager != null) {
                feature = featureManager.getFeature("real_transport_bitrate", -1);
            } else {
                feature = null;
            }
            jSONObject.putOpt("room_is_open_camera", Boolean.valueOf(liveCore.isCameraRunning())).putOpt("room_is_open_microphone", Boolean.valueOf(liveCore.isMicRunning())).putOpt("is_streaming", Boolean.valueOf(liveCore.isStreaming())).putOpt("real_transport_bitrate", feature);
        }
        if (featureManager != null) {
            feature2 = featureManager.getFeature("app_is_background", Boolean.FALSE);
        }
        jSONObject.putOpt("app_active", feature2);
    }

    @Override // X.InterfaceC912220Zjl
    public final JSONObject onMessage(String methodName, JSONObject jSONObject) throws JSONException {
        InterfaceC912590ZkM featureManager;
        ScheduledFuture<?> scheduledFuture;
        ConcurrentHashMap<String, Object> concurrentHashMapLJI;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        if (jSONObject == null) {
            return null;
        }
        try {
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService != null) {
                featureManager = iFeatureService.getFeatureManager();
            } else {
                featureManager = null;
            }
            Object objOpt = jSONObject.opt("pitaya_features");
            if (objOpt != null && featureManager != null) {
                featureManager.LJIILL("pitaya_features", objOpt, FeatureType.DYNAMIC);
            }
            JSONObject jSONObject2 = new JSONObject();
            if (jSONObject.optBoolean("live_feature_manager")) {
                if (featureManager == null) {
                    concurrentHashMapLJI = null;
                } else {
                    concurrentHashMapLJI = featureManager.LJI(c.LJII());
                }
                jSONObject2.putOpt("live_feature_manager", C599802Fl.LIZIZ(concurrentHashMapLJI));
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("update_request_params");
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("type", "else");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String strOptString2 = jSONObjectOptJSONObject.optString("trigger_event", "");
                f = strOptString;
                g = strOptString2;
            }
            if (jSONObject.optBoolean("anchor_params")) {
                JSONObject jSONObject3 = new JSONObject();
                LIZIZ(jSONObject3);
                jSONObject2.putOpt("anchor_params", jSONObject3);
            }
            if (jSONObject.optBoolean("stop_timer_predict") && (scheduledFuture = b) != null) {
                scheduledFuture.cancel(true);
                b = null;
            }
            if (jSONObject.optBoolean("start_timer_predict")) {
                ScheduledFuture<?> scheduledFuture2 = b;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(true);
                    b = null;
                }
                b = TTExecutors.getScheduledThreadPool().scheduleAtFixedRate(h, jSONObject.optLong("start_timer_predict_delay", e), jSONObject.optLong("start_timer_predict_interval", e), TimeUnit.MILLISECONDS);
            }
            if (jSONObject.optBoolean("start_single_predict")) {
                TTExecutors.getScheduledThreadPool().schedule(RunnableC911900ZjF.a, jSONObject.optLong("start_single_predict_delay", 1000L), TimeUnit.MILLISECONDS);
            }
            return jSONObject2;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.ser.liv163.liv306", "ome", "java/lang/Exception", ProfileManager.VERSION);
            boolean z = C911390ZiQ.LIZ;
            C911390ZiQ.LIZIZ("LiveFeaturePredictManager", "onMessage:");
            return null;
        }
    }
}
