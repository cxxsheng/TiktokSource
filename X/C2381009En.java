package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.longervideo.landscape.api.LandscapeFeedApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09En, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2381009En {
    public static final /* synthetic */ C2381009En LIZ = new C2381009En();

    public static LandscapeFeedApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(LandscapeFeedApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (LandscapeFeedApi) objCreate;
    }
}
