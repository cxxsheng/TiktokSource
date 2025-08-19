package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.sdk.param.StatusFontMode;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0g2c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1154550g2c {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[StatusFontMode.values().length];
        try {
            iArr[StatusFontMode.DARK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.tas1.bul.TaskPageBulletFragment$bulletLifeCycle$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
