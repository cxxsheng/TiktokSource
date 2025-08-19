package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0XAn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C848580XAn {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IDanmakuTheme.Mode.values().length];
        try {
            iArr[IDanmakuTheme.Mode.Dark.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ul.render2.skity.PaintThemeManager$themeFactory$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IDanmakuTheme.Mode.Light.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.dan.ul.render2.skity.PaintThemeManager$themeFactory$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
