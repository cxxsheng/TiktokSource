package X;

import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.experiment.LandscapeHomepageCoverExperiment;

/* renamed from: X.18Nl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21316618Nl {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(int i, Aweme aweme, boolean z) {
        Integer num;
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() || z || !LandscapeHomepageCoverExperiment.LIZJ() || aweme == null || (num = aweme.horizontalType) == null || num.intValue() != 1 || i != 0) {
            return false;
        }
        return true;
    }
}
