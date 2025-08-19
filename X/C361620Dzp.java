package X;

import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.shopping.orderlist.common.repo.OrderCommonRepository;
import com.bytedance.android.shopping.orderlist.common.repo.OrderCommonYataRequest;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultActivity;
import com.bytedance.android.shopping.orderlist.search.starter.OrderSearchResultParams;
import com.bytedance.android.shopping.orderlist.search.viewmodel.OrderSearchResultViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Dzp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361620Dzp {
    public final OrderSearchResultViewModel LIZ;

    public C361620Dzp(OrderSearchResultViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
    }

    public final void LIZ(OrderSearchResultActivity context, final boolean z, final boolean z2, Function1 function1, Function0 function0) {
        Map mapLIZ;
        OrderSearchResultActivity orderSearchResultActivity;
        YaTaInstance yaTaInstance;
        OrderSearchResultActivity orderSearchResultActivity2;
        boolean zIsHideGul;
        Map<String, String> mapEmptyMap;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultRequestUseCase", new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.search.viewmodel.OrderSearchResultRequestUseCase$doQuery$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doQuery start isNeedExParams:");
                sb.append(z);
                sb.append("  isNeedQueryParams:");
                sb.append(z2);
                return StringBuilderCache.release(sb);
            }
        });
        OrderSearchResultViewModel orderSearchResultViewModel = this.LIZ;
        C359640Dwd c359640Dwd = orderSearchResultViewModel.d;
        String strLJIILL = null;
        if (z) {
            Map<String, Object> mapLIZIZ = C361630Dzq.LIZIZ(orderSearchResultViewModel.b.LJ);
            BtmModel btmModel = new BtmModel();
            btmModel.setBtm("a1.b5418.c36711.d543737");
            if (context instanceof OrderSearchResultActivity) {
                orderSearchResultActivity2 = context;
            } else {
                orderSearchResultActivity2 = null;
            }
            PageFinder pageFinderVia = PageFinder.via(orderSearchResultActivity2);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            btmModel.setPageFinder(pageFinderVia);
            btmModel.setBcm(new BcmParams());
            OrderSearchResultParams orderSearchResultParams = this.LIZ.b.LJ;
            if (orderSearchResultParams != null) {
                zIsHideGul = orderSearchResultParams.isHideGul();
            } else {
                zIsHideGul = false;
            }
            JSONObject jSONObjectAppendEntranceInfoWhenCartAdd = EcomBcmTracker.appendEntranceInfoWhenCartAdd(btmModel, new JSONObject());
            String str = this.LIZ.b.LIZJ;
            String bcmChainWhenCartAdd = EcomBcmTracker.getBcmChainWhenCartAdd(btmModel);
            OrderSearchResultParams orderSearchResultParams2 = this.LIZ.b.LJ;
            if (orderSearchResultParams2 == null || (mapEmptyMap = orderSearchResultParams2.getSchemaParamsMap()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            mapLIZ = C361630Dzq.LIZ(mapLIZIZ, zIsHideGul, jSONObjectAppendEntranceInfoWhenCartAdd, str, bcmChainWhenCartAdd, mapEmptyMap);
        } else {
            mapLIZ = null;
        }
        if (z2) {
            C332270Cta.LIZ.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            if ((activityLIZ instanceof OrderSearchResultActivity) && (orderSearchResultActivity = (OrderSearchResultActivity) activityLIZ) != null && (yaTaInstance = orderSearchResultActivity.f) != null) {
                strLJIILL = yaTaInstance.LJIILL();
            }
        }
        OrderCommonRepository.LIZJ(OrderCommonRepository.LIZ(c359640Dwd, new OrderCommonYataRequest(mapLIZ, strLJIILL, "1.21.0")), this.LIZ.d, AFLambdaS303S0000000_7.get$arr$(638), AFLambdaS359S0000000_7.get$arr$(256)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS480S0200000_7(function1, (Function1<? super DownLinkDataResponse, Unit>) function0, (Function0<Unit>) 151), 89), new AConsumerS95S0100000_7((Function1) new ALambdaS886S0100000_2(function0, (Function0<Unit>) 156), 89));
    }
}
