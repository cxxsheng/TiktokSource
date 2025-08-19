package X;

import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.model.ProductUpdateMessage;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.ECLiveCardPanelType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0OUP, reason: invalid class name */
/* loaded from: classes7.dex */
public interface C0OUP {
    public static final C0OTN LIZ = C0OTN.LIZ;

    void LIZ(C0OTI c0oti, boolean z, Function1<? super ECUIPromotion, Unit> function1);

    void LIZJ(ProductRefreshMessage productRefreshMessage, boolean z, boolean z2, Function2<? super ECUIPromotion, ? super Integer, Unit> function2);

    void LIZLLL(ECUIPromotion eCUIPromotion);

    void LJ(boolean z);

    void LJFF(ProductUpdateMessage productUpdateMessage, boolean z, boolean z2, Function1<? super ECUIPromotion, Unit> function1);

    void LJI();

    void LJII(ECHotAtmosphere eCHotAtmosphere, String str);

    void LJIIIZ(ECUIPromotion eCUIPromotion);

    void LJIIJ(ECLiveCardPanelType eCLiveCardPanelType);

    void LJIIJJI(boolean z);

    void LJIILIIL(boolean z);

    void LJIILJJIL();

    void LJIILL(C0OTI c0oti, boolean z);
}
