package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02UY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02UY {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, long j, boolean z, String errorMsg, String url, String realUrl) {
        String str;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(realUrl, "realUrl");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        eventMapBuilderNewBuilder.appendParam("error_msg", errorMsg);
        eventMapBuilderNewBuilder.appendParam("url", url);
        eventMapBuilderNewBuilder.appendParam("real_url", realUrl);
        eventMapBuilderNewBuilder.appendParam("cost_time", j);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_proxy_success", str);
        TrackerAttributionWrapper.LIZJ("ug_toufang_link_proxy", "com.ss.android.ugc.aweme.deeplink.ab.link_proxy.UGLinkProxyMobHelper", "com.ss.android.ugc.aweme.deeplink.ab.link_proxy.UGLinkProxyMobHelper", "postEvent", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JZ)V", "0", eventMapBuilderNewBuilder.builder());
    }
}
