package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.RecordService;

/* renamed from: X.0R4v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C694220R4v {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RecordService.RecordConfig.RecordApiType.values().length];
        try {
            iArr[RecordService.RecordConfig.RecordApiType.START_RECORD_MP4_ASYNC.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.flowcontrol.se.RecordService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RecordService.RecordConfig.RecordApiType.START_RECORD_MP4.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.flowcontrol.se.RecordService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RecordService.RecordConfig.RecordApiType.START_RECORD_ASYNC.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.flowcontrol.se.RecordService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
