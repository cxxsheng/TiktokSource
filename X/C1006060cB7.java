package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.basic.experiment.NearbyTabSingleClickExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cB7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1006060cB7 {
    public static boolean LIZ() {
        if (C1000430c22.LIZLLL || C1117390f4g.LIZ() || !NearbyTabSingleClickExperiment.LIZJ || Keva.getRepo("nearby_tab_bottom_guide").getBoolean("key_nearby_tap_bottom_guide_shown", false)) {
            return false;
        }
        return true;
    }

    public static void LIZIZ() {
        AhaUtil.LIZ().getClass();
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity != null) {
            FragmentActivity activity = (FragmentActivity) mainActivity;
            Intrinsics.checkNotNullParameter(activity, "activity");
            ((C1004420c8T) ViewModelProviders.of(activity).get(C1004420c8T.class)).b.setValue(Boolean.TRUE);
            Keva.getRepo("nearby_tab_bottom_guide").storeBoolean("key_nearby_tap_bottom_guide_shown", true);
        }
    }
}
