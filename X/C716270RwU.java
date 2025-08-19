package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.view.DuxActionSheetPrompt;
import com.ss.android.ugc.aweme.view.DuxAlertDialogPrompt;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import com.ss.android.ugc.aweme.view.DuxPopoverPrompt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RwU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C716270RwU {
    public static C744740T3d LIZIZ(Activity activity, C0S0W config, C716280RwV popoverConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(popoverConfig, "popoverConfig");
        C744740T3d c744740T3d = new C744740T3d(activity, config, popoverConfig.LIZ, 70, null);
        c744740T3d.LJIIL = popoverConfig.LIZIZ;
        DuxPopoverPrompt.ArrowLocation location = popoverConfig.LIZJ;
        Intrinsics.checkNotNullParameter(location, "location");
        c744740T3d.LJIILIIL = location;
        return c744740T3d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static DuxPopoverPrompt LIZ(Activity activity, C0S0W config, C716280RwV popoverConfig, Function0 function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(popoverConfig, "popoverConfig");
        DuxPopoverPrompt duxPopoverPrompt = new DuxPopoverPrompt(activity, config, popoverConfig.LIZ, false, 0 == true ? 1 : 0, function0, 16);
        duxPopoverPrompt.LJIIL = popoverConfig.LIZIZ;
        DuxPopoverPrompt.ArrowLocation location = popoverConfig.LIZJ;
        Intrinsics.checkNotNullParameter(location, "location");
        duxPopoverPrompt.LJIILIIL = location;
        return duxPopoverPrompt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static DuxMultiStylePrompt LIZJ(FragmentActivity fragmentActivity, DuxMultiStylePrompt.Style style, C0S0W config, View view, Function0 function0) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(config, "config");
        int i = C716250RwS.LIZ[style.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return new DuxAlertDialogPrompt(fragmentActivity, config);
                }
                throw new NoWhenBranchMatchedException();
            }
            if (view != null) {
                return new DuxPopoverPrompt(fragmentActivity, config, view, false, 0 == true ? 1 : 0, function0, 16);
            }
            return new DuxAlertDialogPrompt(fragmentActivity, config);
        }
        return new DuxActionSheetPrompt(fragmentActivity, config);
    }
}
