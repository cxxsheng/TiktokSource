package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.plugin.autodownload.model.DownloadOnDemandStruct;

/* renamed from: X.1Fk2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public /* synthetic */ class C2319511Fk2 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DownloadOnDemandStruct.DeviceType.values().length];
        LIZ = iArr;
        try {
            iArr[DownloadOnDemandStruct.DeviceType.LOW_DEVICE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.aut16.mo.DownloadOnDemandStruct$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[DownloadOnDemandStruct.DeviceType.MID_DEVICE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.plu.aut16.mo.DownloadOnDemandStruct$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[DownloadOnDemandStruct.DeviceType.HIGH_DEVICE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.plu.aut16.mo.DownloadOnDemandStruct$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
