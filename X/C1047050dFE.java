package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.commerce.sdk.promotion.api.PromotionApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dFE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047050dFE {
    public static final PromotionApi LIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://aweme.snssdk.com/").create(PromotionApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (PromotionApi) objCreate;
    }
}
