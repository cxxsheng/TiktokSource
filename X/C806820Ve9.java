package X;

import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.api.MallBackViewSchemaApi;

/* renamed from: X.0Ve9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C806820Ve9 {
    public static final /* synthetic */ C806820Ve9 LIZ = new C806820Ve9();
    public static final MallBackViewSchemaApi LIZIZ;

    static {
        MallBackViewSchemaApi mallBackViewSchemaApi;
        IBuilder iBuilderCreateBuilder;
        IRetrofit iRetrofitBuild;
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        if (iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin != null && (iBuilderCreateBuilder = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder("https://ecom.snssdk.com")) != null && (iRetrofitBuild = iBuilderCreateBuilder.build()) != null) {
            mallBackViewSchemaApi = (MallBackViewSchemaApi) iRetrofitBuild.create(MallBackViewSchemaApi.class);
        } else {
            mallBackViewSchemaApi = null;
        }
        LIZIZ = mallBackViewSchemaApi;
    }
}
