package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.api.SummonFriendApi;
import com.ss.android.ugc.aweme.friends.model.RecentFriendModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jIU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1279710jIU implements InterfaceC758920Tj5 {
    public final RecentFriendModel LIZIZ() {
        final C1279660jIP c1279660jIP = new C1279660jIP();
        try {
            RecentFriendModel recentFriendModelLIZ = c1279660jIP.LIZ.LIZ();
            if (recentFriendModelLIZ != null) {
                Observable<RecentFriendModel> observableQueryRecommendSearchFriends = SummonFriendApi.LIZ.queryRecommendSearchFriends(0L, 100L, false, 1, "");
                Intrinsics.checkNotNullExpressionValue(observableQueryRecommendSearchFriends, "queryRecommendFriends4At(...)");
                observableQueryRecommendSearchFriends.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<RecentFriendModel>() { // from class: X.0jIQ
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        CrashlyticsWrapper.log(p0.getMessage());
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(RecentFriendModel recentFriendModel) {
                        RecentFriendModel recentFriendModel2 = recentFriendModel;
                        Intrinsics.checkNotNullParameter(recentFriendModel2, "recentFriendModel");
                        c1279660jIP.LIZ.LIZIZ(recentFriendModel2);
                    }
                });
                return recentFriendModelLIZ;
            }
            RecentFriendModel recentFriendModelLIZIZ = SummonFriendApi.LIZIZ(1, 0L, 100L, false);
            if (recentFriendModelLIZIZ != null) {
                c1279660jIP.LIZ.LIZIZ(recentFriendModelLIZIZ);
                return recentFriendModelLIZIZ;
            }
            return recentFriendModelLIZIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.sum.mo.sum4", "fetsum1fri1d", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(e.getMessage());
            return null;
        }
    }

    public static List LIZ(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(IMUser.toUser((IMUser) it.next()));
            }
        }
        return arrayList;
    }
}
