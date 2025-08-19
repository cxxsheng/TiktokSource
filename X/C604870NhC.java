package X;

import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.store.product.presenter.baseinf.EventTags;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopProductCardGroupPresenter;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NhC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604870NhC implements InterfaceC605270Nhq {
    public final Set<EventTags> LIZ;
    public final Set<EventTags> LIZIZ;
    public final /* synthetic */ ECShopProductCardGroupPresenter LIZJ;

    @Override // X.InterfaceC605270Nhq
    public final Set<EventTags> LIZ() {
        return this.LIZIZ;
    }

    public C604870NhC(ECShopProductCardGroupPresenter eCShopProductCardGroupPresenter) {
        this.LIZJ = eCShopProductCardGroupPresenter;
        Set<EventTags> setMutableSetOf = SetsKt__SetsKt.mutableSetOf(EventTags.SECKILL_INFO, EventTags.RECOMMEND_INFO);
        this.LIZ = setMutableSetOf;
        this.LIZIZ = setMutableSetOf;
    }

    @Override // X.InterfaceC605270Nhq
    public final void LIZIZ(StoreV2ProductItemVO item, List<ECRitTag> ritTagList, Map<String, ? extends Object> eventParams) {
        Map<String, ? extends Object> mapPlus;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(ritTagList, "ritTagList");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        if (this.LIZJ.LLLFFI().f.isPreview() || this.LIZJ.LLLFFI().l.contains(item.a)) {
            return;
        }
        ECShopProductCardGroupPresenter eCShopProductCardGroupPresenter = this.LIZJ;
        eCShopProductCardGroupPresenter.getClass();
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(eCShopProductCardGroupPresenter.LLLFFI().f.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            C0NY9 c0ny9 = new C0NY9();
            c0ny9.LIZ = item.o;
            c0ny9.LIZIZ = item.w;
            c599500NWnLIZ.LJIL(c0ny9);
        }
        Map<String, String> mapLLJZIJLIL = this.LIZJ.LLJZIJLIL("show_product", item);
        if (mapLLJZIJLIL == null || (mapPlus = MapsKt__MapsKt.plus(mapLLJZIJLIL, eventParams)) == null) {
            mapPlus = eventParams;
        }
        this.LIZJ.f7262m.putAll(eventParams);
        C604700Ngv.LIZLLL(this.LIZJ.getView(), this.LIZJ.LLJZ(item), item, mapPlus, this.LIZJ.LLLFFI());
        this.LIZJ.LLLFFI().l.add(item.a);
    }
}
