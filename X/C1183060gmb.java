package X;

import com.ss.android.ugc.aweme.helper.SearchRequestMonitorHelper;
import com.ss.android.ugc.aweme.partshow.SearchPartShowService;

/* renamed from: X.0gmb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183060gmb {
    public static SearchRequestMonitorHelper LIZ() {
        SearchPartShowService searchPartShowServiceD = C1IUN.LIZJ.D();
        if (searchPartShowServiceD != null && searchPartShowServiceD.isPartShowExperimentEnable()) {
            return SearchRequestMonitorHelper.LIZIZ.getValue();
        }
        return null;
    }
}
