package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G06, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G06 {
    public static final /* synthetic */ C0G06 LIZ = new C0G06();

    public static SkylightUnreadApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(SkylightUnreadApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (SkylightUnreadApi) objCreate;
    }
}
