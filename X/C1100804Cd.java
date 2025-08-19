package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;

/* renamed from: X.04Cd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1100804Cd {
    public static int LIZ() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        ScreenUtils.initScreenSize(appContextManager.getApplicationContext());
        int screenWidth = ScreenUtils.getScreenWidth(appContextManager.getApplicationContext());
        int screenHeight = ScreenUtils.getScreenHeight(appContextManager.getApplicationContext());
        if (PadCommonServiceImpl.LIZJ().isInPadLandscapeMode()) {
            screenHeight = screenWidth;
            screenWidth = screenHeight;
        }
        if (screenWidth * 2 <= screenHeight) {
            C14HE.LJIILIIL(appContextManager.getApplicationContext());
        }
        return (int) ((screenWidth * 9.0f) / 16.0f);
    }
}
