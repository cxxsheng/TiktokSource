package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.playlet.api.PlayletTabSkyWindowApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FzI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412250FzI {
    public static final /* synthetic */ C412250FzI LIZ = new C412250FzI();

    public static PlayletTabSkyWindowApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(PlayletTabSkyWindowApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (PlayletTabSkyWindowApi) objCreate;
    }
}
