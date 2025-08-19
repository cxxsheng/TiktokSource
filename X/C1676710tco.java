package X;

import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tco, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676710tco {
    public static final /* synthetic */ C1676710tco LIZ = new C1676710tco();

    public static AlienCardApi LIZ() {
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        Object objCreate = RetrofitFactoryExtKt.createRetrofit(API_URL_PREFIX_SI).create(AlienCardApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (AlienCardApi) objCreate;
    }
}
