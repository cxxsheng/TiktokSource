package X;

import android.text.TextUtils;
import com.bytedance.map.api.MapGlobalConfig;
import com.bytedance.map.api.monitor.IMonitorDepend;
import com.ss.android.common.applog.TeaAgent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.1A1L, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A1L implements IMonitorDepend {
    public static volatile C1A1L LIZ;

    @Override // com.bytedance.map.api.monitor.IMonitorDepend
    public final Map<String, String> getCommonParams() {
        return null;
    }

    @Override // com.bytedance.map.api.monitor.IMonitorDepend
    public final String getSessionId() {
        return null;
    }

    @Override // com.bytedance.map.api.monitor.IMonitorDepend
    public final String getAppVersion() {
        return MapGlobalConfig.getAppVersion();
    }

    @Override // com.bytedance.map.api.monitor.IMonitorDepend
    public final String getChannel() {
        return MapGlobalConfig.getChannel();
    }

    @Override // com.bytedance.map.api.monitor.IMonitorDepend
    public final String getPackageName() {
        return MapGlobalConfig.getPackageName();
    }

    @Override // com.bytedance.map.api.monitor.IMonitorDepend
    public final String getUpdateVersion() {
        return MapGlobalConfig.getUpdateVersion();
    }

    @Override // com.bytedance.map.api.monitor.IMonitorDepend
    public final List<String> getConfigUrls() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("https://mon.snssdk.com/monitor/appmonitor/v2/settings");
        return arrayList;
    }

    @Override // com.bytedance.map.api.monitor.IMonitorDepend
    public final List<String> getReportUrls() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("https://mon.snssdk.com/monitor/collect/");
        return arrayList;
    }

    @Override // com.bytedance.map.api.monitor.IMonitorDepend
    public final String getAppId() {
        if (!TextUtils.isEmpty(MapGlobalConfig.getAppId())) {
            return MapGlobalConfig.getAppId();
        }
        return "1128";
    }

    @Override // com.bytedance.map.api.monitor.IMonitorDepend
    public final String getDeviceId() {
        if (!TextUtils.isEmpty(MapGlobalConfig.getDeviceId())) {
            return MapGlobalConfig.getDeviceId();
        }
        return TeaAgent.getServerDeviceId();
    }
}
