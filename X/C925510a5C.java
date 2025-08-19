package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.share.LiveShareTicketApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a5C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925510a5C {
    public static final /* synthetic */ C925510a5C LIZ = new C925510a5C();

    public static LiveShareTicketApi LIZ() {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(Live.getLiveDomain());
        Object objCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).addConverterFactory(new C1290240jZT(C1119570f8C.LIZ)).build().create(LiveShareTicketApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (LiveShareTicketApi) objCreate;
    }
}
