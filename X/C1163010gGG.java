package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBarAiConfig;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;

/* renamed from: X.0gGG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163010gGG {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(FragmentActivity fragmentActivity) {
        if (!C1167710gNq.LIZJ(fragmentActivity) && !LIZ(fragmentActivity)) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(Context context) {
        if (SearchInputBarAiConfig.LIZ().getEnable() && !ComplianceBusinessServiceImpl.LIZ().isGuestMode() && C1168140gOX.LJIIJ(context)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(SearchEnterParam searchEnterParam) {
        if (SearchInputBarAiConfig.LIZ().getEnable() && !ComplianceBusinessServiceImpl.LIZ().isGuestMode() && C1168140gOX.LJIIJJI(searchEnterParam)) {
            return true;
        }
        return false;
    }
}
