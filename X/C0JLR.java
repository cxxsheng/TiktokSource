package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.minigame.merge.miniapphost.ad.ipc.AdIpcProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0JLR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JLR {
    public static AdIpcProvider LIZ() {
        return (AdIpcProvider) C486560Ivr.LIZ.LIZIZ.create(AdIpcProvider.class);
    }

    public static void onTrackEvent(final JSONObject jSONObject) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0JLS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0JLR.LIZ().onTrackEvent(jSONObject);
            }
        });
    }
}
