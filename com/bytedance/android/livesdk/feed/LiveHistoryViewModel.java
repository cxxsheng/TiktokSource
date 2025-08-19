package com.bytedance.android.livesdk.feed;

import X.C0BIY;
import X.C0BIZ;
import X.InterfaceC1485280oe3;
import Y.AFunctionS440S0100000_6;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import io.reactivex.Observable;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveHistoryViewModel {
    public static Observable LIZ() {
        boolean zIsLogin;
        long jLIZIZ;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            zIsLogin = interfaceC1485280oe3User.isLogin();
        } else {
            zIsLogin = false;
        }
        if (!zIsLogin) {
            FeedItem feedItem = new FeedItem();
            feedItem.type = 10000001;
            feedItem.historyStatus = FeedItem.HistoryStatus.NO_LOGIN;
            Observable observableJust = Observable.just(feedItem);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && iHostBusiness.hasLiveHistoryPermission()) {
            FeedApi feedApi = (FeedApi) LiveClient.get().getService(FeedApi.class);
            C0BIZ value = C0BIY.LIZ.getValue();
            if (value != null) {
                jLIZIZ = value.LIZIZ();
            } else {
                jLIZIZ = 50;
            }
            Observable<R> map = feedApi.feed(jLIZIZ, 0L, 1L, "drawer_hot_live_history", "drawer_hot-live_history").map(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(207), 32));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            return map;
        }
        FeedItem feedItem2 = new FeedItem();
        feedItem2.type = 10000001;
        feedItem2.historyStatus = FeedItem.HistoryStatus.NO_PERiMISSION;
        Observable observableJust2 = Observable.just(feedItem2);
        Intrinsics.checkNotNullExpressionValue(observableJust2, "just(...)");
        return observableJust2;
    }
}
