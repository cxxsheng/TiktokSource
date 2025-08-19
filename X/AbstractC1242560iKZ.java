package X;

import X.C1242530iKW;
import X.C1242540iKX;
import X.C1242550iKY;
import X.C1243490iM4;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.network.impl.v2.TimonNetworkFrame;
import com.bytedance.timonbase.v2.kit.ITimonSystem;
import com.bytedance.timonbase.v2.kit.Stage;
import com.bytedance.timonbase.v2.kit.providers.DataProviderType;
import com.bytedance.timonbase.v2.kit.providers.IDataProvider;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iKZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1242560iKZ<Input> {
    public final void LIZJ(final C1242550iKY<Input> c1242550iKY) {
        final TimonNetworkFrame timonNetworkFrameLIZJ = C1242600iKd.LIZ.LIZJ();
        timonNetworkFrameLIZJ.getClass();
        timonNetworkFrameLIZJ.LJII(new Function0<Unit>() { // from class: com.bytedance.timonbase.v2.kit.AbsBusinessFrame$report$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                String value;
                Object obj;
                C1242540iKX c1242540iKX = timonNetworkFrameLIZJ.LIZIZ;
                C1242550iKY c1242550iKY2 = c1242550iKY;
                c1242540iKX.getClass();
                JSONObject jSONObject = new JSONObject();
                int i = c1242550iKY2.LIZJ;
                if (C1242530iKW.LIZ(i)) {
                    jSONObject.putOpt("report_rate", Integer.valueOf(i));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry entry : c1242550iKY2.LJIIIZ.LIZ.entrySet()) {
                        if (ArraysKt___ArraysKt.contains(new DataProviderType[]{DataProviderType.INIT_REPORT, DataProviderType.LAZY_REPORT}, ((IDataProvider) entry.getValue()).type())) {
                            jSONObject2.put((String) entry.getKey(), ((IDataProvider) entry.getValue()).LIZJ(c1242550iKY2.LIZ((String) entry.getKey())));
                        }
                        if (((IDataProvider) entry.getValue()).type() == DataProviderType.LAZY_AUTO_REPORT && (obj = ((HashMap) c1242550iKY2.LJFF).get(entry.getKey())) != null) {
                            jSONObject2.put((String) entry.getKey(), ((IDataProvider) entry.getValue()).LIZJ(obj));
                        }
                    }
                    linkedHashMap.put("provider_data", jSONObject2);
                    Map<String, String> mapLIZLLL = c1242550iKY2.LJIIIZ.LIZLLL(c1242550iKY2);
                    if (mapLIZLLL != null) {
                        linkedHashMap.putAll(mapLIZLLL);
                    }
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        jSONObject.putOpt((String) entry2.getKey(), entry2.getValue());
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    for (Map.Entry entry3 : ((ConcurrentHashMap) c1242550iKY2.LJ).entrySet()) {
                        JSONObject jSONObject4 = new JSONObject();
                        ITimonSystem.ExecuteResult executeResult = (ITimonSystem.ExecuteResult) entry3.getValue();
                        jSONObject4.putOpt("status", Integer.valueOf(executeResult.LIZ));
                        Map<String, String> mapInvoke = executeResult.LIZIZ.invoke();
                        if (mapInvoke != null) {
                            for (Map.Entry<String, String> entry4 : mapInvoke.entrySet()) {
                                jSONObject4.putOpt(entry4.getKey(), entry4.getValue());
                            }
                        }
                        jSONObject3.putOpt((String) entry3.getKey(), jSONObject4);
                    }
                    jSONObject.putOpt("system_result", jSONObject3);
                    jSONObject.put("hook_type", c1242550iKY2.LJIIIZ.LJ().getValue());
                    jSONObject.put("session_id", c1242550iKY2.LIZ("session_id"));
                    C1243490iM4.LIZ().log("timon_pipeline_data_log", jSONObject);
                }
                if (c1242550iKY2.LIZIZ) {
                    JSONObject jSONObject5 = new JSONObject();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry entry5 : ((LinkedHashMap) c1242550iKY2.LJI).entrySet()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("provider_");
                        sb.append((String) entry5.getKey());
                        linkedHashMap2.put(StringBuilderCache.release(sb), entry5.getValue());
                    }
                    for (Map.Entry entry6 : ((LinkedHashMap) c1242550iKY2.LJII).entrySet()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("system_");
                        sb2.append((String) entry6.getKey());
                        linkedHashMap2.put(StringBuilderCache.release(sb2), entry6.getValue());
                    }
                    Map<String, String> mapLIZIZ = c1242550iKY2.LJIIIZ.LIZIZ(c1242550iKY2);
                    if (mapLIZIZ != null) {
                        linkedHashMap2.putAll(mapLIZIZ);
                    }
                    for (Map.Entry entry7 : linkedHashMap2.entrySet()) {
                        jSONObject5.putOpt((String) entry7.getKey(), entry7.getValue());
                    }
                    JSONObject jSONObject6 = new JSONObject();
                    for (Map.Entry entry8 : ((ConcurrentHashMap) c1242550iKY2.LJ).entrySet()) {
                        jSONObject6.putOpt((String) entry8.getKey(), Integer.valueOf(((ITimonSystem.ExecuteResult) entry8.getValue()).LIZ));
                    }
                    jSONObject5.putOpt("system_result", jSONObject6);
                    jSONObject5.put("hook_type", c1242550iKY2.LJIIIZ.LJ().getValue());
                    Stage stage = c1242550iKY2.LJIIIIZZ;
                    if (stage == null || (value = stage.getValue()) == null) {
                        value = "";
                    }
                    jSONObject5.put("stage", value);
                    C1243490iM4.LIZ().log("timon_pipeline_apm_log", jSONObject5);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final C1242550iKY LIZIZ(AbstractC1249960iWV abstractC1249960iWV) {
        TimonNetworkFrame timonNetworkFrameLIZJ = C1242600iKd.LIZ.LIZJ();
        timonNetworkFrameLIZJ.getClass();
        C1242550iKY c1242550iKY = new C1242550iKY(timonNetworkFrameLIZJ, abstractC1249960iWV);
        c1242550iKY.LIZIZ = C1242530iKW.LIZ(timonNetworkFrameLIZJ.LJIIJ());
        for (Map.Entry<String, IDataProvider<Input>> entry : timonNetworkFrameLIZJ.LIZ.entrySet()) {
            if (entry.getValue().type() == DataProviderType.INIT || entry.getValue().type() == DataProviderType.INIT_REPORT) {
                if (c1242550iKY.LIZIZ) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c1242550iKY.LIZ(entry.getKey());
                    c1242550iKY.LJI.put(entry.getKey(), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                } else {
                    c1242550iKY.LIZ(entry.getKey());
                }
            }
        }
        return c1242550iKY;
    }

    public final void LIZ(Stage stage, C1242550iKY<Input> c1242550iKY) {
        c1242550iKY.LJIIIIZZ = stage;
        C1242600iKd.LIZ.LIZJ().LJFF(stage, c1242550iKY);
    }
}
