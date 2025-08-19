package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.share_fission.request_api.pendant_api.ShareFissionFeedPendantApi;

/* renamed from: X.03vH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1040003vH {
    public static final /* synthetic */ C1040003vH LIZ = new C1040003vH();
    public static final ShareFissionFeedPendantApi LIZIZ;

    static {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        String str = C992103nY.LIZ;
        LIZIZ = (ShareFissionFeedPendantApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(C992103nY.LIZ).build().create(ShareFissionFeedPendantApi.class);
    }
}
