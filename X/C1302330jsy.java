package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0jsy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1302330jsy {
    public static final C1302330jsy LIZ = new C1302330jsy();

    public final void onEvent(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(eventName, params, "com.ss.android.ugc.aweme.bullet.utils.MonitorUtil", "com.ss.android.ugc.aweme.bullet.utils.MonitorUtil", "onEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }
}
