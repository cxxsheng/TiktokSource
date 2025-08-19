package X;

import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cYO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020490cYO {
    public static final boolean LIZ(C1020630cYc c1020630cYc) {
        AbsFragment absFragment;
        Intrinsics.checkNotNullParameter(c1020630cYc, "<this>");
        Fragment fragment = c1020630cYc.b;
        if ((fragment instanceof C20234413zf) && (absFragment = (AbsFragment) fragment) != null && absFragment.getUserVisibleHintCompat() && Intrinsics.areEqual(ActivityStack.getTopActivity(), ActivityStack.getMainActivity()) && !AppMonitor.INSTANCE.isAppBackground()) {
            return true;
        }
        return false;
    }
}
