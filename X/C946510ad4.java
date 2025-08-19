package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.sticker.api.LiveNotice;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ad4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946510ad4 {
    public static final /* synthetic */ C946510ad4 LIZ = new C946510ad4();

    public static LiveNotice LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(LiveNotice.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (LiveNotice) objCreate;
    }

    public static LiveNotice LIZIZ() {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(LiveOuterService.LLLLLLIL().getLiveDomain());
        Object objCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).build().create(LiveNotice.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (LiveNotice) objCreate;
    }
}
