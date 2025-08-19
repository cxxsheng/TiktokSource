package cn.ever.cloud.utils.monitor;

import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.monitor.TimeStampPool;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MonitorKit {
    public static final MonitorKit INSTANCE = new MonitorKit();

    public final void clearMonitorDelegate() {
        MonitorHelper.INSTANCE.clearMonitorDelegate();
    }

    public final void ensureNotNull(Object obj) {
        MonitorHelper.INSTANCE.ensureNotNull(obj);
    }

    public final void addMonitorDelegate(MonitorDelegate monitor) {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        MonitorHelper.INSTANCE.addMonitorDelegate(monitor);
    }

    public final TimeStampPool.TimeZone serviceEnd(String serviceName, String str) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        TimeStampPool.TimeZone timeZoneOnServiceEnd = TimeStampPool.onServiceEnd(serviceName, str);
        Intrinsics.checkNotNullExpressionValue(timeZoneOnServiceEnd, "TimeStampPool.onServiceEnd(serviceName, signature)");
        return timeZoneOnServiceEnd;
    }

    public final long serviceEndAndGetDuration(String serviceName, String str) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        return serviceEnd(serviceName, str).duration();
    }

    public final TimeStampPool.TimeZone servicePause(String serviceName, String str) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        TimeStampPool.TimeZone timeZoneOnServicePause = TimeStampPool.onServicePause(serviceName, str);
        Intrinsics.checkNotNullExpressionValue(timeZoneOnServicePause, "TimeStampPool.onServiceP…e(serviceName, signature)");
        return timeZoneOnServicePause;
    }

    public final long servicePauseAndGetDuration(String serviceName, String str) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        return servicePause(serviceName, str).duration();
    }

    public final long serviceStart(String serviceName, String str) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        return TimeStampPool.serviceStart(serviceName, str);
    }

    public final void albumService(String serviceName, Object... values) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(values, "values");
        MonitorHelper monitorHelper = MonitorHelper.INSTANCE;
        ModuleConfig moduleConfig = MonitorModule.ALBUM_SERVICE;
        Intrinsics.checkNotNullExpressionValue(moduleConfig, "MonitorModule.ALBUM_SERVICE");
        monitorHelper.logEvent(moduleConfig, serviceName, Arrays.copyOf(values, values.length));
    }

    public final void assetService(String serviceName, Object... values) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(values, "values");
        MonitorHelper monitorHelper = MonitorHelper.INSTANCE;
        ModuleConfig moduleConfig = MonitorModule.ASSET_SERVICE;
        Intrinsics.checkNotNullExpressionValue(moduleConfig, "MonitorModule.ASSET_SERVICE");
        monitorHelper.logEvent(moduleConfig, serviceName, Arrays.copyOf(values, values.length));
    }

    public final void backup(String serviceName, Object... values) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(values, "values");
        MonitorHelper monitorHelper = MonitorHelper.INSTANCE;
        ModuleConfig moduleConfig = MonitorModule.BACKUP;
        Intrinsics.checkNotNullExpressionValue(moduleConfig, "MonitorModule.BACKUP");
        monitorHelper.logEvent(moduleConfig, serviceName, Arrays.copyOf(values, values.length));
    }

    public final void download(String serviceName, Object... values) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(values, "values");
        MonitorHelper monitorHelper = MonitorHelper.INSTANCE;
        ModuleConfig moduleConfig = MonitorModule.DOWNLOAD;
        Intrinsics.checkNotNullExpressionValue(moduleConfig, "MonitorModule.DOWNLOAD");
        monitorHelper.logEvent(moduleConfig, serviceName, Arrays.copyOf(values, values.length));
    }

    public final void epError(String serviceName, Object... values) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(values, "values");
        MonitorHelper monitorHelper = MonitorHelper.INSTANCE;
        ModuleConfig moduleConfig = MonitorModule.EP_ERROR;
        Intrinsics.checkNotNullExpressionValue(moduleConfig, "MonitorModule.EP_ERROR");
        monitorHelper.logEvent(moduleConfig, serviceName, Arrays.copyOf(values, values.length));
    }

    public final void network(String serviceName, Object... values) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(values, "values");
        MonitorHelper monitorHelper = MonitorHelper.INSTANCE;
        ModuleConfig moduleConfig = MonitorModule.NETWORK;
        Intrinsics.checkNotNullExpressionValue(moduleConfig, "MonitorModule.NETWORK");
        monitorHelper.logEvent(moduleConfig, serviceName, Arrays.copyOf(values, values.length));
    }

    public final void sync(String serviceName, Object... values) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(values, "values");
        MonitorHelper monitorHelper = MonitorHelper.INSTANCE;
        ModuleConfig moduleConfig = MonitorModule.SYNC;
        Intrinsics.checkNotNullExpressionValue(moduleConfig, "MonitorModule.SYNC");
        monitorHelper.logEvent(moduleConfig, serviceName, Arrays.copyOf(values, values.length));
    }

    public final void user(String serviceName, Object... values) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(values, "values");
        MonitorHelper monitorHelper = MonitorHelper.INSTANCE;
        ModuleConfig moduleConfig = MonitorModule.USER;
        Intrinsics.checkNotNullExpressionValue(moduleConfig, "MonitorModule.USER");
        monitorHelper.logEvent(moduleConfig, serviceName, Arrays.copyOf(values, values.length));
    }

    public final void ensureNotReachHere(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LogHelper.INSTANCE.e("MonitorKit", msg);
        MonitorHelper monitorHelper = MonitorHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(" - ");
        sb.append(msg);
        monitorHelper.ensureNotReachHere(StringBuilderCache.release(sb));
    }
}
