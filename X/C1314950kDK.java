package X;

import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.TeenageModeApi;
import com.ss.android.ugc.aweme.teen.host.service.net.TeenRetrofitFactoryServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kDK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314950kDK {
    public static final /* synthetic */ C1314950kDK LIZ = new C1314950kDK();

    public static TeenageModeApi LIZ() {
        Object objCreate = TeenRetrofitFactoryServiceImpl.LIZJ().LIZIZ().create(Api.LIZIZ).create(TeenageModeApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (TeenageModeApi) objCreate;
    }
}
