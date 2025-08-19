package X;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KJh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C519620KJh {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ() {
        EventCenter.enqueueEvent(new Event("dissmiss_all_popup", System.currentTimeMillis(), null));
    }

    public static void LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        List<Fragment> fragments = supportFragmentManager.getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if ((fragment instanceof DialogFragment) && fragment.isVisible()) {
                ((DialogFragment) fragment).dismiss();
            }
        }
        LIZIZ();
    }
}
