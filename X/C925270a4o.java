package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.widget.backCard.api.LiveRoomBackPreviewCardApi;
import com.ss.android.ugc.aweme.live.Live;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925270a4o {
    public static final /* synthetic */ C925270a4o LIZ = new C925270a4o();

    public static LiveRoomBackPreviewCardApi LIZ() {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(Live.getLiveDomain());
        Object objCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).addConverterFactory(new C1290240jZT(C1119570f8C.LIZ)).build().create(LiveRoomBackPreviewCardApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (LiveRoomBackPreviewCardApi) objCreate;
    }
}
