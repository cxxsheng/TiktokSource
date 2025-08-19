package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.ugc.android.cachalot.api.IContainerGetter;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.ItemEffectiveExposureListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YcH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882100YcH implements C0YR8 {
    public final /* synthetic */ CachalotFeedViewModule LIZ;

    @Override // X.C0YR8
    public final List<Object> LIZIZ() {
        List<CachalotCard<?>> listLLZZZZ;
        Object container;
        ArrayList arrayList = new ArrayList();
        C0Z65 c0z65 = this.LIZ.f;
        if (c0z65 != null && (listLLZZZZ = c0z65.LLZZZZ()) != null) {
            for (ItemEffectiveExposureListener itemEffectiveExposureListener : listLLZZZZ) {
                if ((itemEffectiveExposureListener instanceof IContainerGetter) && (container = ((IContainerGetter) itemEffectiveExposureListener).getContainer()) != null) {
                    arrayList.add(container);
                }
            }
        }
        return arrayList;
    }

    public C882100YcH(CachalotFeedViewModule cachalotFeedViewModule) {
        this.LIZ = cachalotFeedViewModule;
    }

    @Override // X.C0YR8
    public final Integer LIZ(Aweme aweme) {
        C874120YAt c874120YAt;
        Object next;
        List<CachalotCard<?>> listLLZZZZ;
        BusinessDataItem businessDataItem;
        Object data;
        Aweme awemeLLLZLZ;
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C0ZHL c0zhlB0 = this.LIZ.B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC891850Ys0)) {
                next = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
            if (interfaceC891850Ys0 != null && (listLLZZZZ = interfaceC891850Ys0.LLZZZZ()) != null) {
                Iterator<T> it2 = listLLZZZZ.iterator();
                while (it2.hasNext()) {
                    CachalotCard cachalotCard = (CachalotCard) it2.next();
                    FeedStructModel model = cachalotCard.getModel();
                    if (model != null && (businessDataItem = model.getBusinessDataItem()) != null && (data = businessDataItem.getData()) != null) {
                        ISearchService.LIZ.getClass();
                        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
                        if (iSearchServiceLIZIZ != null && (awemeLLLZLZ = iSearchServiceLIZIZ.LLLZLZ(data)) != null && (aid = awemeLLLZLZ.getAid()) != null && Intrinsics.areEqual(aweme.getAid(), aid)) {
                            return Integer.valueOf(cachalotCard.getBindPosition());
                        }
                    }
                }
            }
        }
        return null;
    }
}
