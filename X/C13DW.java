package X;

import X.C13DY;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.locallife.aweme.groupon.ai.NearbyClientAiBusiness;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.bytedance.pitaya.api.feature.IKVStore;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.common.ai.NearbyClientAiManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.net.URLEncoder;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13DW, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13DW implements InterfaceC977630bRG {
    public static IKVStore LIZ;

    public final void LIZIZ(long j, String str, final String str2, final JSONObject jSONObject, final Map<String, String> map) {
        final long jCurrentTimeMillis = System.currentTimeMillis() - j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("featureCollection = ");
        sb.append(str);
        sb.append(", ");
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("usedTime = ");
        sb2.append(jCurrentTimeMillis);
        sb2.append("ms, ");
        StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("result = ");
        sb3.append(jSONObject);
        sb3.append(", ");
        StringBuilderCache.release(sb3);
        Schedulers.computation().scheduleDirect(new Runnable() { // from class: X.025R
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                Object objCreateFailure;
                C13DW c13dw = this.a;
                String strValueOf = String.valueOf(jCurrentTimeMillis);
                JSONObject jSONObject2 = jSONObject;
                String str3 = str2;
                Map<String, String> map2 = map;
                c13dw.getClass();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("used_time", strValueOf);
                if (jSONObject2 != null) {
                    z = true;
                } else {
                    z = false;
                }
                eventMapBuilderNewBuilder.appendParam("has_init", Boolean.valueOf(z));
                if (jSONObject2 != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)) != null) {
                    eventMapBuilderNewBuilder.appendParam("character_length", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length());
                    try {
                        eventMapBuilderNewBuilder.appendParam("urlencoded_length", URLEncoder.encode(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "UTF-8").length());
                        objCreateFailure = eventMapBuilderNewBuilder;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.ai.lif49", "mcol1i", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
                eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str3);
                if (map2 != null) {
                    eventMapBuilderNewBuilder.appendParam(map2);
                }
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("groupon_feed_collect_realtime_user_actions", mapBuilder);
            }
        });
    }

    @Override // X.InterfaceC977630bRG
    public final void LIZ(final C13DY callback, final String featureCollection, final String scene, Number number, final Map<String, String> map) throws JSONException {
        Object valueForKey;
        JSONObject jSONObject;
        IKVStore iKVStoreCreateInMemoryKVStore;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(featureCollection, "featureCollection");
        Intrinsics.checkNotNullParameter(scene, "scene");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (!Intrinsics.areEqual((Object) number, (Object) 2)) {
            if (LIZ == null) {
                IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                if (featureCore != null) {
                    iKVStoreCreateInMemoryKVStore = featureCore.createInMemoryKVStore("life_mall_realtime_user_actions_in_memory");
                } else {
                    iKVStoreCreateInMemoryKVStore = null;
                }
                LIZ = iKVStoreCreateInMemoryKVStore;
            }
            IKVStore iKVStore = LIZ;
            if (iKVStore != null) {
                valueForKey = iKVStore.getValueForKey(featureCollection);
            } else {
                valueForKey = null;
            }
            if ((valueForKey instanceof JSONObject) && (jSONObject = (JSONObject) valueForKey) != null) {
                callback.onResult(jSONObject);
                LIZIZ(jCurrentTimeMillis, featureCollection, scene, jSONObject, map);
                return;
            } else if (Intrinsics.areEqual((Object) number, (Object) 1)) {
                callback.onResult(null);
                LIZIZ(jCurrentTimeMillis, featureCollection, scene, null, map);
                return;
            }
        }
        NearbyClientAiManager nearbyClientAiManager = NearbyClientAiManager.LIZ;
        NearbyClientAiBusiness business = NearbyClientAiBusiness.FEATURE_CENTER;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("feature_collection", featureCollection);
        final C13DY c13dy = new C13DY() { // from class: X.13DX
            @Override // X.C13DY
            public final void onResult(JSONObject jSONObject3) {
                callback.onResult(jSONObject3);
                this.LIZIZ(jCurrentTimeMillis, featureCollection, scene, jSONObject3, map);
            }
        };
        Intrinsics.checkNotNullParameter(business, "business");
        IPitayaCore.DefaultImpls.runTask$default(NearbyClientAiManager.LJII(), business.getBusinessName(), new PTYTaskData(jSONObject2), null, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.bizmodule.common.ai.NearbyClientAiManager$runTask$1
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                JSONObject params;
                C13DY c13dy2 = c13dy;
                if (c13dy2 != null) {
                    if (pTYTaskData != null) {
                        params = pTYTaskData.getParams();
                    } else {
                        params = null;
                    }
                    c13dy2.onResult(params);
                }
            }
        }, 4, null);
    }
}
