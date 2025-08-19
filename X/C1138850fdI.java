package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fdI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1138850fdI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String reason, String enterFrom) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("phase", "did_fail");
        eventMapBuilderNewBuilder.appendParam("proxy_id", str);
        eventMapBuilderNewBuilder.appendParam("error_code", reason);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lite_proxy_router", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.RouterProxyMob", "com.ss.android.ugc.aweme.utils.RouterProxyMob", "mobFailed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
