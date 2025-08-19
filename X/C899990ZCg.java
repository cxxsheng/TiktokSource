package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.absettings.SearchFilterUseViewModelAB;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.model.FilterSettingsModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.0ZCg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899990ZCg {
    public C782370Ufo LIZ;
    public Boolean LIZIZ;
    public FragmentActivity LIZJ;
    public TabFeedModel LIZLLL;

    public final void LIZ(Long l, List list) {
        long jLongValue;
        String tabType;
        if (list == null) {
            return;
        }
        if (!ComplianceServiceProvider.businessService().isGuestMode()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((PoiClassFilterOptionStruct) it.next()).filterStyle == 1) {
                    if (SearchFilterUseViewModelAB.LIZ()) {
                        C782370Ufo c782370Ufo = this.LIZ;
                        if (c782370Ufo != null) {
                            C1175930gb6.LIZJ(1, c782370Ufo);
                        }
                    } else {
                        C1175930gb6.LIZIZ(1);
                    }
                }
            }
        } else if (C1175930gb6.LIZ()) {
            if (SearchFilterUseViewModelAB.LIZ()) {
                C782370Ufo c782370Ufo2 = this.LIZ;
                if (c782370Ufo2 != null) {
                    C1175930gb6.LIZJ(0, c782370Ufo2);
                }
            } else {
                C1175930gb6.LIZIZ(0);
            }
        }
        long j = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        FragmentActivity fragmentActivity = this.LIZJ;
        TabFeedModel tabFeedModel = this.LIZLLL;
        if (tabFeedModel == null || (tabType = tabFeedModel.getTabType()) == null) {
            tabType = "";
        }
        int iLIZ = C900010ZCi.LIZ(fragmentActivity, tabType);
        if (iLIZ >= 0) {
            Lazy lazy = FilterSettingsModel.LIZ;
            Boolean bool = this.LIZIZ;
            if (bool != null && bool.booleanValue()) {
                j = jLongValue;
            }
            FilterSettingsModel.LJ(iLIZ, j, list);
        }
    }
}
