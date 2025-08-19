package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.follower.IBasicUserFetchApi;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.115L, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C115L {
    public static Observable LIZ(int i, long j, long j2, long j3, SceneType sceneType, String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        IBasicUserFetchApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(IBasicUserFetchApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return ((IBasicUserFetchApi) objCreate).fetchBasicUserResponse(secUid, sceneType.getValue(), i, j, j2, j3);
    }
}
