package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dylite_assistant.ablity.XTTLogIdInterceptor;
import com.ss.android.ugc.campaign.coin.service.IDyAssistantApi;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0bPZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976580bPZ {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final IDyAssistantApi LIZIZ;

    public C976580bPZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        this.LIZIZ = (IDyAssistantApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(StringBuilderCache.release(sb)).addInterceptor(new XTTLogIdInterceptor()).build().create(IDyAssistantApi.class);
    }
}
