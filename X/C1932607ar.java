package X;

import com.bytedance.android.livesdk.revenue.toolbar.RevResKeyEnum;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarConstants;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.07ar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public /* synthetic */ class C1932607ar {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[RevResKeyEnum.values().length];
        try {
            iArr[RevResKeyEnum.STATIC_ICON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.to.RevNewToolbarServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RevResKeyEnum.GUIDE_ANIM_ICON.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.rev1.se.to.RevNewToolbarServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RevResKeyEnum.INTRO_CARD_SHOW_ANIM.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.rev1.se.to.RevNewToolbarServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RevResKeyEnum.INTRO_CARD_HIDE_ANIM.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.rev1.se.to.RevNewToolbarServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[RevToolbarConstants.values().length];
        try {
            iArr2[RevToolbarConstants.Gift.ordinal()] = 1;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.rev1.se.to.RevNewToolbarServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[RevToolbarConstants.BackUpBorder.ordinal()] = 2;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.li.rev1.se.to.RevNewToolbarServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
