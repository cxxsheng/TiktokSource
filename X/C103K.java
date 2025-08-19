package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.update.UpdateCheckApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.103K, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C103K {
    public static final /* synthetic */ C103K LIZ = new C103K();

    public static UpdateCheckApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(Api.LIZIZ).create(UpdateCheckApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (UpdateCheckApi) objCreate;
    }
}
