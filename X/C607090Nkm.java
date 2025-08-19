package X;

import Y.AConsumerS101S0100000_14;
import Y.AOSubscribeS765S0100000_14;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECListItemConfigDTO;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.home.tab.WindowHybridTabViewModel;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.repository.ShopRepository;
import com.bytedance.android.window.shop.repository.api.ECWindowApi;
import com.bytedance.android.window.shop.repository.dto.WindowHybridTabDataListResponseDTO;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Nkm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607090Nkm {
    public final Function1<WindowHybridTabDataListResponseDTO, Unit> LIZ;
    public final List<C0NWN> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C607090Nkm(Function1<? super WindowHybridTabDataListResponseDTO, Unit> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.LIZ = consumer;
        this.LIZIZ = new ArrayList();
    }

    public final boolean LIZ(WindowV2ProductItemVO itemVO, String categoryId) {
        C0NPE c0npeLIZ;
        Set excludedList;
        Observable<WindowHybridTabDataListResponseDTO> observableError;
        ECHybridListDTO feed;
        Map<String, ECListItemConfigDTO> itemConfigs;
        List list;
        int iIndexOf;
        Intrinsics.checkNotNullParameter(itemVO, "itemVO");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            C0NWN c0nwn = (C0NWN) it.next();
            if (c0nwn.LIZJ(itemVO, categoryId) && (c0npeLIZ = C0NWN.LIZ(itemVO)) != null) {
                C607150Nks c607150Nks = new C607150Nks(c0nwn.LIZIZ, c0nwn.LIZJ, c0npeLIZ);
                C606080Nj9 c606080Nj9 = c0npeLIZ.g;
                C605410Ni4<Map<String, String>> c605410Ni4 = C597380NOj.LIZ;
                Map map = (Map) c606080Nj9.LIZ(c605410Ni4);
                if (map != null) {
                    Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
                    mutableMap.put("card_type", c0nwn.LIZIZ().getVaneType());
                    c0npeLIZ.g.LIZLLL(c605410Ni4, mutableMap);
                }
                String currentProductId = itemVO.a;
                Intrinsics.checkNotNullParameter(currentProductId, "currentProductId");
                C0NPE c0npe = c607150Nks.LIZJ;
                Intrinsics.checkNotNullParameter(c0npe, "<this>");
                Map<String, String> map2 = (Map) c0npe.g.LIZJ(c605410Ni4);
                if (map2 != null) {
                    c0npe.g.LIZLLL(C597380NOj.LIZIZ, map2);
                    WindowHybridTabViewModel windowHybridTabViewModel = c607150Nks.LIZIZ;
                    String secAuthorId = c607150Nks.LIZ.i.getSecAuthorId();
                    WindowHybridTabViewModel windowHybridTabViewModel2 = c607150Nks.LIZIZ;
                    windowHybridTabViewModel2.getClass();
                    Set set = (Set) windowHybridTabViewModel2.b.LIZ(C608240Nmd.LJI);
                    if (set == null || (list = CollectionsKt___CollectionsKt.toList(set)) == null || (iIndexOf = list.indexOf(currentProductId)) < 0) {
                        excludedList = SetsKt__SetsKt.emptySet();
                    } else {
                        excludedList = CollectionsKt___CollectionsKt.toSet(list.subList(RangesKt___RangesKt.coerceAtLeast(iIndexOf - 10, 0), RangesKt___RangesKt.coerceAtMost(iIndexOf + 10, list.size())));
                    }
                    ECWindowViewModel eCWindowViewModel = c607150Nks.LIZ;
                    String strLIZ = C606130NjE.LIZ(eCWindowViewModel.i, StringExtensionsKt.toJSONObjectOrNull(eCWindowViewModel.K));
                    String str = (String) c607150Nks.LIZ.i.getPassThroughParam("pass_through_api");
                    windowHybridTabViewModel.getClass();
                    Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
                    Intrinsics.checkNotNullParameter(excludedList, "excludedList");
                    ShopRepository shopRepository = ShopRepository.LIZ;
                    String category = windowHybridTabViewModel.f;
                    shopRepository.getClass();
                    Intrinsics.checkNotNullParameter(category, "category");
                    ECWindowApi.LIZ.getClass();
                    ECWindowApi eCWindowApi = C607140Nkr.LIZJ;
                    if (eCWindowApi == null || (observableError = eCWindowApi.getShopTabInsertDataBff(secAuthorId, category, CollectionsKt___CollectionsKt.joinToString$default(excludedList, null, null, null, 0, null, null, 63, null), str, strLIZ, map2)) == null) {
                        observableError = Observable.error(new Throwable("ECNetworkService not init"));
                        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
                    }
                    WindowHybridTabDataListResponseDTO windowHybridTabDataListResponseDTOBlockingFirst = observableError.blockingFirst();
                    Intrinsics.checkNotNullExpressionValue(windowHybridTabDataListResponseDTOBlockingFirst, "blockingFirst(...)");
                    WindowHybridTabDataListResponseDTO windowHybridTabDataListResponseDTO = windowHybridTabDataListResponseDTOBlockingFirst;
                    if (windowHybridTabDataListResponseDTO != null && (feed = windowHybridTabDataListResponseDTO.getFeed()) != null && (itemConfigs = feed.getItemConfigs()) != null && (!itemConfigs.isEmpty()) && windowHybridTabDataListResponseDTO != null) {
                        Observable.create(new AOSubscribeS765S0100000_14(windowHybridTabDataListResponseDTO, 2)).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 498), 104), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(238), 104));
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }
}
