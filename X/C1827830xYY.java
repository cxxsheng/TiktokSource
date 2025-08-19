package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;

/* renamed from: X.0xYY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1827830xYY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EffectResourceStickerView.InvokeDownloadingMethod.values().length];
        try {
            iArr[EffectResourceStickerView.InvokeDownloadingMethod.STATE_DOWNLOADED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.textimageview.EffectResourceStickerView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EffectResourceStickerView.InvokeDownloadingMethod.STATE_NOT_DOWNLOAD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.t.v.w.textimageview.EffectResourceStickerView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EffectResourceStickerView.InvokeDownloadingMethod.STATE_DOWNLOADING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.t.v.w.textimageview.EffectResourceStickerView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EffectResourceStickerView.InvokeDownloadingMethod.STATE_DOWNLOAD_PROGRESS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.t.v.w.textimageview.EffectResourceStickerView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
