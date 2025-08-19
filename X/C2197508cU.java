package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.view.TitleBarRightBtn;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.08cU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public /* synthetic */ class C2197508cU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TitleBarRightBtn.values().length];
        try {
            iArr[TitleBarRightBtn.SHARE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.vie3.BulletCommonTitleBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TitleBarRightBtn.REPORT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.vie3.BulletCommonTitleBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TitleBarRightBtn.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bul.vie3.BulletCommonTitleBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
