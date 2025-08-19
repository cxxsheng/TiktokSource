package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.area.api.PreviewRoomApi;
import com.ss.android.ugc.aweme.live.Live;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925280a4p {
    public static final /* synthetic */ C925280a4p LIZ = new C925280a4p();

    public static PreviewRoomApi LIZ() {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(Live.getLiveDomain());
        Object objCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).addConverterFactory(new C1290240jZT(C1119570f8C.LIZ)).build().create(PreviewRoomApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (PreviewRoomApi) objCreate;
    }
}
