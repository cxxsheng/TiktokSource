package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.feed.cache.xiaoyi.follow.DonationDataApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12qX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19923012qX {
    public static final /* synthetic */ C19923012qX LIZ = new C19923012qX();
    public static final IRetrofitFactory LIZIZ;
    public static final DonationDataApi LIZJ;

    static {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        Intrinsics.checkNotNullExpressionValue(iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin, "getService(...)");
        LIZIZ = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin;
        LIZJ = (DonationDataApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.create(Api.LIZIZ).create(DonationDataApi.class);
    }
}
