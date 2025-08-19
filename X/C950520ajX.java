package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.soloktv.api.SoloKtvApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ajX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950520ajX {
    public static final /* synthetic */ C950520ajX LIZ = new C950520ajX();

    public static SoloKtvApi LIZ() {
        IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(Live.getLiveDomain());
        Object objCreate = iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit(StringBuilderCache.release(sb)).create(SoloKtvApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (SoloKtvApi) objCreate;
    }
}
