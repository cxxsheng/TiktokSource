package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.optimizer.live.sdk.base.IHttpExecutor;
import com.ss.optimizer.live.sdk.base.LiveSDKConfig;
import com.ss.optimizer.live.sdk.base.LiveSDKManager;
import com.ss.optimizer.live.sdk.dns.DnsOptimizer;

/* renamed from: X.0HI1, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HI1 implements C0QJ1 {
    public DnsOptimizer LIZ;

    @Override // X.C0QJ1
    public final DnsOptimizer LIZ() {
        return this.LIZ;
    }

    @Override // X.C0QJ1
    public final void start() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start is running mDnsOptimizer:  ");
        sb.append(this.LIZ);
        ALogger.e("DnsOptimizerImpl", StringBuilderCache.release(sb));
        DnsOptimizer dnsOptimizer = this.LIZ;
        if (dnsOptimizer != null) {
            dnsOptimizer.start();
        }
    }

    @Override // X.C0QJ1
    public final void stop() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop mDnsOptimizer: ");
        sb.append(this.LIZ);
        ALogger.e("DnsOptimizerImpl", StringBuilderCache.release(sb));
        DnsOptimizer dnsOptimizer = this.LIZ;
        if (dnsOptimizer != null) {
            dnsOptimizer.stop();
            this.LIZ = null;
        }
    }

    public C0HI1() {
        DnsOptimizer dnsOptimizer;
        ALogger.e("DnsOptimizerImpl", "createDnsOptimizer is running  ");
        try {
            LiveSDKConfig.Builder builder = new LiveSDKConfig.Builder();
            builder.setApiHost("https://i.snssdk.com");
            builder.setUpdateVersionCode(((IHostContext) ServiceManager.getService(IHostContext.class)).getUpdateVersionCode());
            builder.setHttpExecutor(new IHttpExecutor() { // from class: X.0nCY
                @Override // com.ss.optimizer.live.sdk.base.IHttpExecutor
                public final String executeGet(String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("executeGet url：");
                    sb.append(str);
                    ALogger.e("DnsOptimizerImpl", StringBuilderCache.release(sb));
                    return new String(((INetworkService) ServiceManager.getService(INetworkService.class)).get(str, null).LIZ().LJ);
                }

                @Override // com.ss.optimizer.live.sdk.base.IHttpExecutor
                public final String executePost(String str, byte[] bArr, String str2, String str3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("executePost url：");
                    sb.append(str);
                    sb.append(", contentEncoding: ");
                    sb.append(str2);
                    sb.append(", contentType: ");
                    sb.append(str3);
                    ALogger.e("DnsOptimizerImpl", StringBuilderCache.release(sb));
                    return new String(((INetworkService) ServiceManager.getService(INetworkService.class)).post(str, null, str3, bArr).LIZ().LJ);
                }
            });
            LiveSDKManager.inst().init(builder.build());
            dnsOptimizer = new DnsOptimizer(((IHostContext) ServiceManager.getService(IHostContext.class)).context().getApplicationContext());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.str7.dn.dns1", "cdnopt9", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("DnsOptimizerImpl", e);
            dnsOptimizer = null;
        }
        this.LIZ = dnsOptimizer;
    }
}
