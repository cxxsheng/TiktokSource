package X;

import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.bridge.js.spec.JsBridgeContext;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pKx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1511880pKx implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1511890pKy a;
    public final /* synthetic */ JSONObject b;
    public final /* synthetic */ JsBridgeContext c;

    public RunnableC1511880pKx(C1511890pKy c1511890pKy, JSONObject jSONObject, JsBridgeContext jsBridgeContext) {
        this.a = c1511890pKy;
        this.b = jSONObject;
        this.c = jsBridgeContext;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0pCQ] */
    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject = this.b;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        final ?? r6 = new XBridgeMethod.Callback() { // from class: X.0pCQ
            @Override // com.bytedance.ies.xbridge.XBridgeMethod.Callback
            public final void invoke(Map<String, Object> map) {
                Object obj = map.get("data");
                if (obj instanceof Map) {
                    this.LIZ.c.callback(BridgeResult.Companion.createSuccessResult(new JSONObject((Map) obj), null));
                } else {
                    this.LIZ.c.callback(BridgeResult.Companion.createSuccessResult(new JSONObject(map), null));
                }
            }
        };
        XBridgeMethod xBridgeMethod = this.a.LIZIZ;
        DefaultXReadableMapImpl defaultXReadableMapImpl = new DefaultXReadableMapImpl(jSONObject);
        C1511890pKy c1511890pKy = this.a;
        C1511900pKz c1511900pKz = c1511890pKy.LIZJ.LIZLLL;
        String str = c1511890pKy.LIZ;
        c1511900pKz.getClass();
        final C1511910pL0 c1511910pL0 = new C1511910pL0(c1511900pKz, str, c1511900pKz.LIZIZ);
        c1511910pL0.LIZ = SystemClock.elapsedRealtime();
        xBridgeMethod.handle(defaultXReadableMapImpl, new XBridgeMethod.Callback() { // from class: X.0pL1
            @Override // com.bytedance.ies.xbridge.XBridgeMethod.Callback
            public final void invoke(Map<String, Object> map) throws JSONException {
                String path;
                String path2;
                r6.invoke(map);
                C1511910pL0 c1511910pL02 = c1511910pL0;
                c1511910pL02.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime() - c1511910pL02.LIZ;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("delta", jElapsedRealtime);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("bridge", c1511910pL02.LIZIZ);
                Uri uri = c1511910pL02.LIZJ;
                if (uri == null || (path = uri.getPath()) == null) {
                    path = "unknown";
                }
                jSONObject3.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
                jSONObject3.put("container_id", c1511910pL02.LIZLLL.LIZ);
                jSONObject3.put("execute_in_main_thread", Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) ? 1 : 0);
                C1158560g95.onMonitorEvent("ug_sdk_luckycat_bridge_monitor", 0, null, jSONObject3, jSONObject2, null);
                LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                if (luckyCatConfigManager.isDebug()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("name = ");
                    sb.append(c1511910pL02.LIZIZ);
                    sb.append(", ts = ");
                    sb.append(jElapsedRealtime);
                    sb.append(", path=");
                    Uri uri2 = c1511910pL02.LIZJ;
                    if (uri2 != null) {
                        path2 = uri2.getPath();
                    } else {
                        path2 = null;
                    }
                    sb.append(path2);
                    C1160410gC4.LIZ("BridgeCallMonitor", StringBuilderCache.release(sb));
                }
            }
        }, XBridgePlatformType.LYNX);
    }
}
