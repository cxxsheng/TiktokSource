package com.bytedance.android.livesdk.feed.tab.repository;

import X.C2284211EMe;
import X.C2284801EOl;
import X.C288390BBy;
import X.InterfaceC786400UmJ;
import com.bytedance.android.livesdk.feed.tab.api.FeedTabApi;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;

/* loaded from: classes13.dex */
public final class RemoteFeedTabDataSource implements InterfaceC786400UmJ {
    public final FeedTabApi LIZ;

    @Override // X.InterfaceC786400UmJ
    public final Observable<C288390BBy<C2284211EMe, C2284801EOl>> LIZ() {
        return this.LIZ.queryTab(0, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.livesdk.feed.tab.repository.RemoteFeedTabDataSource.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second).subscribeOn(Schedulers.io());
    }

    public RemoteFeedTabDataSource(FeedTabApi feedTabApi) {
        this.LIZ = feedTabApi;
    }
}
