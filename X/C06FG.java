package X;

import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.06FG, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C06FG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ILiveRecordService.RecordStatus.values().length];
        try {
            iArr[ILiveRecordService.RecordStatus.RECORDING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.wid1.del.Landscape4thDelegate$recordStatusChangeListener$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILiveRecordService.RecordStatus.FINISH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.wid1.del.Landscape4thDelegate$recordStatusChangeListener$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
