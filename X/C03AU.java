package X;

import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.search.experiment.SearchLongBarEntranceNewExperiment;
import kotlin.jvm.JvmStatic;

/* renamed from: X.03AU, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03AU {
    @JvmStatic
    public static final boolean LIZ() {
        if (!((Boolean) SearchLongBarEntranceNewExperiment.LIZ.getValue()).booleanValue() || C03O0.LIZIZ == 0) {
            return false;
        }
        boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
        boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
        if (zIsTeenModeON || zIsGuestMode) {
            return false;
        }
        return true;
    }
}
