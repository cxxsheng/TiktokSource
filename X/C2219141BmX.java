package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BmX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219141BmX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", "self");
        eventMapBuilderNewBuilder.appendParam("method", method);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cert_verify_start", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.cert.tracker.CertTracker", "com.ss.android.ugc.aweme.cert.tracker.CertTracker", "mobCertVerifyStart", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZ(int i, String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", "self");
        eventMapBuilderNewBuilder.appendParam("method", method);
        eventMapBuilderNewBuilder.appendParam("result", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cert_verify_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.cert.tracker.CertTracker", "com.ss.android.ugc.aweme.cert.tracker.CertTracker", "mobCertVerifyFinish", "(Ljava/lang/String;I)V", "0");
    }

    public static void LIZJ(int i, long j, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        long jCurrentTimeMillis = System.currentTimeMillis();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", type);
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis - j);
        eventMapBuilderNewBuilder.appendParam("result", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cert_plugin_try_preload_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.cert.tracker.CertTracker", "com.ss.android.ugc.aweme.cert.tracker.CertTracker", "mobPreloadFinish", "(Ljava/lang/String;JI)V", "0");
    }
}
