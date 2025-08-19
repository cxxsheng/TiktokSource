package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.widget.AIGCPortraitTopBannerUiState;

/* renamed from: X.0GT3, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GT3 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AIGCPortraitTopBannerUiState.values().length];
        try {
            iArr[AIGCPortraitTopBannerUiState.SHOW_PORTRAIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.w.AIGCPortraitTopBannerView$observeUiState$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIGCPortraitTopBannerUiState.ADD_PORTRAIT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.al.w.AIGCPortraitTopBannerView$observeUiState$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIGCPortraitTopBannerUiState.SHOW_PORTRAIT_LOADING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.al.w.AIGCPortraitTopBannerView$observeUiState$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
