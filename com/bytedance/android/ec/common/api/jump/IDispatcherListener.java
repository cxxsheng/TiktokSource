package com.bytedance.android.ec.common.api.jump;

import X.C0OP6;
import android.content.Context;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public interface IDispatcherListener {
    void LIZ(PromotionParams promotionParams, String str);

    void LIZIZ(PromotionParams promotionParams, String str);

    void LIZJ(Context context, BtmModel btmModel);

    void LIZLLL();

    boolean LJ(String str);

    void LJFF();

    void LJI(String str, C0OP6 c0op6, BtmItemBuilder btmItemBuilder);

    boolean LJII(Context context, BtmModel btmModel, boolean z);

    void LJIIIIZZ(Context context, BtmModel btmModel);

    boolean LJIIIZ(String str, BtmModel btmModel);

    void LJIIJ();

    void afterOpenPromotionDetail();

    Map<String, String> appendClickProductEventParams(String str, Map<String, String> map);

    void beforeOpenLandscapeLotteryPanel();

    void checkSkuError(ECUIPromotion eCUIPromotion);

    public static final class DefaultImpls {
        public static void LIZ(String clickArea, PromotionParams promotionParams) {
            Intrinsics.checkNotNullParameter(clickArea, "clickArea");
            Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        }

        public static void afterOpenPromotionDetail(IDispatcherListener iDispatcherListener) {
        }

        public static void beforeOpenLandscapeLotteryPanel(IDispatcherListener iDispatcherListener) {
        }

        public static void checkSkuError(IDispatcherListener iDispatcherListener, ECUIPromotion promotion) {
            Intrinsics.checkNotNullParameter(promotion, "promotion");
        }

        public static Map<String, String> appendClickProductEventParams(IDispatcherListener iDispatcherListener, String eventName, Map<String, String> eventParams) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(eventParams, "eventParams");
            return MapsKt__MapsKt.emptyMap();
        }
    }
}
