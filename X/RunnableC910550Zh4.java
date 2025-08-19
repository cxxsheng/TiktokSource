package X;

import com.bytedance.android.live.ai.impl.services.dynamicsr.DsrHelper;
import com.bytedance.android.live.ai.impl.services.dynamicsr.DsrStrategyManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import org.json.JSONArray;

/* renamed from: X.0Zh4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC910550Zh4 implements Runnable {
    public static final RunnableC910550Zh4 a = new RunnableC910550Zh4();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        JSONArray jsonArray;
        C910540Zh3 c910540Zh3 = DsrStrategyManager.f;
        if (c910540Zh3 != null) {
            HashMap map = new HashMap();
            synchronized (DsrHelper.class) {
                jsonArray = DsrHelper.LIZ.jsonArray();
            }
            map.put("performances", jsonArray.toString());
            map.putAll(c910540Zh3.LIZ());
            C2359291HGy.LIZLLL().sendLog("live_ai_dsr_result", map, new Object[0]);
        }
    }
}
