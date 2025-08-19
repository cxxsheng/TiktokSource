package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.share_fission.request_api.share_done_api.ShareFissionFeedShareDoneApi;

/* renamed from: X.03vI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1040103vI {
    public static final /* synthetic */ C1040103vI LIZ = new C1040103vI();
    public static final ShareFissionFeedShareDoneApi LIZIZ;

    static {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        String str = C992103nY.LIZ;
        LIZIZ = (ShareFissionFeedShareDoneApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(C992103nY.LIZ).build().create(ShareFissionFeedShareDoneApi.class);
    }
}
