package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.playlet.profiletab.api.PlayletTabApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FzM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412290FzM {
    public static final /* synthetic */ C412290FzM LIZ = new C412290FzM();

    public static PlayletTabApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(PlayletTabApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (PlayletTabApi) objCreate;
    }
}
