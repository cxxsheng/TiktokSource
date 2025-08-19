package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.dialog.search.GiftSearchService")
/* renamed from: X.17Ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21062517Ns extends AioContainerService {
    @BindsRpc(rpcName = "Back")
    void back();

    @BindsRpc(rpcName = "DoSearch")
    void doSearch(@RpcParam(paramName = "search_keyword") String str);

    @BindsRpc(rpcName = "ObserveSearchResult")
    Observable<C21062617Nt> observeSearchResult();
}
