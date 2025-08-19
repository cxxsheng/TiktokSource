package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.playlet.cinema.api.PlayletCinemaApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05lN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1488205lN {
    public static final /* synthetic */ C1488205lN LIZ = new C1488205lN();

    public static PlayletCinemaApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(PlayletCinemaApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (PlayletCinemaApi) objCreate;
    }
}
