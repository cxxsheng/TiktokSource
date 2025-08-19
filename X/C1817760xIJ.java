package X;

import com.bytedance.android.xrsdk.api.host.monitor.IXrMonitorApi;
import com.bytedance.android.xrtc.host.monitor.XrMonitorImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.0xIJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817760xIJ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        try {
            C1814570xDA.LIZJ("XrCrashUploadHelper", "onAvCallPageCreate");
            IXrMonitorApi iXrMonitorApiLIZ = XrMonitorImpl.LIZ();
            if (iXrMonitorApiLIZ != null) {
                iXrMonitorApiLIZ.addNpthTags(MapsKt__MapsJVMKt.mapOf(new Pair("xrtc_activity", ProfileManager.VERSION)));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.ut.xrc2", "oavcalpagc", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
