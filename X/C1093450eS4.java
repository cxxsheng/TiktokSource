package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eS4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093450eS4 {
    @JvmStatic
    public static AutoPlayViewModel LIZ(Context context) {
        if (context instanceof FragmentActivity) {
            return (AutoPlayViewModel) ViewModelProviders.of((FragmentActivity) context).get(AutoPlayViewModel.class);
        }
        return null;
    }

    @JvmStatic
    public static boolean LIZIZ(String str) {
        AutoPlayViewModel autoPlayViewModelLIZ;
        if (!Intrinsics.areEqual(str, "homepage_hot")) {
            return false;
        }
        AutoPlayExperiment.LIZ.getClass();
        if (AutoPlayExperiment.LIZJ() || (autoPlayViewModelLIZ = LIZ(ActivityUtil.INSTANCE.LIZJ())) == null || !autoPlayViewModelLIZ.Zk1()) {
            return false;
        }
        return true;
    }
}
