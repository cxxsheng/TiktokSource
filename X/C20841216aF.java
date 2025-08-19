package X;

import com.ss.android.ugc.aweme.mix.experiment.MixOneKeyAddOnPanelExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16aF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20841216aF {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        if (MixOneKeyAddOnPanelExperiment.LIZ()) {
            if (Intrinsics.areEqual("long_press_panel", str) || Intrinsics.areEqual("drawer_panel", str)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
