package X;

import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsFeatureExperiment;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsSettings;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;

/* renamed from: X.0f8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1119940f8n {
    public static final int LIZ = CloseFriendsSettings.LIZ().getWidgetCreateGuideDayInterval();
    public static final long LIZIZ = 1800000;
    public static final boolean LIZJ = CloseFriendsSettings.LIZ().getNotSupportRequestPinModel();
    public static final boolean LIZLLL = CloseFriendsSettings.LIZ().getNotSupportSystemWidget();

    public static boolean LIZ() {
        if (CloseFriendsFeatureExperiment.LIZ() && !MomentService.INSTANCE.LJIIIIZZ()) {
            return true;
        }
        return false;
    }
}
