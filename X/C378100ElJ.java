package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.socialnotice.api.IAwemeDetailApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ElJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378100ElJ {
    public static final /* synthetic */ C378100ElJ LIZ = new C378100ElJ();
    public static final IAwemeDetailApi LIZIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(IAwemeDetailApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (IAwemeDetailApi) objCreate;
    }
}
