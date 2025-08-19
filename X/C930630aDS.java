package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.legoImp.task.ILiveCrashApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aDS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930630aDS {
    public static final /* synthetic */ C930630aDS LIZ = new C930630aDS();

    public static ILiveCrashApi LIZ() {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("webcast.amemv.com");
        Object objCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).build().create(ILiveCrashApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (ILiveCrashApi) objCreate;
    }
}
