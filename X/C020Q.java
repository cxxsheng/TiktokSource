package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.020Q, reason: invalid class name */
/* loaded from: classes.dex */
public final class C020Q {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_aweme_skylight_frequency", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.listen.v2.util.SkyLightUtils", "com.ss.android.ugc.aweme.listen.v2.util.SkyLightUtils", "logSkyLightFrequencyHit", "(Ljava/lang/String;)V", "0");
    }
}
