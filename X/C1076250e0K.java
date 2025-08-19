package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.menu.PopoverMenuLinearLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0e0K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1076250e0K {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PopoverMenuLinearLayout.Index.values().length];
        try {
            iArr[PopoverMenuLinearLayout.Index.FIRST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.du.pop.men.DuxPopoverMenuView$registerPressedCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PopoverMenuLinearLayout.Index.LAST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.du.pop.men.DuxPopoverMenuView$registerPressedCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PopoverMenuLinearLayout.Index.ONLY_ONE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.du.pop.men.DuxPopoverMenuView$registerPressedCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
