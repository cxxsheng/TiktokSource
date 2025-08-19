package X;

import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TagDetailPerformanceMonitorKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15hC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class RunnableC20629515hC implements Runnable {
    public static final RunnableC20629515hC a = new RunnableC20629515hC();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        C20632215hd c20632215hdLIZ = TagDetailPerformanceMonitorKt.LIZ();
        c20632215hdLIZ.getClass();
        if (C20632215hd.LIZIZ()) {
            JSONObject jSONObject = new JSONObject();
            Iterator<Map.Entry<String, Long>> it = c20632215hdLIZ.LIZIZ.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, Long> next = it.next();
                jSONObject.put(next.getKey(), next.getValue().longValue());
                it.remove();
            }
            IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
            if (iECMonitorService != null) {
                iECMonitorService.monitorEvent(c20632215hdLIZ.LIZ, null, jSONObject, null);
            }
        }
    }
}
