package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.feed.recommend.api.RecommendToFriendsApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fxw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411410Fxw {
    public static final /* synthetic */ C411410Fxw LIZ = new C411410Fxw();

    public static RecommendToFriendsApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://aweme.snssdk.com").build().create(RecommendToFriendsApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (RecommendToFriendsApi) objCreate;
    }
}
