package X;

import android.app.Application;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.util.DataFunctionsKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0R7X, reason: invalid class name */
/* loaded from: classes9.dex */
public class C0R7X implements C0R7Y {
    public int LJ() {
        return C2268221DjV.LIZ().LJIJJLI().getBackCameraFilter(-1);
    }

    public void LJI(int i) {
        C2268221DjV.LIZ().LJIJJLI().setBackCameraFilter(i);
    }

    @Override // X.C0R7Y
    public final int LIZLLL(int i) {
        int frontCameraFilter;
        if (i == 0) {
            frontCameraFilter = LJ();
        } else {
            frontCameraFilter = C2268221DjV.LIZ().LJIJJLI().getFrontCameraFilter(-1);
        }
        InterfaceC1368210lbE interfaceC1368210lbELJI = C2268221DjV.LIZ().LJJZZI().LJI();
        if (frontCameraFilter != -1) {
            List list = (List) interfaceC1368210lbELJI.LJIIL().LIZLLL().getValue();
            if (C410370FwG.LIZ(list)) {
                return frontCameraFilter;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((FilterBean) it.next()).getId() == frontCameraFilter) {
                    return frontCameraFilter;
                }
            }
        }
        return LJFF(i, interfaceC1368210lbELJI);
    }

    @Override // X.C0R7Y
    public final void setDefaultFilterForCamera(int i, int i2) {
        if (i == 0) {
            LJI(i2);
        } else {
            C2268221DjV.LIZ().LJIJJLI().setFrontCameraFilter(i2);
        }
    }

    public int LJFF(int i, InterfaceC1368210lbE interfaceC1368210lbE) {
        C0R7Z c0r7zLJIIL;
        Application application = C2317371Fga.LIZ;
        synchronized (C2317371Fga.class) {
            c0r7zLJIIL = C2268221DjV.LIZ().LJJZZI().LJI().LJIIL();
        }
        Map mapLIZ = DataFunctionsKt.LIZ((List) c0r7zLJIIL.LIZIZ().getValue());
        FilterBean filterBean = null;
        if (mapLIZ != null) {
            int i2 = 0;
            FilterBean filterBean2 = null;
            for (Map.Entry entry : mapLIZ.entrySet()) {
                if (i2 == 0) {
                    if (entry != null && entry.getValue() != null && !((List) entry.getValue()).isEmpty()) {
                        filterBean = (FilterBean) ((List) entry.getValue()).get(0);
                    }
                } else {
                    if (i2 != 1) {
                        break;
                    }
                    if (entry != null && entry.getValue() != null && !((List) entry.getValue()).isEmpty()) {
                        filterBean2 = (FilterBean) ((List) entry.getValue()).get(0);
                    }
                }
                i2++;
            }
            if (filterBean2 != null && i == 0 && C0SYF.LIZJ(interfaceC1368210lbE.LJIIL(), filterBean2.getId()) != null) {
                return filterBean2.getId();
            }
            if (filterBean != null && i == 1 && C0SYF.LIZJ(interfaceC1368210lbE.LJIIL(), filterBean.getId()) != null) {
                return filterBean.getId();
            }
        }
        return C0SYF.LIZLLL(interfaceC1368210lbE.LJIIL(), 0).getId();
    }
}
