package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.feedpage.LiveRoomInfoApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a5A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925490a5A {
    public static final /* synthetic */ C925490a5A LIZ = new C925490a5A();

    public static LiveRoomInfoApi LIZ() {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(Live.getLiveDomain());
        Object objCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).addConverterFactory(new C1290240jZT(C1119570f8C.LIZ)).build().create(LiveRoomInfoApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (LiveRoomInfoApi) objCreate;
    }
}
