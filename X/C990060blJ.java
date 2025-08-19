package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyDualThemeManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0blJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C990060blJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NearbyDualThemeManager.ThemeMode.values().length];
        try {
            iArr[NearbyDualThemeManager.ThemeMode.Light.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.NearbyDualThemeManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyDualThemeManager.ThemeMode.WithSys.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.aw.groupon.con.im.NearbyDualThemeManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
