package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.closefriends.moment.api.CfFeedSettingsApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fx2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410850Fx2 {
    public static final /* synthetic */ C410850Fx2 LIZ = new C410850Fx2();
    public static final CfFeedSettingsApi LIZIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(CfFeedSettingsApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (CfFeedSettingsApi) objCreate;
    }
}
