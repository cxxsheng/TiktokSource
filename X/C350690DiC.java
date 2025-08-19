package X;

import com.bytedance.jedi.model.cache.AbstractCache;
import com.bytedance.jedi.model.cache.AbstractListCache;
import com.bytedance.jedi.model.cache.ICache;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.fetcher.IFetcher;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DiC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350690DiC {
    public static final <K, V> InterfaceC351220Dj3<K, V> LIZ(ICache<K, V> iCache) {
        Intrinsics.checkNotNullParameter(iCache, "<this>");
        return ((AbstractCache) iCache).getDataSource$model_release();
    }

    public static final <K, V> InterfaceC351220Dj3<K, List<V>> LIZIZ(InterfaceC350960Did<K, V> interfaceC350960Did) {
        Intrinsics.checkNotNullParameter(interfaceC350960Did, "<this>");
        return (InterfaceC351220Dj3) ((AbstractListCache) interfaceC350960Did).LIZ.getValue();
    }

    public static final <K, V, REQ, RESP> InterfaceC351220Dj3<K, V> LIZJ(IFetcher<K, V, REQ, RESP> iFetcher) {
        Intrinsics.checkNotNullParameter(iFetcher, "<this>");
        return ((AbstractFetcher) iFetcher).getDataSource$model_release();
    }
}
