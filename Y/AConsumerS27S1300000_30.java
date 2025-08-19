package Y;

import X.AbstractC1428650nAi;
import X.AbstractC212611182c;
import X.C1428860nB3;
import X.InterfaceC1408120mdb;
import X.InterfaceC1428420nAL;
import X.InterfaceC1428880nB5;
import android.app.Activity;
import android.app.Dialog;
import android.os.Handler;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.android.annie.service.data.DataProviderService;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.verify.monitor.RealNameFullMonitor;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class AConsumerS27S1300000_30 implements Consumer {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$1(AConsumerS27S1300000_30 aConsumerS27S1300000_30, Object obj) throws JSONException {
        Dialog dialog = (Dialog) aConsumerS27S1300000_30.l1;
        Activity activity = (Activity) aConsumerS27S1300000_30.l2;
        String str = aConsumerS27S1300000_30.s0;
        InterfaceC1408120mdb interfaceC1408120mdb = (InterfaceC1408120mdb) aConsumerS27S1300000_30.l3;
        Throwable th = (Throwable) obj;
        if (dialog.isShowing()) {
            dialog.dismiss();
        }
        RealNameFullMonitor.LJFF(-2, activity, str, null, "response is null");
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LJ("VerifyUtils", "submit", th);
        ExceptionUtils.handleException(activity, th);
        interfaceC1408120mdb.onVerify(false, new HashMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.google.gson.JsonElement, com.google.gson.JsonObject] */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.google.gson.JsonElement] */
    /* JADX WARN: Type inference failed for: r9v2, types: [com.google.gson.JsonObject] */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.google.gson.JsonElement] */
    /* JADX WARN: Type inference failed for: r9v4, types: [com.google.gson.JsonElement] */
    public static final void accept$0(AConsumerS27S1300000_30 aConsumerS27S1300000_30, Object obj) throws JSONException {
        JsonObject jsonObject;
        ?? jsonObject2 = (JsonElement) obj;
        DataProviderService dataProviderService = (DataProviderService) aConsumerS27S1300000_30.l1;
        String str = aConsumerS27S1300000_30.s0;
        String str2 = dataProviderService.LIZ;
        final DataProviderService.ImitateRedisEngine imitateRedisEngine = DataProviderService.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(dataProviderService.LIZLLL);
        sb.append(':');
        sb.append(str);
        final String key = StringBuilderCache.release(sb);
        imitateRedisEngine.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        imitateRedisEngine.LIZ.putIfAbsent(key, new AtomicInteger());
        AtomicInteger atomicInteger = imitateRedisEngine.LIZ.get(key);
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger();
            imitateRedisEngine.LIZ.put(key, atomicInteger);
        }
        atomicInteger.incrementAndGet();
        ((Handler) imitateRedisEngine.LIZJ.getValue()).postDelayed(new Runnable() { // from class: X.0nB4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                imitateRedisEngine.LIZIZ.decrementAndGet();
                AtomicInteger atomicInteger2 = imitateRedisEngine.LIZ.get(key);
                if (atomicInteger2 != null) {
                    atomicInteger2.decrementAndGet();
                }
            }
        }, 5000L);
        int iIncrementAndGet = imitateRedisEngine.LIZIZ.incrementAndGet();
        Integer numLIZ = AnnieConfigSettingKeys.LIVE_HYBRID_SEND_SUBSCRIBER_THRESHOLD.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "LIVE_HYBRID_SEND_SUBSCRIBER_THRESHOLD.value");
        if (iIncrementAndGet > numLIZ.intValue()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("total_count", iIncrementAndGet);
            for (Map.Entry<String, AtomicInteger> entry : imitateRedisEngine.LIZ.entrySet()) {
                if (entry.getValue().get() > 0) {
                    jSONObject.put(entry.getKey(), entry.getValue().get());
                }
            }
            ((InterfaceC1428880nB5) Annie.LJIIIZ(InterfaceC1428880nB5.class, str2)).LLFZ(dataProviderService.LIZLLL, jSONObject);
        }
        Function1<? super String, Unit> function1 = ((DataProviderService) aConsumerS27S1300000_30.l1).LJFF;
        if (function1 != null) {
            ?? jsonObject3 = new JsonObject();
            InterfaceC1428420nAL interfaceC1428420nAL = (InterfaceC1428420nAL) aConsumerS27S1300000_30.l2;
            Map.Entry entry2 = (Map.Entry) aConsumerS27S1300000_30.l3;
            String strKey = interfaceC1428420nAL.key();
            AbstractC1428650nAi abstractC1428650nAi = null;
            if (interfaceC1428420nAL instanceof AbstractC1428650nAi) {
                abstractC1428650nAi = (AbstractC1428650nAi) interfaceC1428420nAL;
            }
            if (abstractC1428650nAi == null || !abstractC1428650nAi.b) {
                if (((List) entry2.getValue()).size() == 1) {
                    jsonObject2 = interfaceC1428420nAL.LIZ((String) CollectionsKt___CollectionsKt.single((List) entry2.getValue()));
                } else {
                    jsonObject2 = new JsonObject();
                    Iterator it = ((Iterable) entry2.getValue()).iterator();
                    while (it.hasNext()) {
                        JsonElement jsonElementLIZ = interfaceC1428420nAL.LIZ((String) it.next());
                        if ((jsonElementLIZ instanceof JsonObject) && (jsonObject = (JsonObject) jsonElementLIZ) != null) {
                            DataProviderService.ImitateRedisEngine imitateRedisEngine2 = DataProviderService.LJI;
                            C1428860nB3.LIZ(jsonObject, jsonObject2);
                        }
                    }
                }
            }
            jsonObject3.add(strKey, jsonObject2);
            function1.invoke(UtilsKt.LJII(jsonObject3));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AConsumerS27S1300000_30(Object obj, DataProviderService dataProviderService, String str, InterfaceC1428420nAL<?> interfaceC1428420nAL, Map.Entry<String, ? extends List<String>> entry) {
        this.$t = entry;
        this.l1 = obj;
        this.s0 = dataProviderService;
        this.l2 = str;
        this.l3 = interfaceC1428420nAL;
    }
}
