package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C860970XjI {
    @JvmStatic
    public static C860400XiN LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        try {
            return (C860400XiN) ViewModelProviders.of(fragment).get(C860400XiN.class);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.sea303", "g", "java/lang/IllegalStateException", ProfileManager.VERSION);
            return null;
        }
    }
}
