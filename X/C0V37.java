package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0V37, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V37 implements TeenModeStatusListener {
    @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
    public final void onReceiveServerStatus(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
    public final void onTeenModeStatusChange(boolean z) {
        boolean z2 = TeenMonitorManager.LIZ;
        TeenMonitorManager.LJIIJ = SystemClock.elapsedRealtime();
        for (Map.Entry<String, JSONObject> entry : TeenMonitorManager.LJFF.entrySet()) {
            JSONObject value = entry.getValue();
            int i = 1;
            if (value.has("change_times")) {
                i = 1 + JSONObjectProtectorUtils.getInt(value, "change_times");
            }
            value.put("change_times", i);
            value.put("temp_teen_status", z);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observerStatusChange, temp_teen_status: ");
            sb.append(z);
            sb.append(",  logId: ");
            sb.append(entry.getKey());
            ALog.i("TeenMonitorManager", StringBuilderCache.release(sb));
        }
    }
}
