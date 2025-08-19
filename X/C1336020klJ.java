package X;

import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.choosepopup.CapcutApi;

/* renamed from: X.0klJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336020klJ {
    public static final /* synthetic */ C1336020klJ LIZ = new C1336020klJ();
    public static final CapcutApi LIZIZ;

    static {
        CapcutApi capcutApi;
        IBuilder iBuilderCreateBuilder;
        IRetrofit iRetrofitBuild;
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        if (iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin != null && (iBuilderCreateBuilder = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder("https://aweme.snssdk.com")) != null && (iRetrofitBuild = iBuilderCreateBuilder.build()) != null) {
            capcutApi = (CapcutApi) iRetrofitBuild.create(CapcutApi.class);
        } else {
            capcutApi = null;
        }
        LIZIZ = capcutApi;
    }
}
