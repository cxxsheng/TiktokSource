package X;

import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ssn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648180ssn {
    public static final boolean LIZIZ() {
        if (!FoldScreenUtils.LJFF() || !((InterfaceC2424509Vg) C0QE0.LIZIZ.getValue(null, C0QE0.LIZ[0])).getEnableGiftPanelFoldFix()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ() {
        try {
            if (!((InterfaceC2424509Vg) C0QE0.LIZIZ.getValue(null, C0QE0.LIZ[0])).getEnableGiftPanelFoldFix()) {
                return false;
            }
            if (!FoldScreenUtils.LJ()) {
                return false;
            }
            return true;
        } catch (ExceptionInInitializerError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.uti.fol58", "isfol1fuscrandsupena2", "java/lang/ExceptionInInitializerError", ProfileManager.VERSION);
            return false;
        }
    }
}
