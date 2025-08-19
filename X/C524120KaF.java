package X;

import com.bytedance.android.live.core.log.ALogger;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0KaF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524120KaF {
    public static final C524120KaF LIZ = new C524120KaF();

    public static void LIZ(C524120KaF c524120KaF, String msg) {
        c524120KaF.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("live_hybrid", msg);
    }

    public final void LIZIZ(String event, JSONObject params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        LIZ(this, "sendLog " + event + ' ' + params);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(event, params, "com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.infrastructure.log.LiveHybridLog", "com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.infrastructure.log.LiveHybridLog", "sendLog", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }
}
