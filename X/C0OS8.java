package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.AddCartListener;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECAddCartParams;
import com.bytedance.android.ec.model.response.ECPromotionCheckResponse;
import com.bytedance.android.ec.model.response.UltimateBuy;
import com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OS8, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OS8 implements Function2<ECAddCartParams, ECPromotionCheckResponse, Unit> {
    public final /* synthetic */ PromotionJumpDispatcher a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ PromotionParams d;
    public final /* synthetic */ BtmModel e;
    public final /* synthetic */ View f;
    public final /* synthetic */ Pair<Integer, Integer> g;
    public final /* synthetic */ ECUIPromotion h;
    public final /* synthetic */ AddCartListener i;

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Unit invoke(ECAddCartParams eCAddCartParams, ECPromotionCheckResponse eCPromotionCheckResponse) {
        LIZ(eCAddCartParams, eCPromotionCheckResponse);
        return Unit.INSTANCE;
    }

    public final void LIZ(ECAddCartParams eCAddCartParams, ECPromotionCheckResponse eCPromotionCheckResponse) {
        int i;
        String singleSkuId;
        UltimateBuy ultimateBuy;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (PromotionJumpDispatcher.LJIIZILJ(this.a, this.b, string, this.c, 3, this.d, eCPromotionCheckResponse, this.e, this.f, this.g, null, null, 1536)) {
            return;
        }
        UltimateBuy ultimateBuy2 = null;
        String trackExtra = null;
        if (eCPromotionCheckResponse != null && eCPromotionCheckResponse.getDiffAction() != null) {
            i = 2;
        } else {
            i = 0;
        }
        if (eCPromotionCheckResponse != null && (ultimateBuy = eCPromotionCheckResponse.getUltimateBuy()) != null) {
            ultimateBuy.getSkuParams();
        }
        if (this.h.getSingleSku()) {
            PromotionJumpDispatcher promotionJumpDispatcher = this.a;
            Context context = this.b;
            PromotionParams promotionParams = this.d;
            AddCartListener addCartListener = this.i;
            BtmModel btmModel = this.e;
            if (eCAddCartParams != null) {
                singleSkuId = eCAddCartParams.getSingleSkuId();
                trackExtra = eCAddCartParams.getTrackExtra();
            } else {
                singleSkuId = null;
            }
            promotionJumpDispatcher.getClass();
            PromotionJumpDispatcher.LJIIIIZZ(context, promotionParams, addCartListener, btmModel, null, singleSkuId, trackExtra);
            return;
        }
        PromotionJumpDispatcher promotionJumpDispatcher2 = this.a;
        Context context2 = this.b;
        PromotionParams promotionParams2 = this.d;
        BtmModel btmModel2 = this.e;
        if (eCPromotionCheckResponse != null) {
            ultimateBuy2 = eCPromotionCheckResponse.getUltimateBuy();
        }
        promotionJumpDispatcher2.LJIJI(context2, string, i, 1, promotionParams2, btmModel2, ultimateBuy2, this.f, this.g, null, null);
    }

    public C0OS8(PromotionJumpDispatcher promotionJumpDispatcher, Context context, String str, PromotionParams promotionParams, BtmModel btmModel, View view, Pair<Integer, Integer> pair, ECUIPromotion eCUIPromotion, AddCartListener addCartListener) {
        this.a = promotionJumpDispatcher;
        this.b = context;
        this.c = str;
        this.d = promotionParams;
        this.e = btmModel;
        this.f = view;
        this.g = pair;
        this.h = eCUIPromotion;
        this.i = addCartListener;
    }
}
