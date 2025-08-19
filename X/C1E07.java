package X;

import com.bytedance.android.format.utils.ConstValue$LinkStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1E07, reason: invalid class name */
/* loaded from: classes46.dex */
public /* synthetic */ class C1E07 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ConstValue$LinkStatus.values().length];
        try {
            iArr[ConstValue$LinkStatus.LINK_STATUS_EMPTY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.fee73.cloudplay.FormatLiveCloudPlayManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ConstValue$LinkStatus.LINK_STATUS_INITIALIZING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.for.l.fee73.cloudplay.FormatLiveCloudPlayManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ConstValue$LinkStatus.LINK_STATUS_NORMAL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.for.l.fee73.cloudplay.FormatLiveCloudPlayManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ConstValue$LinkStatus.LINK_STATUS_ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.for.l.fee73.cloudplay.FormatLiveCloudPlayManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
