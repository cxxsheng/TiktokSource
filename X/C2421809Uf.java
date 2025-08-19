package X;

import com.bytedance.android.ec.core.message.model.AnchorV3AuctionSuccessMessage;
import com.bytedance.android.ec.core.message.model.Promotion;
import com.bytedance.android.ec.core.message.model.ShopPopData;
import com.bytedance.android.ec.core.message.model.TakeoutLivecardMessage;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09Uf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2421809Uf extends AbstractC21246917ya {
    public static final C09UF LJ = new AbstractC21247017yb(0) { // from class: X.09UF
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C2421809Uf.LJFF;
        }
    };
    public static final C2421809Uf LJFF = new C2421809Uf();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{AnchorV3AuctionSuccessMessage.class, TakeoutLivecardMessage.class, C09V9.class, ShopPopData.class, Promotion.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"good_pop.Auction_Success", "shop_pop.ShopPopMessage", "shop_pop.ShopPopControl", "shop_pop.ShopPopData", "shop_pop.Promotion"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(AnchorV3AuctionSuccessMessage.class, AnchorV3AuctionSuccessMessage.o), TuplesKt.to(TakeoutLivecardMessage.class, TakeoutLivecardMessage.e), TuplesKt.to(C09V9.class, C09V9.d), TuplesKt.to(ShopPopData.class, ShopPopData.b), TuplesKt.to(Promotion.class, Promotion.b));
    }
}
