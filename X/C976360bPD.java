package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2AtomicTaskSetting;

/* renamed from: X.0bPD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976360bPD {
    public static C979050bTY LIZ(Fragment fragment) {
        if (!((Boolean) NearbyC2AtomicTaskSetting.LIZ.getValue()).booleanValue() || fragment == null || fragment.getActivity() == null) {
            return null;
        }
        return (C979050bTY) ViewModelProviders.of(fragment).get("nearby_atomic_task", C979050bTY.class);
    }
}
