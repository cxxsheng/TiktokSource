package X;

import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.commerce.sdk.aiguide.api.IAIGuideAPI;

/* renamed from: X.12fM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19853712fM {
    public static final /* synthetic */ C19853712fM LIZ = new C19853712fM();
    public static IAIGuideAPI LIZIZ;

    static {
        IAIGuideAPI iAIGuideAPI;
        IBuilder iBuilderCreateBuilder;
        IRetrofit iRetrofitBuild;
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        if (iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin != null && (iBuilderCreateBuilder = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder("https://ecom.snssdk.com")) != null && (iRetrofitBuild = iBuilderCreateBuilder.build()) != null) {
            iAIGuideAPI = (IAIGuideAPI) iRetrofitBuild.create(IAIGuideAPI.class);
        } else {
            iAIGuideAPI = null;
        }
        LIZIZ = iAIGuideAPI;
    }
}
