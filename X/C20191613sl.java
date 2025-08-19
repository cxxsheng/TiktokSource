package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageTouteBundleKey;

/* renamed from: X.13sl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public /* synthetic */ class C20191613sl {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[HomePageTouteBundleKey.values().length];
        try {
            iArr[HomePageTouteBundleKey.TabId.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.lan20.ro.HomePageRouteAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HomePageTouteBundleKey.Url.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.lan20.ro.HomePageRouteAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HomePageTouteBundleKey.ActivityId.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ho.lan20.ro.HomePageRouteAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
