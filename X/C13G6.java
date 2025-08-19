package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dolphin_api.rerank.handler.AsyncRequestRecordHandler;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13G6, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13G6<ORIGIN_MODEL> {
    public final C13GJ LIZ;
    public final List<C13G7<ORIGIN_MODEL>> LIZIZ;
    public final C13FN LIZJ;
    public final Function5<Integer, JSONObject, Boolean, Function1<? super JSONObject, Unit>, Function5<? super Boolean, ? super Boolean, ? super Boolean, ? super List<? extends BaseRankModel<ORIGIN_MODEL>>, ? super JSONObject, Unit>, Unit> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C13G6(C13FN asyncFetchConfig, Function5<? super Integer, ? super JSONObject, ? super Boolean, ? super Function1<? super JSONObject, Unit>, ? super Function5<? super Boolean, ? super Boolean, ? super Boolean, ? super List<? extends BaseRankModel<ORIGIN_MODEL>>, ? super JSONObject, Unit>, Unit> processAsyncRequest) {
        Intrinsics.checkNotNullParameter(asyncFetchConfig, "asyncFetchConfig");
        Intrinsics.checkNotNullParameter(processAsyncRequest, "processAsyncRequest");
        this.LIZJ = asyncFetchConfig;
        this.LIZLLL = processAsyncRequest;
        this.LIZ = new C13GJ();
        this.LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new C13G7[]{new C13G7<ORIGIN_MODEL>() { // from class: X.13G1
            @Override // X.C13G7
            public final void LIZIZ(C13GA<ORIGIN_MODEL> chain, C13GI<ORIGIN_MODEL> c13gi) throws JSONException {
                C13GJ c13gj;
                C13FN c13fn;
                Object objCreateFailure;
                Function5<Integer, JSONObject, Boolean, Function1<? super JSONObject, Unit>, Function5<? super Boolean, ? super Boolean, ? super Boolean, ? super List<? extends BaseRankModel<ORIGIN_MODEL>>, ? super JSONObject, Unit>, Unit> function5;
                Intrinsics.checkNotNullParameter(chain, "chain");
                C13GK<ORIGIN_MODEL> c13gk = chain.LJFF.LIZLLL;
                if (c13gk != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("trigger_source", chain.LJ.LIZJ.LIZJ);
                    jSONObject.put("status", "pitaya_return_true");
                    jSONObject.put(Scene.SCENE_SERVICE, chain.LIZIZ);
                    jSONObject.put(Constants.APP_ID, chain.LJFF.LJII);
                    c13gk.onEventV3("ad_client_ai_async_trace", jSONObject);
                }
                C13G6<ORIGIN_MODEL> c13g6 = chain.LJFF.LJI;
                if (c13g6 != null && (c13gj = c13g6.LIZ) != null && (c13fn = c13g6.LIZJ) != null) {
                    try {
                        JsonObject asJsonObject = chain.LJ.LIZLLL.getAsJsonObject("rst");
                        if (asJsonObject == null) {
                            asJsonObject = new JsonObject();
                        }
                        objCreateFailure = new JSONObject(asJsonObject.toString());
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.dolphin_api.rer.ha.AsyncRequestCheckHandler", "int1h", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure) || objCreateFailure == null) {
                        objCreateFailure = new JSONObject();
                    }
                    long j = chain.LJ.LIZJ.LIZ;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis >= c13gj.LIZ) {
                        synchronized (c13gj.LIZJ) {
                            if (((ArrayList) c13gj.LIZJ).size() >= c13fn.LIZLLL()) {
                                if (jCurrentTimeMillis - ((Number) CollectionsKt___CollectionsKt.first((List) c13gj.LIZJ)).longValue() < c13fn.LJ() * 1000) {
                                    c13gj.LIZ = (c13fn.LIZIZ() * 1000) + jCurrentTimeMillis;
                                }
                            }
                        }
                        if (jCurrentTimeMillis - c13gj.LIZIZ >= c13fn.LIZ() * 1000 && jCurrentTimeMillis - j >= c13fn.LIZJ() * 1000) {
                            c13gj.LIZIZ = jCurrentTimeMillis;
                            chain.LIZ(c13gi);
                            return;
                        }
                    }
                    C13GK<ORIGIN_MODEL> c13gk2 = chain.LJFF.LIZLLL;
                    if (c13gk2 != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("status", "request_failed");
                        jSONObject2.put("trigger_source", chain.LJ.LIZJ.LIZJ);
                        jSONObject2.put(Scene.SCENE_SERVICE, chain.LIZIZ);
                        jSONObject2.put(Constants.APP_ID, chain.LJFF.LJII);
                        c13gk2.onEventV3("ad_client_ai_async_trace", jSONObject2);
                    }
                    C13G6<ORIGIN_MODEL> c13g62 = chain.LJFF.LJI;
                    if (c13g62 != null && (function5 = c13g62.LIZLLL) != null) {
                        function5.invoke(Integer.valueOf(chain.LJ.LIZJ.LIZJ), objCreateFailure, Boolean.FALSE, null, null);
                    }
                }
            }
        }, new AsyncRequestRecordHandler()});
    }
}
