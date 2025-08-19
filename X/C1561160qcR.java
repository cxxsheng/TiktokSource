package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.LynxEnv;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qcR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561160qcR {
    public static SDKMonitor LIZ;
    public static TransmitHandler LIZIZ;
    public static final C1561170qcS LIZJ;

    static {
        C1561170qcS c1561170qcS = new C1561170qcS();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("host_aid", "7059");
        jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, LynxEnv.inst().getLynxVersion());
        jSONObject.put("update_version_code", LynxEnv.inst().getLynxVersion());
        c1561170qcS.LIZ = jSONObject;
        c1561170qcS.LIZIZ = false;
        c1561170qcS.LIZJ = CollectionsKt__CollectionsJVMKt.listOf("https://mon.snssdk.com/monitor/appmonitor/v2/settings");
        c1561170qcS.LIZLLL = CollectionsKt__CollectionsJVMKt.listOf("https://mon.snssdk.com/monitor/collect");
        LIZJ = c1561170qcS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, X.0qcS] */
    @JvmStatic
    public static final void LIZ(Context context, boolean z) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = LIZJ;
        objectRef.element = r0;
        JSONObject jSONObject = r0.LIZ;
        if (jSONObject != null) {
            String did = ResourceLoader.INSTANCE.with("default_bid", "default_bid").getConfig().getDid();
            if (z) {
                str = "lynx_debug_channel";
            } else {
                str = "lynx_channel";
            }
            jSONObject.put("channel", str);
            jSONObject.put("device_id", did);
        }
        List<String> list = ((C1561170qcS) objectRef.element).LIZJ;
        if (list != null) {
            SDKMonitorUtils.setConfigUrl("7059", list);
        }
        List<String> list2 = ((C1561170qcS) objectRef.element).LIZLLL;
        if (list2 != null) {
            SDKMonitorUtils.setDefaultReportUrl("7059", list2);
        }
        final JSONObject jSONObject2 = ((C1561170qcS) objectRef.element).LIZ;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        jSONObject2.put("sdk_version", "9.2.0");
        SDKMonitorUtils.initMonitor(context, "7059", jSONObject2, new SDKMonitor.IGetExtendParams() { // from class: X.0jZ0
            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public final String getSessionId() {
                return null;
            }

            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public final Map<String, String> getCommonParams() {
                HashMap map = new HashMap();
                String strOptString = jSONObject2.optString("host_aid");
                Intrinsics.checkNotNullExpressionValue(strOptString, "header.optString(\"host_aid\")");
                map.put("host_aid", strOptString);
                if (objectRef.element.LIZIZ) {
                    map.put("oversea", ProfileManager.VERSION);
                }
                return map;
            }
        });
        LIZ = SDKMonitorUtils.getInstance("7059");
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("lynx_sdk_monitor");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "LynxSdkMonitor_initSDKMonitor_handler");
        LIZIZ = transmitHandler;
    }
}
