package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.xtab.newtab.api.LiveTabFeedChannelApi;
import com.ss.android.ugc.aweme.xtab.newtab.api.LiveTabFeedChannelHeaderInterceptor;
import com.ss.android.ugc.aweme.xtab.newtab.api.LiveTabFeedChannelResponseInterceptor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aAW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928810aAW {
    public static final /* synthetic */ C928810aAW LIZ = new C928810aAW();
    public static final LiveTabFeedChannelApi LIZIZ;

    static {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(Live.getLiveDomain());
        Object objCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).addConverterFactory(new C1290240jZT(C1119570f8C.LIZ)).addInterceptor(new LiveTabFeedChannelHeaderInterceptor()).addInterceptor(new LiveTabFeedChannelResponseInterceptor()).build().create(LiveTabFeedChannelApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (LiveTabFeedChannelApi) objCreate;
    }
}
