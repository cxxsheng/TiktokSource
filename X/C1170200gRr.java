package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.0gRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170200gRr extends AbstractC1170380gS9 {
    public static boolean LIZIZ;
    public static boolean LIZJ;

    public C1170200gRr() {
        super("ecommerce");
    }

    @Override // X.AbstractC1170380gS9
    public final List<TabFeedModel> LIZIZ() {
        return LIZ();
    }

    @Override // X.AbstractC1170380gS9
    public final List<TabFeedModel> LIZJ() {
        C1170340gS5.LIZ.getClass();
        return C1170340gS5.LIZJ;
    }

    @Override // X.AbstractC1170380gS9
    public final List<TabFeedModel> LIZ() {
        List<TabFeedModel> list;
        ArrayList arrayList = new ArrayList();
        List<TabFeedModel> list2 = C1170230gRu.LIZ;
        Object[] objArr = (Object[]) SettingsManager.getInstance().getValueSafely("search_commodity_tab_config", TabFeedModel[].class, null);
        if (objArr == null || (list = ArraysKt___ArraysKt.toList(objArr)) == null) {
            list = C1170230gRu.LIZ;
        }
        arrayList.addAll(list);
        if (LIZIZ) {
            arrayList.add(new TabFeedModel("ecom_content", "种草", 21));
        }
        if (LIZJ) {
            arrayList.add(new TabFeedModel("ecom_instant", "小时达", 23));
        }
        return arrayList;
    }
}
