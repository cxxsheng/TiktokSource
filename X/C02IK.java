package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02IK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02IK extends C1GCE {
    public final Map<String, Long> LIZLLL = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1GCE
    public final void LIZ() {
        Set<Map.Entry<String, JsonElement>> setEntrySet = this.LIZ.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "result.entrySet()");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "it.key");
            JsonElement jsonElement = (JsonElement) entry.getValue();
            if (jsonElement != null && jsonElement.isJsonObject()) {
                try {
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    long asLong = asJsonObject.get("s").getAsJsonPrimitive().getAsLong();
                    Result.m1866constructorimpl((Long) this.LIZLLL.put(key, Long.valueOf(asJsonObject.get("e").getAsJsonPrimitive().getAsLong() - asLong)));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pi.nsr.NsrManager$NsrTraceConsumer", "pu", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }
}
