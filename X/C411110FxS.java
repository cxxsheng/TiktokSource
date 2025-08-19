package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.presenter.poi.FeedPoiApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FxS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411110FxS {
    public static final /* synthetic */ C411110FxS LIZ = new C411110FxS();

    public static FeedPoiApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(FeedPoiApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FeedPoiApi) objCreate;
    }
}
