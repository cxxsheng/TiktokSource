package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.0gRw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170250gRw extends AbstractC1170260gRx {
    public static boolean LIZ;
    public static boolean LIZIZ;

    @Override // X.AbstractC1170260gRx
    public final List<TabFeedModel> LIZIZ() {
        return LIZ();
    }

    @Override // X.AbstractC1170260gRx
    public final List<TabFeedModel> LIZ() {
        List<TabFeedModel> list;
        ArrayList arrayList = new ArrayList();
        List<TabFeedModel> list2 = C1170230gRu.LIZ;
        Object[] objArr = (Object[]) SettingsManager.getInstance().getValueSafely("search_commodity_tab_config", TabFeedModel[].class, null);
        if (objArr == null || (list = ArraysKt___ArraysKt.toList(objArr)) == null) {
            list = C1170230gRu.LIZ;
        }
        arrayList.addAll(list);
        if (LIZ) {
            arrayList.add(new TabFeedModel("ecom_content", "种草", 21));
        }
        if (LIZIZ) {
            arrayList.add(new TabFeedModel("ecom_instant", "小时达", 23));
        }
        return arrayList;
    }
}
