package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YYK, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YYK {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(View view, String str) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!C168300dy.LIZ || str == null) {
            return true;
        }
        try {
            Activity activity = ViewUtils.getActivity(view);
            if (!(activity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activity) == null) {
                return true;
            }
            SearchIntermediateViewModel.Companion.getClass();
            Integer value = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity).tl1().getValue();
            if (value == null) {
                return true;
            }
            return Intrinsics.areEqual(str, C1165780gKj.LJ(value.intValue()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xs.ba.hor14", "neeanc", "java/lang/Throwable", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(th, "HorizontalHelper.needAnchor");
            return true;
        }
    }
}
