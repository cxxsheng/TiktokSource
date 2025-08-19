package X;

import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.experiment.ProfileSplitFullScreenExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dfp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2265941Dfp {
    public static volatile String LIZ = "other_type";

    public static boolean LIZIZ() {
        if (!Intrinsics.areEqual(LIZ, "click_sidebar") && !Intrinsics.areEqual(LIZ, "click_other_tab") && !Intrinsics.areEqual(LIZ, "small_window") && !Intrinsics.areEqual(LIZ, "swipe_right")) {
            if (Intrinsics.areEqual(LIZ, "click_full_screen") && ((Boolean) ProfileSplitFullScreenExperiment.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static String LIZ(boolean z) {
        String str = LIZ;
        if (z) {
            LIZ = "";
        }
        return str;
    }

    public static void LIZJ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!Intrinsics.areEqual(type, "slide_right") || (!Intrinsics.areEqual(LIZ, "click_top_window") && !Intrinsics.areEqual(LIZ, "click_sidebar") && !Intrinsics.areEqual(LIZ, "slide_video") && !Intrinsics.areEqual(LIZ, "click_other_tab"))) {
            LIZ = type;
        }
    }
}
