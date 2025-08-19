package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.sdk.param.NavBtnType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0q4V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1540120q4V {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NavBtnType.values().length];
        try {
            iArr[NavBtnType.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.v.BaseBulletTitleBarProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NavBtnType.REPORT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ui.com.v.BaseBulletTitleBarProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NavBtnType.SHARE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.bul.ui.com.v.BaseBulletTitleBarProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
