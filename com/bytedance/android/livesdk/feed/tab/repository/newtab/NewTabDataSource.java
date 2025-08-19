package com.bytedance.android.livesdk.feed.tab.repository.newtab;

import X.C2284211EMe;
import X.C2284801EOl;
import X.C288390BBy;
import X.InterfaceC786400UmJ;
import Y.AFunctionS480S0100000_49;
import com.bytedance.android.livesdk.feed.tab.api.FeedTabApi;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class NewTabDataSource implements InterfaceC786400UmJ {
    public static boolean LIZJ;
    public final FeedTabApi LIZ;
    public final String LIZIZ;

    @Override // X.InterfaceC786400UmJ
    public final Observable<C288390BBy<C2284211EMe, C2284801EOl>> LIZ() {
        Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.livesdk.feed.tab.repository.newtab.NewTabDataSource$loadFeedTabWithExtra$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        Observable<C288390BBy<C2284211EMe, C2284801EOl>> observableSubscribeOn = this.LIZ.queryNewTab((String) second).map(new AFunctionS480S0100000_49(new ALambdaS933S0100000_49(this, 115), 6)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public NewTabDataSource(FeedTabApi feedTabApi, String entrance) {
        Intrinsics.checkNotNullParameter(feedTabApi, "feedTabApi");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        this.LIZ = feedTabApi;
        this.LIZIZ = entrance;
    }
}
