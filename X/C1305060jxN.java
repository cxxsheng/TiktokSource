package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.profile.api.TeenProfileApi;
import com.ss.android.ugc.aweme.teen.profile.awemelist.favorite.TeenCollectListResponse;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305060jxN extends AbstractC1304410jwK {
    @Override // X.AbstractC1304410jwK
    public final void Zk1() {
        TeenProfileApi.LIZ.getClass();
        TeenProfileApi.Companion.LIZ().getCollectList(this.x, 10, "1,2").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<TeenCollectListResponse>() { // from class: X.0jxP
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
                this.a.e.setValue(-2);
            }

            @Override // io.reactivex.Observer
            public final void onNext(TeenCollectListResponse teenCollectListResponse) {
                TeenCollectListResponse t2 = teenCollectListResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (this.a.x != t2.getCursor()) {
                    boolean z = false;
                    List<Aweme> listLIZ = C01NW.LIZ(t2.getItems(), false);
                    boolean z2 = true;
                    if (listLIZ.isEmpty()) {
                        this.a.e.setValue(-1);
                        MutableLiveData<Boolean> mutableLiveData = this.a.h;
                        if (t2.getHasMore() == 1) {
                            z = true;
                        }
                        mutableLiveData.setValue(Boolean.valueOf(z));
                        return;
                    }
                    t2.setAwemeListRequestId();
                    C821360W3v.LIZ("profile_collect_list", listLIZ);
                    List<Aweme> value = this.a.a.getValue();
                    if (value != null) {
                        ModelExtKt.LJIIJ(value, listLIZ);
                    }
                    this.a.a.setValue(value);
                    List<Aweme> listYk1 = this.a.Yk1();
                    int size = listYk1.size();
                    int iLJIIJ = ModelExtKt.LJIIJ(listYk1, listLIZ);
                    this.a.bl1(new C1305130jxU<>(5, Integer.valueOf(size), Integer.valueOf(iLJIIJ), CollectionsKt___CollectionsKt.toMutableList((Collection) listYk1)));
                    MutableLiveData<Boolean> mutableLiveData2 = this.a.h;
                    if (t2.getHasMore() != 1) {
                        z2 = false;
                    }
                    mutableLiveData2.setValue(Boolean.valueOf(z2));
                    this.a.e.setValue(0);
                    this.a.x = t2.getCursor();
                }
            }
        });
    }

    @Override // X.AbstractC1304410jwK
    public final void al1() {
        this.x = 0L;
        this.s = true;
        TeenProfileApi.LIZ.getClass();
        TeenProfileApi.Companion.LIZ().getCollectList(this.x, 15, "1,2").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<TeenCollectListResponse>() { // from class: X.0jxQ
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
                this.a.d.setValue(-2);
            }

            @Override // io.reactivex.Observer
            public final void onNext(TeenCollectListResponse teenCollectListResponse) {
                TeenCollectListResponse response = teenCollectListResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                boolean z = false;
                List<Aweme> listLIZ = C01NW.LIZ(response.getItems(), false);
                if (listLIZ.isEmpty()) {
                    this.a.d.setValue(-1);
                    this.a.x = response.getCursor();
                    this.a.h.setValue(Boolean.FALSE);
                    return;
                }
                if (this.a.x == response.getCursor()) {
                    this.a.s = false;
                    return;
                }
                this.a.x = response.getCursor();
                C1305060jxN c1305060jxN = this.a;
                response.getFilteredCount();
                c1305060jxN.getClass();
                response.setAwemeListRequestId();
                C821360W3v.LIZ("profile_collect_list", listLIZ);
                this.a.bl1(new C1305130jxU<>(0, CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ), (Integer) null, 12));
                this.a.d.setValue(0);
                MutableLiveData<Boolean> mutableLiveData = this.a.h;
                if (response.getHasMore() == 1) {
                    z = true;
                }
                mutableLiveData.setValue(Boolean.valueOf(z));
            }
        });
    }
}
