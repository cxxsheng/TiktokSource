package com.bytedance.android.ec.core.monitor;

import X.C0D1Y;
import X.C357980Dtx;
import X.C358040Du3;
import com.bytedance.android.ec.adapter.api.net.IECNetMonitorService;
import com.bytedance.android.ec.adapter.api.net.NetTimingData;
import com.bytedance.android.ec.adapter.api.net.NetTimingDataKt;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECNetMonitorService implements IECNetMonitorService {
    public final String LIZ = "ECNetMonitorService";
    public final String LIZIZ = "ec_sdk_net_request";
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((AnonymousClass2) new Function0<List<Interceptor>>() { // from class: com.bytedance.android.ec.core.monitor.ECNetMonitorService.interceptors.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<Interceptor> invoke() {
            List<Interceptor> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new TTNetMonitorInterceptor(), new NetMonitorInterceptor());
            Interceptor interceptorCreateBstInterceptor = EcomBcmTracker.createBstInterceptor();
            if (interceptorCreateBstInterceptor != null) {
                listMutableListOf.add(interceptorCreateBstInterceptor);
            }
            return listMutableListOf;
        }
    });

    @Override // com.bytedance.android.ec.adapter.api.net.IECNetMonitorService
    public final boolean canRecord() {
        return ECSettingKeys.getBUSINESS_NET_MONITOR_SWITCH();
    }

    @Override // com.bytedance.android.ec.adapter.api.net.IECNetMonitorService
    public final List<Object> interceptors() {
        return (List) this.LIZJ.getValue();
    }

    @Override // com.bytedance.android.ec.adapter.api.net.IECNetMonitorService
    public final JSONObject netReportParams(String info, Long l) {
        Intrinsics.checkNotNullParameter(info, "info");
        C358040Du3 c358040Du3LIZ = C357980Dtx.LIZ(l, info);
        if (c358040Du3LIZ != null) {
            C357980Dtx.LIZ.getClass();
            return C357980Dtx.LJIIIIZZ(c358040Du3LIZ);
        }
        return null;
    }

    @Override // com.bytedance.android.ec.adapter.api.net.IECNetMonitorService
    public final void reportECCommonNetRequestEvent(boolean z, int i, String path, int i2, String str, long j, NetTimingData netTimingData, String str2) throws JSONException {
        JSONObject jSONObject;
        String str3 = str2;
        Intrinsics.checkNotNullParameter(path, "path");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ttnet_code", String.valueOf(i));
        jSONObject2.put("status", i2);
        jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        if (str == null) {
            str = "";
        }
        jSONObject2.put("msg", str);
        if (str3 == null) {
            str3 = "";
        }
        jSONObject2.put("logId", str3);
        C0D1Y.LIZ.getClass();
        if (C0D1Y.LIZ(path)) {
            if (netTimingData == null || (jSONObject = NetTimingDataKt.buildNetMetrics(netTimingData)) == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put("duration", j);
            ECMonitorService.Companion.monitorEvent(this.LIZIZ, jSONObject2, jSONObject, new JSONObject());
        } else {
            jSONObject2.put("duration", j);
            if (netTimingData != null) {
                NetTimingDataKt.buildNetMetrics(netTimingData, jSONObject2);
            }
            String str4 = this.LIZIZ;
            try {
                ECEventService.INSTANCE.logV3(str4, jSONObject2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.mon.ecn6", "pomoe", "java/lang/Throwable", ProfileManager.VERSION);
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag(this.LIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("post event failed: ");
                sb.append(str4);
                sb.append(", exp: ");
                sb.append(th);
                ILogger.DefaultImpls.w$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
                ECExceptionMonitor.ensureNotReachHere(th);
            }
        }
        if (!z) {
            ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag(this.LIZ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ec net failed: category:");
            sb2.append(jSONObject2);
            ILogger.DefaultImpls.w$default(eCLoggerTag2, StringBuilderCache.release(sb2), null, 2, null);
        }
    }
}
