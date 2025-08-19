package X;

import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.requestcombine.api.SettingCombineApi;
import com.ss.android.ugc.aweme.requestcombine.partner.CampaignSyncTimeHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jd7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292500jd7 {
    public static final /* synthetic */ C1292500jd7 LIZ = new C1292500jd7();

    public static SettingCombineApi LIZ() {
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://aweme.snssdk.com");
        iBuilderCreateBuilder.getPartnerGroup().LIZ(CampaignSyncTimeHandler.LIZ);
        Interceptor interceptorCreateUGLibraQueryNetworkPartner = DeepLinkServiceImpl.LIZ().createUGLibraQueryNetworkPartner();
        if (interceptorCreateUGLibraQueryNetworkPartner != null) {
            iBuilderCreateBuilder.addInterceptor(interceptorCreateUGLibraQueryNetworkPartner);
        }
        C1221690hmu.LIZ.getClass();
        Object objCreate = iBuilderCreateBuilder.build().create(SettingCombineApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (SettingCombineApi) objCreate;
    }
}
