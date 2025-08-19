package X;

import Y.AConsumerS101S0100000_14;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.shopping.store.aggregate.ShopAggregateParam;
import com.bytedance.android.shopping.store.home.api.ECStoreApi;
import com.bytedance.android.shopping.store.repository.dto.StoreModuleDetailDTO;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.Observable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NVD, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NVD extends BaseViewModel {
    public ShopAggregateParam a;
    public final QLiveData<C0NVB> b;

    public final ShopAggregateParam Yk1() {
        ShopAggregateParam shopAggregateParam = this.a;
        if (shopAggregateParam != null) {
            return shopAggregateParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("storeParam");
        return null;
    }

    public C0NVD() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        new QLiveData();
        this.b = new QLiveData<>();
        new QLiveData();
        new QLiveData();
    }

    public static void Zk1(C0NVD c0nvd, ShopAggregateParam storeParam, String str) {
        String string;
        String str2;
        Observable<StoreModuleDetailDTO> storeModuleDetail;
        Observable observableIo2main;
        c0nvd.getClass();
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        c0nvd.a = storeParam;
        if (storeParam.getShowAddCart()) {
            C0NVJ.LIZ("/aweme/v1/store/module/detail/", c0nvd.Yk1().getSecShopId());
            ECStoreApi.LIZ.getClass();
            ECStoreApi eCStoreApi = C598430NSk.LIZIZ;
            if (eCStoreApi != null && (storeModuleDetail = eCStoreApi.getStoreModuleDetail(c0nvd.Yk1().getSecShopId(), (String) c0nvd.Yk1().getPassThroughParams().get("pass_through_api"))) != null && (observableIo2main = SchedulerUtilKt.io2main(storeModuleDetail)) != null) {
                observableIo2main.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(c0nvd, 272), 46), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(138), 46));
            }
        }
        Pair<String, String>[] pairArr = new Pair[15];
        pairArr[0] = TuplesKt.to("author_id", c0nvd.Yk1().getStoreAccountParam().getUserId());
        pairArr[1] = TuplesKt.to("enter_from", c0nvd.Yk1().getEnterFrom());
        pairArr[2] = TuplesKt.to("store_source_page", c0nvd.Yk1().getStoreSourcePage());
        pairArr[3] = TuplesKt.to("store_source_method", c0nvd.Yk1().getStoreSourceMethod());
        pairArr[4] = TuplesKt.to("store_group_type", c0nvd.Yk1().getStoreGroupType());
        pairArr[5] = TuplesKt.to("entrance_location", c0nvd.Yk1().getEntranceLocation());
        pairArr[6] = TuplesKt.to("page_name", c0nvd.Yk1().getPageName());
        pairArr[7] = TuplesKt.to("source_page", c0nvd.Yk1().getPageName());
        Integer followStatus = c0nvd.Yk1().getFollowStatus();
        if (followStatus != null) {
            string = followStatus.toString();
        } else {
            string = null;
        }
        pairArr[8] = TuplesKt.to("follow_status", string);
        if (c0nvd.Yk1().isPreview()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[9] = TuplesKt.to("is_enter_preview", str2);
        pairArr[10] = TuplesKt.to("temp_id", c0nvd.Yk1().getTempId());
        pairArr[11] = TuplesKt.to("store_type", "shop");
        pairArr[12] = TuplesKt.to("entrance_info", str);
        pairArr[13] = TuplesKt.to("shop_id", c0nvd.Yk1().getShopId());
        pairArr[14] = TuplesKt.to("sec_shop_id", c0nvd.Yk1().getSecShopId());
        c0nvd.initEventContext(pairArr);
    }
}
