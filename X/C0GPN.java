package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.port.in.aigc.RecordListType;

/* renamed from: X.0GPN, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GPN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RecordListType.values().length];
        try {
            iArr[RecordListType.UNREAD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.AIArchivesRecordListKeva$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RecordListType.COMPLETE_UNREAD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser1.AIArchivesRecordListKeva$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RecordListType.FAIL_UNREAD.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ser1.AIArchivesRecordListKeva$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
