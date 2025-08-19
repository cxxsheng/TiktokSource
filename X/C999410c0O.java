package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.container.full.NearbyFullThemeManager;

/* renamed from: X.0c0O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C999410c0O {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NearbyFullThemeManager.ThemeMode.values().length];
        try {
            iArr[NearbyFullThemeManager.ThemeMode.Light.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con.ful2.NearbyFullThemeManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyFullThemeManager.ThemeMode.WithSys.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.con.ful2.NearbyFullThemeManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
