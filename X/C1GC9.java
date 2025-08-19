package X;

import com.bytedance.pia.core.api.bridge.PiaMethod;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1GC9, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GC9 {
    public static final Map<String, PiaMethod<?, ?>> LIZIZ;
    public final Map<String, PiaMethod<?, ?>> LIZ = new HashMap();

    static {
        HashMap map = new HashMap();
        LIZIZ = map;
        map.put("pia.internal.setting.get", C2332491GBw.LIZ);
        map.put("pia.internal.worker.create", C2332441GBr.LIZ);
        map.put("pia.internal.worker.postMessage", C2332521GBz.LIZ);
        map.put("pia.internal.worker.terminate", C1GC8.LIZ);
        map.put("pia.internal.worker.runTask", C2332431GBq.LIZ);
        map.put("pia.internal.boot.get", C1GCA.LIZ);
        map.put("pia.internal.cache.save", C2332531GCa.LIZ);
        map.put("pia.internal.cache.getContent", C2332551GCc.LIZ);
        map.put("pia.internal.cache.remove", C2332541GCb.LIZ);
        map.put("pia.internal.cache.getHeaders", C2332561GCd.LIZ);
        map.put("pia.internal.cache.updateManifest", C1GCC.LIZ);
        map.put("pia.internal.tracing.get", C1GCI.LIZ);
        map.put("pia.internal.tracing.set", C1GCB.LIZ);
        map.put("pia.internal.preload.resource", C1GC1.LIZ);
    }
}
