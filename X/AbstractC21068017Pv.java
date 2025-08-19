package X;

import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21068017Pv implements INetworkService {
    public final ConcurrentHashMap<INetworkService.Biz, List<AbstractC21067417Pp>> a = new ConcurrentHashMap<>();

    @Override // com.bytedance.android.live.revenue.platform.network.api.INetworkService
    public final void LJJJ(INetworkService.Biz biz, AbstractC21067417Pp middleware) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(middleware, "middleware");
        List<AbstractC21067417Pp> list = this.a.get(biz);
        if (list == null) {
            return;
        }
        this.a.put(biz, CollectionsKt___CollectionsKt.minus(list, middleware));
    }

    @Override // com.bytedance.android.live.revenue.platform.network.api.INetworkService
    public final void LJIJJ(INetworkService.Biz biz, AbstractC21067417Pp middleware) {
        List<AbstractC21067417Pp> listListOf;
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(middleware, "middleware");
        List<AbstractC21067417Pp> list = this.a.get(biz);
        ConcurrentHashMap<INetworkService.Biz, List<AbstractC21067417Pp>> concurrentHashMap = this.a;
        if (list != null) {
            listListOf = CollectionsKt___CollectionsKt.plus((Collection<? extends AbstractC21067417Pp>) list, middleware);
        } else {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(middleware);
        }
        concurrentHashMap.put(biz, listListOf);
    }
}
