package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.playlet.center.api.PlayletCenterApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411190Fxa {
    public static final /* synthetic */ C411190Fxa LIZ = new C411190Fxa();

    public static PlayletCenterApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(PlayletCenterApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (PlayletCenterApi) objCreate;
    }
}
