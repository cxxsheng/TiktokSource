package X;

import com.bytedance.bdp.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1Buf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public /* synthetic */ class C2224181Buf {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ResultType.values().length];
        try {
            iArr[ResultType.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.fil.fil20.CopyFileApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ResultType.READ_PERMISSION_DENIED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.cp.im.ha.fil.fil20.CopyFileApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ResultType.WRITE_PERMISSION_DENIED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.cp.im.ha.fil.fil20.CopyFileApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ResultType.NO_SUCH_FILE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.bd.cp.im.ha.fil.fil20.CopyFileApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ResultType.PARENT_FILE_NOT_EXIST.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.bd.cp.im.ha.fil.fil20.CopyFileApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ResultType.OVER_SIZE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.bd.cp.im.ha.fil.fil20.CopyFileApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ResultType.NOT_FILE.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.bd.cp.im.ha.fil.fil20.CopyFileApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
