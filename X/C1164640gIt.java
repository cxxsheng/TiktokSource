package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;

/* renamed from: X.0gIt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164640gIt {
    public static String LIZIZ(ISearchBusinessModel iSearchBusinessModel) {
        LogPbBean logPb;
        if (iSearchBusinessModel != null && (logPb = iSearchBusinessModel.getLogPb()) != null) {
            return logPb.getImprId();
        }
        return null;
    }

    public static String LIZ(FragmentActivity fragmentActivity) {
        C1164630gIs c1164630gIsLJJJJZI;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && (c1164630gIsLJJJJZI = iSearchBusinessServiceLIZIZ.LJJJJZI(fragmentActivity)) != null) {
            if (c1164630gIsLJJJJZI.Yk1()) {
                return "l_page";
            }
            if (c1164630gIsLJJJJZI.Zk1()) {
                return "general_page";
            }
            return null;
        }
        return null;
    }
}
