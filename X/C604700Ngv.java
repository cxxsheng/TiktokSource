package X;

import android.view.View;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.ec.core.event.IEventAction;
import com.bytedance.android.ec.store.repository.vo.ShopSlcProductItemV2;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ngv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604700Ngv {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Nhz] */
    public static C605360Nhz LIZ(final Map eventParams, final IEventAction reporter) {
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return new AbstractC552301yo(eventParams) { // from class: X.0Nhz
            @Override // X.AbstractC552301yo
            public final void LIZ(String eventName, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                reporter.doAnyEventAction("click_product", params, new Pair[0]);
            }
        };
    }

    public static void LIZIZ(View view, String btm, ShopSlcProductItemV2 item, Map params, ECShopHybridProductViewModel reporter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        C605360Nhz reporter2 = LIZ(params, reporter);
        Intrinsics.checkNotNullParameter(reporter2, "reporter");
        BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
        bstItemBuilder.setBtm(btm);
        bstItemBuilder.setEvent("click_product");
        bstItemBuilder.setRuleKey("shopping");
        String str = item.j;
        if (str == null) {
            str = item.i;
        }
        bstItemBuilder.setUniqueKey(str);
        bstItemBuilder.setReporter(reporter2);
        BstSDK.INSTANCE.clickTrack(bstItemBuilder.build());
    }

    public static void LIZJ(View view, String btm, StoreV2ProductItemVO item, Map params, IEventAction reporter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        C605360Nhz reporter2 = LIZ(params, reporter);
        Intrinsics.checkNotNullParameter(reporter2, "reporter");
        BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
        bstItemBuilder.setBtm(btm);
        bstItemBuilder.setEvent("click_product");
        bstItemBuilder.setRuleKey("shopping");
        String str = item.b;
        if (str == null) {
            str = item.a;
        }
        bstItemBuilder.setUniqueKey(str);
        bstItemBuilder.setReporter(reporter2);
        BstSDK.INSTANCE.clickTrack(bstItemBuilder.build());
    }

    public static void LIZLLL(View view, String btm, StoreV2ProductItemVO item, Map params, IEventAction reporter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        C605370Ni0 c605370Ni0 = new C605370Ni0(params, reporter);
        BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
        bstItemBuilder.setBtm(btm);
        bstItemBuilder.setEvent("show_product");
        bstItemBuilder.setRuleKey("shopping");
        String str = item.b;
        if (str == null) {
            str = item.a;
        }
        bstItemBuilder.setUniqueKey(str);
        bstItemBuilder.setReporter(c605370Ni0);
        BstSDK.INSTANCE.autoShowTrack(bstItemBuilder.build());
    }
}
