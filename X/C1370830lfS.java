package X;

import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.shortvideo.edit.cover.RecCoverTitleApi;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.sticker.mob.PublishTextCoverMobHelper;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lfS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1370830lfS {
    public static void LIZ(String creationId, String zipUri, final Function1 successAction, final Function0 errorAction, final boolean z) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(zipUri, "zipUri");
        Intrinsics.checkNotNullParameter(successAction, "successAction");
        Intrinsics.checkNotNullParameter(errorAction, "errorAction");
        RecCoverTitleApi recCoverTitleApi = (RecCoverTitleApi) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), RecCoverTitleApi.class, 1113, null);
        if (!C2268221DjV.LIZ().LJIJJLI().getEnablePreUploadByUser(true) || !CreativeLoginDSLKt.LJFF()) {
            zipUri = "";
        }
        recCoverTitleApi.getRecommendTitle(creationId, 0, zipUri, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C1358690lLs>() { // from class: X.0lLr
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
                PublishTextCoverMobHelper.LIZ(false, z);
            }

            @Override // io.reactivex.Observer
            public final void onNext(C1358690lLs c1358690lLs) {
                C1358690lLs response = c1358690lLs;
                Intrinsics.checkNotNullParameter(response, "response");
                Function1<List<RecCoverTitleBean>, Unit> function1 = successAction;
                List<RecCoverTitleBean> listLIZ = response.LIZ();
                if (listLIZ == null) {
                    listLIZ = CollectionsKt__CollectionsKt.emptyList();
                }
                function1.invoke(listLIZ);
                PublishTextCoverMobHelper.LIZ(true, z);
            }
        });
    }
}
