package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.config.ITabColorThemeManagerProxy;

/* renamed from: X.19fO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public /* synthetic */ class C21637519fO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ITabColorThemeManagerProxy.ColorMode.values().length];
        try {
            iArr[ITabColorThemeManagerProxy.ColorMode.Dark.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.con1.TabColorThemeManagerProxy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ITabColorThemeManagerProxy.ColorMode.White.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.con1.TabColorThemeManagerProxy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ITabColorThemeManagerProxy.ColorMode.WithSys.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ho.con1.TabColorThemeManagerProxy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
