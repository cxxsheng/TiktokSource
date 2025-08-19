package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;

/* renamed from: X.12Xt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C19814612Xt {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ILunaDownloadButton.DownloadState.values().length];
        try {
            iArr[ILunaDownloadButton.DownloadState.RESUME_AND_NEW_DIALOG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.LunaDownloadButton$setButtonState$7$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILunaDownloadButton.DownloadState.PAUSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.lun.LunaDownloadButton$setButtonState$7$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILunaDownloadButton.DownloadState.RETRY_DOWNLOAD.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ds.lun.LunaDownloadButton$setButtonState$7$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILunaDownloadButton.DownloadState.PERFORM_INSTALL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ds.lun.LunaDownloadButton$setButtonState$7$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
