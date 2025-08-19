package coil3.network.bytedance.internal;

import X.C969370bDw;
import X.InterfaceC969350bDu;
import coil3.network.bytedance.KtorNetworkFetcher;
import coil3.util.FetcherServiceLoaderTarget;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes17.dex */
public final class KmpNetworkFetcherServiceLoaderTarget implements FetcherServiceLoaderTarget<C969370bDw> {
    @Override // coil3.util.FetcherServiceLoaderTarget
    public final /* synthetic */ int priority() {
        return FetcherServiceLoaderTarget.CC.$default$priority(this);
    }

    @Override // coil3.util.FetcherServiceLoaderTarget
    public KClass<C969370bDw> type() {
        return Reflection.getOrCreateKotlinClass(C969370bDw.class);
    }

    @Override // coil3.util.FetcherServiceLoaderTarget
    public InterfaceC969350bDu<C969370bDw> factory() {
        return KtorNetworkFetcher.LIZ();
    }
}
