package X;

import O.O;
import android.net.nsd.NsdServiceInfo;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.LiveStartDiscoveryServiceResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0n20, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423250n20 implements InterfaceC1429080nBP {
    public final /* synthetic */ C1423200n1v LIZ;
    public final /* synthetic */ CallContext LIZIZ;

    @Override // X.InterfaceC1429080nBP
    public final void LIZ(String str) {
        this.LIZ.finishWithSuccess();
        CallContext callContext = this.LIZIZ;
        try {
            HashMap map = new HashMap();
            map.put("bizCode", 1);
            map.put("code", 1);
            callContext.sendJsEvent("onServiceInfoChange", map);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.LiveStartDiscoveryServiceMethod$invoke$1", "onStarted", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStarted ");
        sb.append(str);
        ALogger.i("DiscoverServicesMethod", StringBuilderCache.release(sb));
        this.LIZ.getClass();
    }

    @Override // X.InterfaceC1429080nBP
    public final void LIZJ(String str) {
        CallContext callContext = this.LIZIZ;
        try {
            HashMap map = new HashMap();
            map.put("bizCode", 2);
            map.put("code", 1);
            callContext.sendJsEvent("onServiceInfoChange", map);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.LiveStartDiscoveryServiceMethod$invoke$1", "onStopped", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.LIZ.b.clear();
        ALogger.i("DiscoverServicesMethod", O.C("onStopped ", str));
    }

    @Override // X.InterfaceC1429080nBP
    public final void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("DiscoverServicesMethod", O.C("startFailed:", msg));
        C1423200n1v c1423200n1v = this.LIZ;
        LiveStartDiscoveryServiceResultModel liveStartDiscoveryServiceResultModel = new LiveStartDiscoveryServiceResultModel();
        liveStartDiscoveryServiceResultModel.LIZIZ(LiveStartDiscoveryServiceResultModel.Code.Failed);
        liveStartDiscoveryServiceResultModel.LIZ(0);
        liveStartDiscoveryServiceResultModel.LIZJ(msg);
        c1423200n1v.finishWithResult(liveStartDiscoveryServiceResultModel);
        CallContext callContext = this.LIZIZ;
        try {
            HashMap map = new HashMap();
            map.put("code", 1);
            map.put("bizCode", -1);
            map.put("message", msg);
            callContext.sendJsEvent("onServiceInfoChange", map);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.LiveStartDiscoveryServiceMethod$invoke$1", "startFailed", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC1429080nBP
    public final void LIZIZ(NsdServiceInfo nsdServiceInfo, C1423260n21 c1423260n21) {
        String strSubstring;
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onServiceResolved serviceInfo:");
        sb.append(nsdServiceInfo);
        ALogger.i("DiscoverServicesMethod", StringBuilderCache.release(sb));
        if (c1423260n21 == null && nsdServiceInfo != null) {
            InetAddress host = nsdServiceInfo.getHost();
            if (host != null) {
                strSubstring = host.getHostName();
            } else {
                strSubstring = null;
            }
            int port = nsdServiceInfo.getPort();
            if (strSubstring != null) {
                if (StringsKt__StringsJVMKt.startsWith$default(strSubstring, "/", false, 2, null)) {
                    strSubstring = strSubstring.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                CallContext callContext = this.LIZIZ;
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    String serviceName = nsdServiceInfo.getServiceName();
                    String str = "";
                    if (serviceName == null) {
                        serviceName = "";
                    }
                    jSONObject2.put("serviceName", serviceName);
                    String serviceType = nsdServiceInfo.getServiceType();
                    if (serviceType != null) {
                        str = serviceType;
                    }
                    jSONObject2.put("serviceType", str);
                    jSONObject2.put("host", strSubstring);
                    jSONObject2.put("port", port);
                    JSONObject jSONObject3 = new JSONObject();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onServiceResolved attributes:");
                    Map<String, byte[]> attributes = nsdServiceInfo.getAttributes();
                    if (attributes != null) {
                        numValueOf = Integer.valueOf(attributes.size());
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    ALogger.i("DiscoverServicesMethod", StringBuilderCache.release(sb2));
                    Map<String, byte[]> attributes2 = nsdServiceInfo.getAttributes();
                    if (attributes2 != null) {
                        for (Map.Entry<String, byte[]> entry : attributes2.entrySet()) {
                            String key = entry.getKey();
                            byte[] value = entry.getValue();
                            if (key != null && !StringsKt__StringsKt.isBlank(key)) {
                                if (value == null) {
                                    jSONObject3.put(key, (Object) null);
                                } else {
                                    jSONObject3.put(key, new String(value, Charsets.UTF_8));
                                }
                            }
                        }
                    }
                    jSONObject2.put(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                    jSONObject.put("data", jSONObject2);
                    jSONObject.put("code", 1);
                    jSONObject.put("bizCode", 0);
                    callContext.sendJsEvent("onServiceInfoChange", jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.LiveStartDiscoveryServiceMethod$invoke$1", "onServiceFoundCallback", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    public C1423250n20(CallContext callContext, String str, C1423200n1v c1423200n1v) {
        this.LIZ = c1423200n1v;
        this.LIZIZ = callContext;
    }
}
