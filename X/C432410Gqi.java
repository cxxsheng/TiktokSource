package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.aweme.music.MusicConfigStrategy;

/* renamed from: X.0Gqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C432410Gqi {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MusicConfigStrategy.values().length];
        try {
            iArr[MusicConfigStrategy.NoneMusic.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.for1.ph.PhotosShareSingleImageComposerKt$getPhotosShareViewComposerNew$1$2$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicConfigStrategy.Hot.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.ext.for1.ph.PhotosShareSingleImageComposerKt$getPhotosShareViewComposerNew$1$2$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicConfigStrategy.Specify.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.ext.for1.ph.PhotosShareSingleImageComposerKt$getPhotosShareViewComposerNew$1$2$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
