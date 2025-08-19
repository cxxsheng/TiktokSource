package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.PrefetchResult;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.0KTV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KTV {
    public static final C0KPH LIZ(PrefetchResult result, Number prefetchStatus) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(prefetchStatus, "prefetchStatus");
        C0KPH c0kph = (C0KPH) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C0KPH.class));
        c0kph.setHttpCode(result.LIZ);
        c0kph.setClientCode(null);
        c0kph.setHeader(result.LIZIZ);
        c0kph.setPrefetchStatus(prefetchStatus);
        try {
            ConvertUtils convertUtils = ConvertUtils.INSTANCE;
            JSONObject body = result.getBody();
            if (body == null) {
                body = new JSONObject();
            }
            c0kph.setResponse(convertUtils.jsonToMap(body));
            return c0kph;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.n.xre10", "tresmod", "java/lang/Throwable", ProfileManager.VERSION);
            return c0kph;
        }
    }
}
