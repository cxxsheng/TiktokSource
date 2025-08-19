package Y;

import X.C1257580iin;
import X.C1290570ja0;
import X.C1290580ja1;
import X.C1290600ja3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.legoImp.task.FastEventBusConfigTask;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class AConsumerS6S0010000_27 implements Consumer {
    public final int $t;
    public boolean z0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
        }
    }

    public AConsumerS6S0010000_27(boolean z, int i) {
        this.$t = i;
        this.z0 = z;
    }

    public static final void accept$0(AConsumerS6S0010000_27 aConsumerS6S0010000_27, Object obj) {
        boolean z = aConsumerS6S0010000_27.z0;
        JSONObject jSONObject = new JSONObject();
        String str = "proto";
        if (z) {
            str = "json";
        }
        try {
            jSONObject.put("service", str);
            jSONObject.put("type", str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.api.pro2.com82", "lam4mimtyp2", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
        }
        MonitorUtils.monitorCommonLog(C1290600ja3.LJ, jSONObject);
    }

    public static final void accept$1(AConsumerS6S0010000_27 aConsumerS6S0010000_27, Object obj) {
        boolean z = aConsumerS6S0010000_27.z0;
        JSONObject jSONObject = new JSONObject();
        String str = "proto";
        if (z) {
            str = "json";
        }
        try {
            jSONObject.put("service", str);
            jSONObject.put("type", str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.api.pro2.com64", "lam4mimtyp2", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
        }
        MonitorUtils.monitorCommonLog(C1290570ja0.LJ, jSONObject);
    }

    public static final void accept$2(AConsumerS6S0010000_27 aConsumerS6S0010000_27, Object obj) {
        boolean z = aConsumerS6S0010000_27.z0;
        JSONObject jSONObject = new JSONObject();
        String str = "proto";
        if (z) {
            str = "json";
        }
        try {
            jSONObject.put("service", str);
            jSONObject.put("type", str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.api.pro2.com50", "lam4mimtyp2", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
        }
        MonitorUtils.monitorCommonLog(C1290580ja1.LJ, jSONObject);
    }

    public static final void accept$3(AConsumerS6S0010000_27 aConsumerS6S0010000_27, Object obj) {
        boolean z = aConsumerS6S0010000_27.z0;
        PriorityQueue priorityQueue = (PriorityQueue) ((HashMap) FastEventBusConfigTask.a).get(obj);
        if (priorityQueue == null || priorityQueue.isEmpty()) {
            return;
        }
        while (!priorityQueue.isEmpty()) {
            C1257580iin c1257580iin = (C1257580iin) priorityQueue.poll();
            if (c1257580iin != null) {
                FastEventBusConfigTask.c.schedule(new ARunnableS17S0110000_27(c1257580iin, z, 2), c1257580iin.LIZIZ(), TimeUnit.MILLISECONDS);
            }
        }
    }
}
