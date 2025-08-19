package X;

import android.content.Context;
import com.bytedance.android.ec.hybrid.card.util.ECHybridLogger;
import com.bytedance.android.ec.hybrid.monitor.ECHybridMonitorUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.crash.Npth;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Myy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C590410Myy {
    public static final C590410Myy LIZ = new C590410Myy();

    public static void LIZ(final String name, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(name, "name");
        ECHybridMonitorUtil.INSTANCE.getClass();
        Single.fromCallable(new Callable() { // from class: X.0NGQ
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (ECHybridMonitorUtil.LIZ) {
                    ECHybridMonitorUtil eCHybridMonitorUtil = ECHybridMonitorUtil.INSTANCE;
                    String str = name;
                    JSONObject jSONObject4 = jSONObject;
                    JSONObject jSONObject5 = jSONObject2;
                    JSONObject jSONObject6 = jSONObject3;
                    eCHybridMonitorUtil.getClass();
                    ECHybridMonitorUtil.LJFF(str, jSONObject4, jSONObject5, jSONObject6);
                } else {
                    ECHybridMonitorUtil eCHybridMonitorUtil2 = ECHybridMonitorUtil.INSTANCE;
                    final String str2 = name;
                    final JSONObject jSONObject7 = jSONObject;
                    final JSONObject jSONObject8 = jSONObject2;
                    final JSONObject jSONObject9 = jSONObject3;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.ec.hybrid.monitor.ECHybridMonitorUtil$monitorEvent$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            ECHybridMonitorUtil eCHybridMonitorUtil3 = ECHybridMonitorUtil.INSTANCE;
                            String str3 = str2;
                            JSONObject jSONObject10 = jSONObject7;
                            JSONObject jSONObject11 = jSONObject8;
                            JSONObject jSONObject12 = jSONObject9;
                            eCHybridMonitorUtil3.getClass();
                            ECHybridMonitorUtil.LJFF(str3, jSONObject10, jSONObject11, jSONObject12);
                            return Unit.INSTANCE;
                        }
                    };
                    synchronized (eCHybridMonitorUtil2) {
                        HybridAppInfoService hybridAppInfoService = HybridAppInfoService.INSTANCE;
                        Context applicationContext = hybridAppInfoService.getApplicationContext();
                        if (!ECHybridMonitorUtil.LIZ && applicationContext != null) {
                            JSONObject jSONObject10 = new JSONObject();
                            jSONObject10.put("device_id", hybridAppInfoService.getServerDeviceId());
                            jSONObject10.put("host_aid", hybridAppInfoService.getAppId());
                            jSONObject10.put("sdk_version", 39600);
                            jSONObject10.put("channel", hybridAppInfoService.getChannel());
                            jSONObject10.put(Constants.EXTRA_KEY_APP_VERSION, hybridAppInfoService.getAppVersion());
                            jSONObject10.put("app_version_name", hybridAppInfoService.getAppVersionName());
                            jSONObject10.put("update_version_code", hybridAppInfoService.getUpdateVersionCode());
                            SDKMonitorUtils.initMonitor(applicationContext, "6688", jSONObject10, new SDKMonitor.IGetExtendParams() { // from class: X.0NGR
                                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                                public final String getSessionId() {
                                    return null;
                                }

                                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                                public final Map<String, String> getCommonParams() {
                                    Pair[] pairArr = new Pair[1];
                                    String appId = HybridAppInfoService.INSTANCE.getAppId();
                                    if (appId == null) {
                                        appId = "";
                                    }
                                    pairArr[0] = new Pair("host_aid", appId);
                                    return MapsKt__MapsKt.mutableMapOf(pairArr);
                                }
                            });
                            Npth.registerSdk(6688, String.valueOf(39600));
                            ECHybridMonitorUtil.LIZ = true;
                            function0.invoke();
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }).subscribeOn(Schedulers.io()).subscribe();
        ECHybridLogger eCHybridLogger = ECHybridLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitorEvent, name: ");
        sb.append(name);
        sb.append(", category: ");
        sb.append(jSONObject);
        sb.append(", metric: ");
        sb.append(jSONObject2);
        String strRelease = StringBuilderCache.release(sb);
        eCHybridLogger.getClass();
        ECHybridLogger.LIZ(strRelease);
    }
}
