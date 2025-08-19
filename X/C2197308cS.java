package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.view.TitleBarRightBtn;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.08cS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public /* synthetic */ class C2197308cS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TitleBarRightBtn.values().length];
        try {
            iArr[TitleBarRightBtn.SHARE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.vie3.tit.DefaultBulletTitleBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TitleBarRightBtn.REPORT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.vie3.tit.DefaultBulletTitleBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
