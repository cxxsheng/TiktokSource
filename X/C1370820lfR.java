package X;

import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle.NewRecCoverTitleApi;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.sticker.mob.PublishTextCoverMobHelper;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lfR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1370820lfR {
    public static void LIZ(String creationId, String zipUri, String selectCoverUri, String str, final Function1 successAction, final Function0 errorAction) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(zipUri, "zipUri");
        Intrinsics.checkNotNullParameter(selectCoverUri, "selectCoverUri");
        Intrinsics.checkNotNullParameter(successAction, "successAction");
        Intrinsics.checkNotNullParameter(errorAction, "errorAction");
        ((NewRecCoverTitleApi) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), NewRecCoverTitleApi.class, 1113, null)).getRecommendTitle(creationId, 0, zipUri, selectCoverUri, str, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C1358700lLt>() { // from class: X.0lLq
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                errorAction.invoke();
                PublishTextCoverMobHelper.LIZ(false, true);
            }

            @Override // io.reactivex.Observer
            public final void onNext(C1358700lLt c1358700lLt) {
                C1358700lLt response = c1358700lLt;
                Intrinsics.checkNotNullParameter(response, "response");
                Function1<List<RecCoverTitleBean>, Unit> function1 = successAction;
                List<RecCoverTitleBean> listLIZ = response.LIZ();
                if (listLIZ != null) {
                    Iterator<T> it = listLIZ.iterator();
                    while (it.hasNext()) {
                        ((RecCoverTitleBean) it.next()).setId(UUID.randomUUID().hashCode());
                    }
                } else {
                    listLIZ = CollectionsKt__CollectionsKt.emptyList();
                }
                function1.invoke(listLIZ);
                PublishTextCoverMobHelper.LIZ(true, true);
            }
        });
    }
}
