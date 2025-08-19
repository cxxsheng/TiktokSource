package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03vG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1039903vG {
    public static final IRetrofitFactory LIZ;
    public static final String LIZIZ;

    static {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        Intrinsics.checkNotNullExpressionValue(iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin, "getService(...)");
        LIZ = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZIZ = StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final <T> T LIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) LIZ.createBuilder(LIZIZ).build().create(clazz);
    }
}
