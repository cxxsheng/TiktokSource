package X;

import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.viewmodel.BaseAnchorShelfDisplayViewModel;
import com.bytedance.android.livesdk.message.model.ShelfTradeData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oI9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471700oI9 extends BaseAnchorShelfDisplayViewModel {
    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.viewmodel.CommonShelfDisplayViewModel
    public final List Zk1(InterfaceC1471580oHx interfaceC1471580oHx) {
        C1471720oIB source = (C1471720oIB) interfaceC1471580oHx;
        Intrinsics.checkNotNullParameter(source, "source");
        List<Object> listZk1 = super.Zk1(source);
        List<ShelfCardInfo> list = source.LIZ;
        ShelfTradeData shelfTradeData = source.LIZIZ;
        C470430IQc c470430IQcDl1 = dl1(list, shelfTradeData);
        if (c470430IQcDl1 != null) {
            ((ArrayList) listZk1).add(c470430IQcDl1);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(gl1((ShelfCardInfo) it.next(), shelfTradeData));
        }
        ((ArrayList) listZk1).addAll(arrayList);
        return listZk1;
    }
}
