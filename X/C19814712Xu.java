package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;

/* renamed from: X.12Xu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C19814712Xu {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[ILunaDownloadButton.DownloadState.values().length];
        try {
            iArr[ILunaDownloadButton.DownloadState.DISABLE_READY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.LunaDownloadButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILunaDownloadButton.DownloadState.DISABLE_DEFAULT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.lun.LunaDownloadButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILunaDownloadButton.DownloadState.DISABLE_FOROCE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ds.lun.LunaDownloadButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILunaDownloadButton.DownloadState.READY.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ds.lun.LunaDownloadButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILunaDownloadButton.DownloadState.PAUSE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ds.lun.LunaDownloadButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILunaDownloadButton.DownloadState.RETRY_DOWNLOAD.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.ds.lun.LunaDownloadButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILunaDownloadButton.DownloadState.RESUME_AND_NEW_DIALOG.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.ds.lun.LunaDownloadButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILunaDownloadButton.DownloadState.IN_PROGRESS.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.ds.lun.LunaDownloadButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILunaDownloadButton.DownloadState.GONE.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.ds.lun.LunaDownloadButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILunaDownloadButton.DownloadState.INSTALLING.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.ds.lun.LunaDownloadButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILunaDownloadButton.DownloadState.PERFORM_INSTALL.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.ds.lun.LunaDownloadButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILunaDownloadButton.DownloadState.GUIDE_TO_LUNA.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.ds.lun.LunaDownloadButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[ILunaDownloadButton.GuideSceneStyle.values().length];
        try {
            iArr2[ILunaDownloadButton.GuideSceneStyle.DIALOG_V2.ordinal()] = 1;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.s.a.u.aw.ds.lun.LunaDownloadButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ILunaDownloadButton.GuideSceneStyle.ANCHOR_PLAYLIST_WITH_UPLOAD.ordinal()] = 2;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.s.a.u.aw.ds.lun.LunaDownloadButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ILunaDownloadButton.GuideSceneStyle.ANCHOR_PLAYLIST.ordinal()] = 3;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.s.a.u.aw.ds.lun.LunaDownloadButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ILunaDownloadButton.GuideSceneStyle.ARTIST_DIALOG.ordinal()] = 4;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.s.a.u.aw.ds.lun.LunaDownloadButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ILunaDownloadButton.GuideSceneStyle.DIALOG_V1.ordinal()] = 5;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.s.a.u.aw.ds.lun.LunaDownloadButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ILunaDownloadButton.GuideSceneStyle.MINI_BOTTOM_BAR.ordinal()] = 6;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.s.a.u.aw.ds.lun.LunaDownloadButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
