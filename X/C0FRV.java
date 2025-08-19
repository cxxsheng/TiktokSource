package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.search.privacy.IPrivacySettingApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FRV, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FRV {
    public static final /* synthetic */ C0FRV LIZ = new C0FRV();
    public static final IPrivacySettingApi LIZIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(IPrivacySettingApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (IPrivacySettingApi) objCreate;
    }
}
