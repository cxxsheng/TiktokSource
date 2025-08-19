package X;

import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.follow.api.FollowFeedApiV2;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13xa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20221513xa {
    public static final C20221613xb LIZ = new C20221613xb();
    public static final IRetrofitService LIZIZ;
    public static final List<Interceptor> LIZJ;
    public static final FollowFeedApiV2 LIZLLL;

    static {
        IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
        Intrinsics.checkNotNullExpressionValue(iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin, "getService(...)");
        LIZIZ = iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin;
        ArrayList arrayList = new ArrayList();
        LIZJ = arrayList;
        Object objCreate = iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit(CommonConstants.LIZIZ, arrayList).create(FollowFeedApiV2.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZLLL = (FollowFeedApiV2) objCreate;
    }
}
