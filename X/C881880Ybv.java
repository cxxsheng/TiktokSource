package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ybv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881880Ybv {
    public static final boolean LIZ(AppBarLayout appBarLayout) {
        Intrinsics.checkNotNullParameter(appBarLayout, "<this>");
        try {
            if (((int) Math.abs(appBarLayout.getY())) == 0) {
                return false;
            }
            if (Math.abs(appBarLayout.getY()) < appBarLayout.getTotalScrollRange()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ut.ECSearchViewUtilsKt", "iscol10", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
