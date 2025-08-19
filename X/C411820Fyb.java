package X;

import com.bytedance.ies.ugc.aweme.interest.api.InterestAlbumApi;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fyb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411820Fyb {
    public static final /* synthetic */ C411820Fyb LIZ = new C411820Fyb();

    @JvmStatic
    public static InterestAlbumApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(InterestAlbumApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (InterestAlbumApi) objCreate;
    }
}
