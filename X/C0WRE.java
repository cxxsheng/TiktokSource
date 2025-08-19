package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* renamed from: X.0WRE, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WRE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_success", i);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("c2_internal_cache", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.inner.InternalFlowFactory", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.inner.InternalFlowFactory", "mobInternalCache", "(ILjava/lang/String;)V", "0");
    }
}
