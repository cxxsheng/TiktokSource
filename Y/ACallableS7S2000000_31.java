package Y;

import X.C1200500hEj;
import X.C1200540hEn;
import X.C1GXQ;
import android.net.Uri;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.webview.TTLiveWebViewMonitorDefault;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.LoaderType;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ACallableS7S2000000_31 implements Callable {
    public final int $t;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS7S2000000_31 aCallableS7S2000000_31) {
        Object objCreateFailure;
        String str = aCallableS7S2000000_31.s0;
        String str2 = aCallableS7S2000000_31.s1;
        try {
            String string = Uri.parse(str).buildUpon().clearQuery().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C1GXQ c1gxq = new C1GXQ("bdx_monitor_bridge_pv");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method_name", str2);
            jSONObject.put("_full_url", str);
            c1gxq.LIZLLL = jSONObject;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("platform", 3);
            c1gxq.LJII = jSONObject2;
            c1gxq.LJIIIZ = true;
            c1gxq.LIZ = string;
            c1gxq.LJIIJ = new TTLiveWebViewMonitorDefault();
            HybridMonitor.getInstance().customReport(c1gxq.LIZ());
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.pro13.DouyinProvider$DouyinMonitorProcessor$reportBulletJsbridge2Pv$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }

    public static final Object call$1(ACallableS7S2000000_31 aCallableS7S2000000_31) throws JSONException {
        String string;
        if (StringsKt__StringsJVMKt.startsWith$default(aCallableS7S2000000_31.s0, "http", false, 2, null)) {
            try {
                string = Uri.parse(aCallableS7S2000000_31.s0).buildUpon().clearQuery().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                try {
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.b.ie.sec.pro13.DouyinProvider$DouyinMonitorProcessor$reportBulletWebLoad$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    C1GXQ c1gxq = new C1GXQ("bdx_monitor_container_coverage_web_pv");
                    JSONObject jSONObject = new JSONObject();
                    String str = aCallableS7S2000000_31.s0;
                    String str2 = aCallableS7S2000000_31.s1;
                    jSONObject.put("web_url", str);
                    jSONObject.put("webview_class", str2);
                    c1gxq.LIZLLL = jSONObject;
                    c1gxq.LIZ = string;
                    c1gxq.LJIIIZ = true;
                    c1gxq.LJIIJ = new TTLiveWebViewMonitorDefault();
                    HybridMonitor.getInstance().customReport(c1gxq.LIZ());
                    return Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                th = th2;
                string = "";
            }
            C1GXQ c1gxq2 = new C1GXQ("bdx_monitor_container_coverage_web_pv");
            JSONObject jSONObject2 = new JSONObject();
            String str3 = aCallableS7S2000000_31.s0;
            String str22 = aCallableS7S2000000_31.s1;
            jSONObject2.put("web_url", str3);
            jSONObject2.put("webview_class", str22);
            c1gxq2.LIZLLL = jSONObject2;
            c1gxq2.LIZ = string;
            c1gxq2.LJIIIZ = true;
            c1gxq2.LJIIJ = new TTLiveWebViewMonitorDefault();
            HybridMonitor.getInstance().customReport(c1gxq2.LIZ());
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS7S2000000_31 aCallableS7S2000000_31) {
        ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
        TaskConfig taskConfig = new TaskConfig("");
        taskConfig.setCdnUrl(aCallableS7S2000000_31.s1);
        CustomLoaderConfig customLoaderConfig = new CustomLoaderConfig(false);
        customLoaderConfig.setLoaderSequence(CollectionsKt__CollectionsKt.mutableListOf(LoaderType.CDN));
        taskConfig.setDynamic(2);
        taskConfig.setLoaderConfig(customLoaderConfig);
        if (resourceLoaderServiceWith.loadSync("", taskConfig) != null) {
            int iLIZ = C1200540hEn.LIZ(aCallableS7S2000000_31.s0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadLynxRes: done, status=");
            sb.append(iLIZ);
            sb.append(", schema=");
            sb.append(aCallableS7S2000000_31.s0);
            C1200500hEj.LJII("LynxResPreloader", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preloadLynxRes: failed, schema=");
            sb2.append(aCallableS7S2000000_31.s0);
            C1200500hEj.LJ("LynxResPreloader", StringBuilderCache.release(sb2), null);
        }
        return Unit.INSTANCE;
    }

    public ACallableS7S2000000_31(String str, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
