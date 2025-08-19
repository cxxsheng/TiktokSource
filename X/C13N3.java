package X;

import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.playkit.common.ServiceManager;
import com.ss.android.ugc.aweme.simkit.api.IDimensionBitrateFilterConfig;
import com.ss.android.ugc.aweme.simkit.impl.bitrateselector.Filter;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.session.SessionManager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.13N3, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13N3 {
    public final C13N4 LIZ;

    public C13N3() {
        C01VX.LIZ().getConfig().getDimensionPickConfig().getVersion();
        this.LIZ = ((InterfaceC773270UEw) ServiceManager.getCompatService("com.ss.android.ugc.aweme.playerkit.configpickerimpl.ConfigPickerService")).LIZ();
    }

    public final <T extends C13NO> List<T> LIZ(List<T> list, String str) {
        System.currentTimeMillis();
        if (list != null && list.size() != 0) {
            IDimensionBitrateFilterConfig dimensionBitrateFilterConfig = C01VX.LIZ().getConfig().getDimensionBitrateFilterConfig();
            if (dimensionBitrateFilterConfig != null && dimensionBitrateFilterConfig.enable()) {
                C20046313Ow c20046313OwConfig = dimensionBitrateFilterConfig.config();
                c20046313OwConfig.LJI = str;
                SessionManager.LJJIIZ.LJIIJJI(str);
                List<Filter> listLIZ = this.LIZ.LIZ(c20046313OwConfig, new TypeToken<Filter>() { // from class: X.13N5
                }.getType());
                if (list.size() == 0) {
                    list = new ArrayList<>();
                } else if (listLIZ != null && listLIZ.size() != 0) {
                    List<T> arrayList = new ArrayList<>(list);
                    for (Filter filter : listLIZ) {
                        if (filter != null || !PlayerSettingCenter.isFixSomeCrash().booleanValue()) {
                            List<T> listFilter = filter.filter(arrayList);
                            if (!listFilter.isEmpty() && arrayList.size() != listFilter.size()) {
                                SessionManager.LJJIIZ.LJIL(str, filter.getFilterName(), arrayList, listFilter);
                                arrayList = listFilter;
                            }
                        }
                    }
                    list = arrayList;
                }
            } else {
                SessionManager.LJJIIZ.LJIL(str, "disable", list, list);
            }
        } else {
            SessionManager.LJJIIZ.LJIL(str, "unknown", list, list);
        }
        System.currentTimeMillis();
        return list;
    }
}
