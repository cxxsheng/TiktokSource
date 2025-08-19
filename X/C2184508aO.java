package X;

import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoActionModel;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.pdp.groupondetail.vo.ActionTriggerType;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08aO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2184508aO {
    public boolean LIZ;

    public final <T extends C2184208aL> void LIZ(DitoViewModel ditoViewModel, BaseDitoModel<T> baseDitoModel) {
        T tLIZJ;
        Map<String, List<C2184708aQ>> mapLIZ;
        List<C2184708aQ> list;
        Map mutableMap;
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        if (!this.LIZ) {
            this.LIZ = true;
            if (baseDitoModel != null && (tLIZJ = baseDitoModel.LIZJ()) != null && (mapLIZ = tLIZJ.LIZ()) != null && (list = mapLIZ.get(ActionTriggerType.EXPOSE.getType())) != null) {
                for (C2184708aQ c2184708aQ : list) {
                    String strLIZIZ = c2184708aQ.LIZIZ();
                    Map<String, Object> mapLIZ2 = c2184708aQ.LIZ();
                    if (mapLIZ2 != null) {
                        mutableMap = MapsKt__MapsKt.toMutableMap(mapLIZ2);
                    } else {
                        mutableMap = null;
                    }
                    ditoViewModel.LJIJJLI(new C1911960zkF(new DitoActionModel(strLIZIZ, mutableMap, null), baseDitoModel.LIZIZ.LIZIZ, baseDitoModel, (Map) null, 24));
                }
            }
        }
    }
}
