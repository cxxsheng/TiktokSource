package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcFileUtils;

/* renamed from: X.0Khw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public /* synthetic */ class C528890Khw {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EcFileUtils.WorkspaceDir.values().length];
        try {
            iArr[EcFileUtils.WorkspaceDir.DOWNLOADS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.ut.EcFileUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EcFileUtils.WorkspaceDir.PREVIEW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mem1.clo2.ut.EcFileUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EcFileUtils.WorkspaceDir.SDK.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.mem1.clo2.ut.EcFileUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EcFileUtils.WorkspaceDir.IMAGE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.mem1.clo2.ut.EcFileUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EcFileUtils.WorkspaceDir.VIDEO_INFO.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.mem1.clo2.ut.EcFileUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EcFileUtils.WorkspaceDir.UPLOAD.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.mem1.clo2.ut.EcFileUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
