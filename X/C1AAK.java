package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.InnerUploadErr;

/* renamed from: X.1AAK, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1AAK {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InnerUploadErr.values().length];
        try {
            iArr[InnerUploadErr.INIT_FAIL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.fou.CloudAlbumServiceImplKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InnerUploadErr.CREATE_FAIL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mem1.clo2.fou.CloudAlbumServiceImplKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InnerUploadErr.IMPORT_FAIL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.mem1.clo2.fou.CloudAlbumServiceImplKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InnerUploadErr.ADD_FAIL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.mem1.clo2.fou.CloudAlbumServiceImplKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InnerUploadErr.DURING_UPLOAD_FAIL.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.mem1.clo2.fou.CloudAlbumServiceImplKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InnerUploadErr.OBSERVE_FAIL.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.mem1.clo2.fou.CloudAlbumServiceImplKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
