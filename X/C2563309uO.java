package X;

import com.bytedance.android.livesdk.gift.model.AudienceReceiverListResponse;
import com.bytedance.android.livesdk.gift.model.GiftAudienceReceiverItem;
import com.bytedance.android.livesdk.gift.model.GiftExtraWrapper;
import com.bytedance.android.livesdk.gift.model.GiftUGCChangeResponse;
import com.bytedance.android.livesdk.gift.model.GiftUGCPoolResponse;
import com.bytedance.android.livesdk.gift.model.GiftsDetailResponse;
import com.bytedance.android.livesdk.gift.model.IGiftExtraWrapper;
import com.bytedance.android.livesdk.gift.model.IPageExtraWrapper;
import com.bytedance.android.livesdk.gift.model.PageExtraWapper;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09uO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2563309uO extends AbstractC21246917ya {
    public static final C2417209Sl LJ;
    public static final C2563309uO LJFF = new C2563309uO();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{AudienceReceiverListResponse.class, C2498909k0.class, C2480609h3.class, GiftAudienceReceiverItem.class, GiftUGCChangeResponse.class, GiftUGCPoolResponse.class, GiftsDetailResponse.class, C2499109k2.class, C2563109uM.class, C2459209db.class, IGiftExtraWrapper.class, GiftExtraWrapper.class, IPageExtraWrapper.class, PageExtraWapper.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.gift.AudienceReceiverListResponse.Data", "webcast.ugm.api.webcast_profit_freecell.GetEffectGameConfigResponse.ResponseData", "webcast.ugm.api.webcast_profit_freecell.RareGiftEffectSettingQueryResponse.ResponseData", "webcast.data.GiftAudienceReceiverItem", "webcast.api.gift.GiftUGCChangeResponse.Data", "webcast.api.gift.GiftUGCPoolResponse.Data", "webcast.api.gift.GiftsDetailResponse.Data", "webcast.ugm.api.webcast_profit_freecell.UpdateEffectGameConfigResponse.ResponseData", "webcast.ugm.api.webcast_profit_freecell.RareGiftEffectSettingResponse.ResponseData", "webcast.api.gift.ShowGuestResponse.Data", "webcast.data.GiftExtra", "webcast.data.PageExtra"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09Sl] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09Sl
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C2563309uO.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        GiftExtraWrapper.Companion.getClass();
        InterfaceC21248117ym<GiftExtraWrapper> interfaceC21248117ym = GiftExtraWrapper.META;
        PageExtraWapper.Companion.getClass();
        InterfaceC21248117ym<PageExtraWapper> interfaceC21248117ym2 = PageExtraWapper.META;
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(AudienceReceiverListResponse.class, AudienceReceiverListResponse.c), TuplesKt.to(C2498909k0.class, C2498909k0.c), TuplesKt.to(C2480609h3.class, C2480609h3.c), TuplesKt.to(GiftAudienceReceiverItem.class, GiftAudienceReceiverItem.e), TuplesKt.to(GiftUGCChangeResponse.class, GiftUGCChangeResponse.e), TuplesKt.to(GiftUGCPoolResponse.class, GiftUGCPoolResponse.f), TuplesKt.to(GiftsDetailResponse.class, GiftsDetailResponse.c), TuplesKt.to(C2499109k2.class, C2499109k2.c), TuplesKt.to(C2563109uM.class, C2563109uM.b), TuplesKt.to(C2459209db.class, C2459209db.d), TuplesKt.to(IGiftExtraWrapper.class, interfaceC21248117ym), TuplesKt.to(GiftExtraWrapper.class, interfaceC21248117ym), TuplesKt.to(IPageExtraWrapper.class, interfaceC21248117ym2), TuplesKt.to(PageExtraWapper.class, interfaceC21248117ym2));
    }
}
