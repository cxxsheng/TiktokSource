package X;

import Y.AFunctionS459S0100000_26;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.api.MixDetailApi;
import com.ss.android.ugc.aweme.mix.model.MixList;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hXz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212440hXz extends C0Z3G<Aweme, MixList> {
    public final String a = "";
    public final String b = "";
    public final MixDetailApi c;
    public final IRequestIdService d;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<Aweme> list;
        MixList mixList = (MixList) this.mData;
        if (mixList == null || (list = mixList.awemeList) == null) {
            return new ArrayList();
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        MixList mixList = (MixList) this.mData;
        if (mixList == null || mixList.hasMore != 1) {
            return false;
        }
        return true;
    }

    public C1212440hXz() {
        MixDetailApi.LIZ.getClass();
        this.c = MixDetailApi.Companion.LIZ();
        this.d = RequestIdService.LJ();
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) throws Throwable {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIZILJ(0L, this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) throws Throwable {
        long j;
        Intrinsics.checkNotNullParameter(params, "params");
        String str = this.a;
        MixList mixList = (MixList) this.mData;
        if (mixList != null) {
            j = mixList.cursor;
        } else {
            j = 0;
        }
        LJIIZILJ(j, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIJJ, reason: merged with bridge method [inline-methods] */
    public final void handleData(MixList mixList) {
        MixList mixList2;
        List<Aweme> list;
        if (mixList != 0 && !CollectionUtils.isEmpty(mixList.awemeList)) {
            if (this.mListQueryType != 1) {
                List<Aweme> list2 = mixList.awemeList;
                Intrinsics.checkNotNull(list2);
                Iterator<Aweme> it = list2.iterator();
                while (it.hasNext()) {
                    Aweme next = it.next();
                    if (!isDataEmpty() && (list = ((MixList) this.mData).awemeList) != null && list.indexOf(next) >= 0) {
                        it.remove();
                    }
                }
            }
            int i = this.mListQueryType;
            if (i != 1) {
                if (i == 4) {
                    List<Aweme> list3 = ((MixList) this.mData).awemeList;
                    if (list3 != null) {
                        Collection<? extends Aweme> arrayList = mixList.awemeList;
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                        }
                        list3.addAll(arrayList);
                    }
                    ((MixList) this.mData).hasMore &= mixList.hasMore;
                }
            } else {
                this.mData = mixList;
            }
            T t2 = this.mData;
            if (((MixList) t2).cursor != 0) {
                ((MixList) t2).cursor = mixList.cursor;
                return;
            }
            return;
        }
        int i2 = this.mListQueryType;
        if (i2 == 1) {
            this.mData = mixList;
            if (mixList != 0) {
                mixList.hasMore = 0;
            }
        }
        T t3 = this.mData;
        if (t3 != 0 && i2 != 2 && (mixList2 = (MixList) t3) != null) {
            mixList2.hasMore = 0;
        }
    }

    public final void LJIIZILJ(long j, String str) throws Throwable {
        Single.fromObservable(this.c.getMixListAweme(str, j, 15, 2, false, "app")).map(new AFunctionS459S0100000_26(new ALambdaS910S0100000_26(this, 60), 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<MixList>() { // from class: X.0hY0
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1212440hXz c1212440hXz = this.a;
                c1212440hXz.mIsLoading = false;
                List<InterfaceC410620Fwf> list = c1212440hXz.mNotifyListeners;
                if (list != null) {
                    Iterator<InterfaceC410620Fwf> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().onFailed((Exception) e);
                    }
                }
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(MixList mixList) {
                MixList t2 = mixList;
                Intrinsics.checkNotNullParameter(t2, "t");
                C1212440hXz c1212440hXz = this.a;
                c1212440hXz.mIsLoading = false;
                c1212440hXz.handleData(t2);
                List<InterfaceC410620Fwf> list = this.a.mNotifyListeners;
                if (list != null) {
                    Iterator<InterfaceC410620Fwf> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().onSuccess();
                    }
                }
            }
        });
    }
}
