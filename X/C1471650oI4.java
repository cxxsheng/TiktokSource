package X;

import Y.AComparatorS78S0000000_25;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.viewmodel.BaseAnchorShelfDisplayViewModel;
import com.bytedance.android.livesdk.message.model.ShelfTradeData;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oI4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471650oI4 extends BaseAnchorShelfDisplayViewModel {
    public boolean h;

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.viewmodel.CommonShelfDisplayViewModel
    public final List Zk1(InterfaceC1471580oHx interfaceC1471580oHx) {
        String str;
        C1471720oIB source = (C1471720oIB) interfaceC1471580oHx;
        Intrinsics.checkNotNullParameter(source, "source");
        List<Object> listZk1 = super.Zk1(source);
        if (LivePluginProperties.LIVE_OPEN_PLATFORM_ANCHOR_COEXIST_GUIDE_SHOW.LIZ().booleanValue()) {
            ((ArrayList) listZk1).add(new Object() { // from class: X.0oIJ
            });
            if (!this.h) {
                this.h = true;
                OpenPlatformContext openPlatformContextLIZ = hl1().LIZ();
                if (openPlatformContextLIZ != null) {
                    AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                    ShelfMicroAppInfo value = this.b.getValue();
                    if (value == null || (str = value.a) == null) {
                        str = "";
                    }
                    anchorMiniAppAppLogContextService.reportCoexistShelfDisplayDialogBannerShow(str);
                }
            }
        }
        List<ShelfCardInfo> list = source.LIZ;
        ShelfTradeData shelfTradeData = source.LIZIZ;
        C470430IQc c470430IQcDl1 = dl1(list, shelfTradeData);
        if (c470430IQcDl1 != null) {
            ((ArrayList) listZk1).add(c470430IQcDl1);
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS78S0000000_25(9));
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a681);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        ArrayList arrayList = (ArrayList) listZk1;
        arrayList.add(new C775690UOe(strLJJIII, 0));
        arrayList.add(gl1((ShelfCardInfo) listSortedWith.get(0), shelfTradeData));
        if (listSortedWith.size() > 1) {
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a682);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            arrayList.add(new C775690UOe(strLJJIII2, UtilityKotlinExtentionsKt.LJIIJ(8)));
            List listMinus = CollectionsKt___CollectionsKt.minus(listSortedWith, listSortedWith.get(0));
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listMinus, 10));
            Iterator it = listMinus.iterator();
            while (it.hasNext()) {
                arrayList2.add(gl1((ShelfCardInfo) it.next(), shelfTradeData));
            }
            arrayList.addAll(arrayList2);
        }
        return listZk1;
    }
}
