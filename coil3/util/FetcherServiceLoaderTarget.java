package coil3.util;

import X.InterfaceC969350bDu;
import kotlin.reflect.KClass;

/* loaded from: classes17.dex */
public interface FetcherServiceLoaderTarget<T> {

    /* renamed from: coil3.util.FetcherServiceLoaderTarget$-CC, reason: invalid class name */
    public final /* synthetic */ class CC<T> {
        public static int $default$priority(FetcherServiceLoaderTarget fetcherServiceLoaderTarget) {
            return 0;
        }
    }

    InterfaceC969350bDu<T> factory();

    int priority();

    KClass<T> type();
}
