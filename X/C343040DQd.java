package X;

import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.promo.data.api.PromoFeedActivityConfApi;
import com.bytedance.android.shopping.inflow.promo.data.repo.PromoFeedActivityRepository;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DQd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C343040DQd {
    public static final HashMap<String, PromoFeedActivityRepository> LIZ = new HashMap<>();

    public static void LIZ(InFeedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        PromoFeedActivityRepository promoFeedActivityRepositoryRemove = LIZ.remove(String.valueOf(params.getUid()));
        if (promoFeedActivityRepositoryRemove != null) {
            promoFeedActivityRepositoryRemove.release();
            promoFeedActivityRepositoryRemove.a.LIZ();
        }
    }

    public static PromoFeedActivityRepository LIZIZ(InFeedParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        String strValueOf = String.valueOf(param.getUid());
        HashMap<String, PromoFeedActivityRepository> map = LIZ;
        PromoFeedActivityRepository promoFeedActivityRepository = map.get(strValueOf);
        if (promoFeedActivityRepository == null) {
            PromoFeedActivityConfApi.LIZ.getClass();
            PromoFeedActivityRepository promoFeedActivityRepository2 = new PromoFeedActivityRepository(param, (PromoFeedActivityConfApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", PromoFeedActivityConfApi.class));
            map.put(strValueOf, promoFeedActivityRepository2);
            return promoFeedActivityRepository2;
        }
        return promoFeedActivityRepository;
    }
}
