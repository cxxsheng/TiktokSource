package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.closefriends.CloseFriendSettingApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FzB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412180FzB {
    public static final /* synthetic */ C412180FzB LIZ = new C412180FzB();

    public static CloseFriendSettingApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(CloseFriendSettingApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (CloseFriendSettingApi) objCreate;
    }
}
