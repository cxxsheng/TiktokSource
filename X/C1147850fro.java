package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.closefriends.moment.api.IMomentFeedApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147850fro {
    public static final /* synthetic */ C1147850fro LIZ = new C1147850fro();
    public static final IMomentFeedApi LIZIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(IMomentFeedApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (IMomentFeedApi) objCreate;
    }
}
