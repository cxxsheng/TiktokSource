package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14L8, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14L8 {
    public static int LIZ = 1;

    @JvmStatic
    public static final void LIZIZ(int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("duration", i);
        eventMapBuilderNewBuilder.appendParam("is_cold_launch", LIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("scan_first_frame", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.qrcode.monitor.ScanMonitor", "com.ss.android.ugc.aweme.qrcode.monitor.ScanMonitor", "mobScanFirstFrame", "(Ljava/lang/String;I)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZJ(int i, String enterFrom, String source) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(source, "source");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("duration", i);
        eventMapBuilderNewBuilder.appendParam("scan_source", source);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("scan_identify_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.qrcode.monitor.ScanMonitor", "com.ss.android.ugc.aweme.qrcode.monitor.ScanMonitor", "mobScanIdentifyTime", "(Ljava/lang/String;ILjava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZ(int i, long j, String str, boolean z) {
        int i2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("camera_has_opened", i);
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_qr_code_scanned", i2);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_code_scan_exit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.qrcode.monitor.ScanMonitor", "com.ss.android.ugc.aweme.qrcode.monitor.ScanMonitor", "mobExitScanPage", "(Ljava/lang/String;IZJ)V", ProfileManager.VERSION);
    }
}
