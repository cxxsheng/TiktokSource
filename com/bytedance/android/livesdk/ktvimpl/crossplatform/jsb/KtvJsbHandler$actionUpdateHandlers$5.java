package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PAM;
import X.C0PBI;
import X.C0PBJ;
import X.C936650aNA;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionUpdateHandlers$5 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionUpdateHandlers$5(Object obj) {
        super(1, obj, C0PBI.class, "seekMusic", "seekMusic(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) throws JSONException {
        long asLong;
        long j;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0PBI c0pbi = (C0PBI) this.receiver;
        c0pbi.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seekMusic, progress: ");
        sb.append(p0);
        C0PAM.LIZ("KtvJsbHandler", StringBuilderCache.release(sb));
        JsonObject jsonObject = new JsonObject();
        JsonElement jsonElement = p0.get("current_time");
        if (jsonElement != null) {
            asLong = jsonElement.getAsLong();
        } else {
            asLong = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - asLong;
        JsonElement jsonElement2 = p0.get("progress");
        if (jsonElement2 != null) {
            long asLong2 = jsonElement2.getAsLong();
            if (jCurrentTimeMillis > 0 && jCurrentTimeMillis < ((Number) c0pbi.LIZJ.getValue()).intValue() && asLong2 > 0) {
                j = asLong2 + jCurrentTimeMillis;
            } else {
                j = asLong2;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("seekMusic, source progress: ");
            sb2.append(asLong2);
            sb2.append(", diff: ");
            sb2.append(jCurrentTimeMillis);
            sb2.append(", target progress: ");
            sb2.append(j);
            C0PAM.LIZ("KtvJsbHandler", StringBuilderCache.release(sb2));
            C0PBJ c0pbjLIZIZ = c0pbi.LIZIZ();
            if (c0pbjLIZIZ != null) {
                c0pbjLIZIZ.seek(j);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("progress", j);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.JoinChorus, "SeekMusic", 0, null, jSONObject, 88);
        }
        return jsonObject;
    }
}
