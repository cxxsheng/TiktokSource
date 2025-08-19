package X;

import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.extend.IFetchRoomApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aQu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C938970aQu {
    public static final /* synthetic */ C938970aQu LIZ = new C938970aQu();

    public static IFetchRoomApi LIZ() {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(LiveOuterService.LLLLLLIL().getLiveDomain());
        IBuilder iBuilderCreateBuilder = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb));
        LiveOuterService.LLLLLLIL().LLL().getClass();
        Object objCreate = iBuilderCreateBuilder.addConverterFactory(new C1290240jZT(C1119570f8C.LIZ)).build().create(IFetchRoomApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (IFetchRoomApi) objCreate;
    }
}
